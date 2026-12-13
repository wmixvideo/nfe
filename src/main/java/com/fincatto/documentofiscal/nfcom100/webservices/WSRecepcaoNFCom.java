package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFLog;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComAutorizador100;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComFinalidade;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetornoDados;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoIdentificacao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoSuplementar;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraChave;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraQRCode;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFSoapEnvelope;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.zip.GZIPOutputStream;

class WSRecepcaoNFCom implements DFLog {

    // "nfcom" em minusculo: o MOC online grafa ".../NFCom/wsdl/...", mas os autorizadores usam ".../nfcom/wsdl/..."
    private static final String NAMESPACE_WSDL = "http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcao";
    private static final String SOAP_ACTION = WSRecepcaoNFCom.NAMESPACE_WSDL + "/nfcomRecepcao";

    private final NFComConfig config;
    private final DFHttpClient httpClient;

    WSRecepcaoNFCom(final NFComConfig config, final DFHttpClient httpClient) {
        this.config = config;
        this.httpClient = httpClient;
    }

    NFComEnvioRetornoDados enviaNFCom(final NFCom nfcom) throws Exception {
        final NFCom nfcomAssinada = this.getNFComAssinada(nfcom);
        final NFComEnvioRetorno retorno = this.comunica(nfcomAssinada.toString());
        return new NFComEnvioRetornoDados(retorno, nfcomAssinada);
    }

    NFComEnvioRetorno enviaNFComAssinada(final String nfcomAssinadaXml) throws Exception {
        return this.comunica(nfcomAssinadaXml);
    }

    /**
     * Retorna a NFCom assinada. Como no {@code getLoteAssinado} da NF-e, a chave de acesso, o digito
     * verificador e o QR Code sao calculados aqui a partir dos dados da nota; o cNF informado e mantido.
     */
    NFCom getNFComAssinada(final NFCom nfcom) throws Exception {
        final NFComInfoIdentificacao identificacao = nfcom.getInfo().getIdentificacao();
        WSRecepcaoNFCom.validaContingencia(identificacao);
        final NFComGeraChave geraChave = new NFComGeraChave(nfcom);
        identificacao.setCodigoNumerico(StringUtils.defaultIfBlank(identificacao.getCodigoNumerico(), geraChave.geraCodigoRandomico()));
        identificacao.setDigitoVerificador(String.valueOf(geraChave.getDV()));
        nfcom.getInfo().setIdentificador(geraChave.getChaveAcesso());

        final NFComInfoSuplementar infoSuplementar = new NFComInfoSuplementar();
        infoSuplementar.setQrCode(new NFComGeraQRCode(nfcom, this.config).getQRCode());
        nfcom.setInfoSuplementar(infoSuplementar);

        final String documentoAssinado = new DFAssinaturaDigital(this.config).assinarDocumento(nfcom.toString(), "infNFCom");
        return this.config.getPersister().read(NFCom.class, documentoAssinado);
    }

    private NFComEnvioRetorno comunica(final String nfcomAssinadaXml) throws Exception {
        return this.comunica(nfcomAssinadaXml, this.getEndpointRecepcao());
    }

    /**
     * Valida, envia e le o retorno, com o endpoint ja resolvido; separado de {@link #getEndpointRecepcao()} (como o
     * {@code enviarEvento} do {@link WSRecepcaoEvento}) para que o fluxo completo possa ser testado contra um
     * servidor HTTP local.
     */
    NFComEnvioRetorno comunica(final String nfcomAssinadaXml, final String endpoint) throws Exception {
        this.validaNFComAssinada(nfcomAssinadaXml);

        final String envelope = WSRecepcaoNFCom.montarEnvelope(nfcomAssinadaXml);
        final String resposta = this.httpClient.postSoap(endpoint, WSRecepcaoNFCom.SOAP_ACTION, envelope);
        final String xmlResultado = DFSoapEnvelope.desempacotar(resposta);
        final NFComEnvioRetorno retorno = this.config.getPersister().read(NFComEnvioRetorno.class, xmlResultado);
        this.getLogger().debug(retorno.toString());
        return retorno;
    }

    /**
     * Endereco do NFComRecepcao do autorizador da UF e do ambiente da configuracao.
     */
    String getEndpointRecepcao() {
        final NFComAutorizador100 autorizador = NFComAutorizador100.valueOfCodigoUF(this.config.getCUF());
        final String endpoint = autorizador.getNFComRecepcao(this.config.getAmbiente());
        if (endpoint == null) {
            throw new IllegalArgumentException("Nao foi possivel encontrar URL para Recepcao, autorizador " + autorizador.name() + ", UF " + this.config.getCUF().name());
        }
        return endpoint;
    }

    /**
     * Confere a NFCom assinada antes do envio: o XML contra {@code nfcom_v1.00.xsd}; a chave do Id contra a
     * chave recalculada a partir dos dados da nota, o DV e o QR Code (chave, ambiente e a assinatura do sign); a data e a
     * justificativa de contingencia; e a UF e o ambiente da nota contra os da configuracao, que definem o
     * autorizador e o endereco usados no envio.
     */
    void validaNFComAssinada(final String nfcomAssinadaXml) throws Exception {
        DFXMLValidador.validaNFCom(nfcomAssinadaXml);

        final NFCom nfcom = this.config.getPersister().read(NFCom.class, nfcomAssinadaXml);
        final NFComInfoIdentificacao identificacao = nfcom.getInfo().getIdentificacao();
        final String chaveAcesso = nfcom.getInfo().getChaveAcesso();
        final String chaveCalculada = new NFComGeraChave(nfcom).getChaveAcesso();
        if (!chaveCalculada.equals(chaveAcesso)) {
            throw new IllegalArgumentException(String.format("A chave do Id (%s) difere da chave calculada com os dados da NFCom (%s)", chaveAcesso, chaveCalculada));
        }
        if (!chaveAcesso.substring(43).equals(identificacao.getDigitoVerificador())) {
            throw new IllegalArgumentException(String.format("O cDV (%s) difere do digito verificador da chave (%s)", identificacao.getDigitoVerificador(), chaveAcesso.substring(43)));
        }
        final String qrCode = nfcom.getInfoSuplementar().getQrCode();
        if (!qrCode.contains("?chNFCom=" + chaveAcesso + "&tpAmb=" + identificacao.getAmbiente().getCodigo())) {
            throw new IllegalArgumentException("O QR Code nao traz a chave de acesso e o ambiente da NFCom");
        }
        if (NFComTipoEmissao.CONTINGENCIA.equals(identificacao.getTipoEmissao()) != qrCode.contains("&sign=")) {
            throw new IllegalArgumentException("O QR Code deve trazer a assinatura (sign) apenas na emissao em contingencia");
        }
        if (NFComTipoEmissao.CONTINGENCIA.equals(identificacao.getTipoEmissao())) {
            WSRecepcaoNFCom.validaAssinaturaQRCode(nfcom, qrCode, chaveAcesso);
        }
        WSRecepcaoNFCom.validaContingencia(identificacao);
        if (identificacao.getCodigoUF() != this.config.getCUF()) {
            throw new IllegalArgumentException(String.format("A UF da NFCom (%s) difere da UF da configuracao (%s)", identificacao.getCodigoUF(), this.config.getCUF()));
        }
        if (identificacao.getAmbiente() != this.config.getAmbiente()) {
            throw new IllegalArgumentException(String.format("O ambiente da NFCom (%s) difere do ambiente da configuracao (%s)", identificacao.getAmbiente(), this.config.getAmbiente()));
        }
    }

    /**
     * Confere o parametro {@code sign} do QR Code da contingencia: assinatura RSA-SHA1 (Base64) da chave de acesso
     * feita com o certificado que assina a NFCom (MOC, QR Code e Consulta Publica). O certificado e lido da propria
     * assinatura XML da nota.
     */
    private static void validaAssinaturaQRCode(final NFCom nfcom, final String qrCode, final String chaveAcesso) throws Exception {
        if (nfcom.getAssinatura() == null || nfcom.getAssinatura().getKeyInfo() == null || nfcom.getAssinatura().getKeyInfo().getData() == null) {
            throw new IllegalArgumentException("A NFCom em contingencia deve estar assinada para conferir o sign do QR Code");
        }
        final String parametroSign = qrCode.substring(qrCode.indexOf("&sign=") + "&sign=".length());
        final String sign = parametroSign.contains("&") ? parametroSign.substring(0, parametroSign.indexOf('&')) : parametroSign;
        final boolean valido;
        try {
            final byte[] certificado = Base64.getMimeDecoder().decode(nfcom.getAssinatura().getKeyInfo().getData().getX509certificate());
            final X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(certificado));
            final Signature verificador = Signature.getInstance("SHA1withRSA");
            verificador.initVerify(x509Certificate.getPublicKey());
            verificador.update(chaveAcesso.getBytes(StandardCharsets.UTF_8));
            valido = verificador.verify(Base64.getDecoder().decode(sign));
        } catch (final IllegalArgumentException | SignatureException e) {
            throw new IllegalArgumentException("O sign do QR Code nao e uma assinatura valida da chave de acesso", e);
        }
        if (!valido) {
            throw new IllegalArgumentException("O sign do QR Code nao e a assinatura da chave de acesso com o certificado que assina a NFCom");
        }
    }

    /**
     * Emissao em contingencia (MOC, regras G04, G05, G06 e G08): data e justificativa obrigatorias na contingencia
     * e proibidas na emissao normal, a data nao pode ser posterior a data de emissao, e so a NFCom do tipo Normal
     * pode ser emitida em contingencia.
     */
    private static void validaContingencia(final NFComInfoIdentificacao identificacao) {
        final boolean informouContingencia = identificacao.getDataHoraContingencia() != null || StringUtils.isNotBlank(identificacao.getJustificativaContingencia());
        if (NFComTipoEmissao.CONTINGENCIA.equals(identificacao.getTipoEmissao())) {
            if (identificacao.getDataHoraContingencia() == null || StringUtils.isBlank(identificacao.getJustificativaContingencia())) {
                throw new IllegalArgumentException("Data e justificativa de entrada em contingencia (dhCont e xJust) devem ser informadas na emissao em contingencia");
            }
            if (identificacao.getDataHoraContingencia().isAfter(identificacao.getDataHoraEmissao())) {
                throw new IllegalArgumentException("Data de entrada em contingencia (dhCont) posterior a data de emissao (dhEmi)");
            }
            if (!NFComFinalidade.NORMAL.equals(identificacao.getFinalidade())) {
                throw new IllegalArgumentException("Emissao em contingencia off-line so e permitida para NFCom do tipo Normal (finNFCom = 0)");
            }
        } else if (informouContingencia) {
            throw new IllegalArgumentException("Data e justificativa de entrada em contingencia (dhCont e xJust) nao devem ser informadas na emissao normal");
        }
    }

    /**
     * Monta o envelope SOAP 1.2 do NFComRecepcao: a NFCom vai compactada em GZip e codificada em
     * Base64 dentro de {@code nfcomDadosMsg}, sem {@code soap:Header}.
     */
    static String montarEnvelope(final String nfcomAssinadaXml) throws IOException {
        return DFSoapEnvelope.envelopar(WSRecepcaoNFCom.NAMESPACE_WSDL, "nfcomDadosMsg", WSRecepcaoNFCom.compactar(nfcomAssinadaXml));
    }

    static String compactar(final String xml) throws IOException {
        try (ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream()) {
            try (GZIPOutputStream gzipOutputStream = new GZIPOutputStream(byteArrayOutputStream)) {
                gzipOutputStream.write(xml.getBytes(StandardCharsets.UTF_8));
            }
            return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
        }
    }
}
