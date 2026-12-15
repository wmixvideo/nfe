package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFLog;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComAutorizador100;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComDetalhamentoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.parsers.NFComChaveParser;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFSoapEnvelope;
import com.fincatto.documentofiscal.utils.DFSoapFaultException;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;

import java.io.IOException;
import java.time.ZonedDateTime;

abstract class WSRecepcaoEvento implements DFLog {

    // "nfcom" em minusculo: o MOC online grafa ".../NFCom/wsdl/...", mas os autorizadores usam ".../nfcom/wsdl/..."
    private static final String NAMESPACE_WSDL = "http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcaoEvento";
    private static final String SOAP_ACTION = WSRecepcaoEvento.NAMESPACE_WSDL + "/nfcomRecepcaoEvento";

    protected final NFComConfig config;
    private final DFHttpClient httpClient;

    WSRecepcaoEvento(final NFComConfig config, final DFHttpClient httpClient) {
        this.config = config;
        this.httpClient = httpClient;
    }

    protected String efetuaEvento(final String xmlAssinado, final String chaveAcesso, final String codigoEvento) throws Exception {
        final NFComChaveParser chaveParser = new NFComChaveParser(chaveAcesso);
        chaveParser.validaChaveNFCom();
        this.validaEventoAssinado(xmlAssinado, chaveParser.getChave(), codigoEvento);

        final NFComAutorizador100 autorizador = NFComAutorizador100.valueOfCodigoUF(chaveParser.getNFUnidadeFederativa());
        final String urlWebService = autorizador.getNFComRecepcaoEvento(this.config.getAmbiente());
        if (urlWebService == null) {
            throw new IllegalArgumentException("Nao foi possivel encontrar URL para RecepcaoEvento, autorizador " + autorizador.name());
        }

        return WSRecepcaoEvento.enviarEvento(this.httpClient, urlWebService, xmlAssinado);
    }

    /**
     * Confere o evento assinado antes do envio: o XML contra {@code eventoNFCom_v1.00.xsd}; o ambiente contra o da
     * configuracao, que define o endereco do envio (MOC, regra K01); a versao do evento e do detalhe; a chave, o tipo
     * e o Id do evento contra a chave e o tipo esperados; e o grupo de {@code detEvento}, que o XSD geral nao valida
     * ({@code xs:any processContents="skip"}), contra o XSD do proprio tipo e versao de evento (MOC, regra K06).
     */
    void validaEventoAssinado(final String xmlAssinado, final String chaveAcesso, final String codigoEvento) throws Exception {
        DFXMLValidador.validaEventoNFCom(xmlAssinado);

        final NFComEvento evento = this.config.getPersister().read(NFComEvento.class, xmlAssinado);
        final NFComInfoEvento infoEvento = evento.getInfoEvento();
        if (infoEvento.getAmbiente() != this.config.getAmbiente()) {
            throw new IllegalArgumentException(String.format("O ambiente do evento (%s) difere do ambiente da configuracao (%s)", infoEvento.getAmbiente(), this.config.getAmbiente()));
        }
        final String versaoEvento = infoEvento.getDetalheEvento().getVersaoEvento();
        if (!NFComConfig.VERSAO.equals(evento.getVersao()) || !NFComConfig.VERSAO.equals(versaoEvento)) {
            throw new IllegalArgumentException(String.format("Versao do evento (%s) ou do detalhe (%s) sem schema nesta biblioteca, que valida a versao %s", evento.getVersao(), versaoEvento, NFComConfig.VERSAO));
        }
        if (!chaveAcesso.equals(infoEvento.getChave())) {
            throw new IllegalArgumentException(String.format("A chave do evento (%s) difere da chave informada (%s)", infoEvento.getChave(), chaveAcesso));
        }
        if (!codigoEvento.equals(infoEvento.getCodigoEvento())) {
            throw new IllegalArgumentException(String.format("O tipo do evento (%s) difere do esperado (%s)", infoEvento.getCodigoEvento(), codigoEvento));
        }
        final String identificador = String.format("ID%s%s%03d", codigoEvento, chaveAcesso, infoEvento.getNumeroSequencialEvento());
        if (!identificador.equals(infoEvento.getIdentificador())) {
            throw new IllegalArgumentException(String.format("O Id do evento (%s) difere do esperado (%s)", infoEvento.getIdentificador(), identificador));
        }
        WSRecepcaoEvento.validaDetalheEvento(infoEvento.getDetalheEvento(), codigoEvento);
    }

    private static void validaDetalheEvento(final NFComDetalhamentoEvento detalhe, final String codigoEvento) throws Exception {
        switch (codigoEvento) {
            case "110111":
                DFXMLValidador.validaEventoCancelamentoNFCom(WSRecepcaoEvento.grupoDoEvento(detalhe.getCancelamento(), codigoEvento));
                break;
            case "110300":
                DFXMLValidador.validaEventoVinculacaoPagamentoNFCom(WSRecepcaoEvento.grupoDoEvento(detalhe.getVinculacaoPagamento(), codigoEvento));
                break;
            case "110301":
                DFXMLValidador.validaEventoCancelamentoVinculacaoPagamentoNFCom(WSRecepcaoEvento.grupoDoEvento(detalhe.getCancelamentoVinculacaoPagamento(), codigoEvento));
                break;
            default:
                throw new IllegalArgumentException(String.format("Evento %s nao e enviado pelo emissor", codigoEvento));
        }
    }

    private static String grupoDoEvento(final DFBase grupo, final String codigoEvento) {
        if (grupo == null) {
            throw new IllegalArgumentException(String.format("O detEvento nao traz o grupo do evento %s", codigoEvento));
        }
        return grupo.toString();
    }

    /**
     * Mecanica de envio propriamente dita, com o endpoint ja resolvido - separada de
     * {@link #efetuaEvento} (como o {@code WSTransporteEvento} do mdfe3) para poder ser testada
     * contra um servidor HTTP local.
     */
    static String enviarEvento(final DFHttpClient httpClient, final String urlWebService, final String xmlAssinado) throws IOException, DFSoapFaultException {
        final String envelope = WSRecepcaoEvento.montarEnvelope(xmlAssinado);
        final String resposta = httpClient.postSoap(urlWebService, WSRecepcaoEvento.SOAP_ACTION, envelope);
        return DFSoapEnvelope.desempacotar(resposta);
    }

    static String montarEnvelope(final String xmlAssinado) {
        return DFSoapEnvelope.envelopar(WSRecepcaoEvento.NAMESPACE_WSDL, "nfcomDadosMsg", xmlAssinado);
    }

    protected NFComEvento gerarEvento(final String chaveAcesso, final NFComTipoEvento evento, final String codigoEvento, final int sequencialEvento) {
        // Id = "ID" + tpEvento(6) + chave(44) + nSeqEvento(3) = 55 caracteres (eventoNFComTiposBasico_v1.00.xsd)
        if (sequencialEvento < 1 || sequencialEvento > 999) {
            throw new IllegalArgumentException(String.format("Sequencial do evento (%s) fora do intervalo [1-999]", sequencialEvento));
        }
        final NFComChaveParser chaveParser = new NFComChaveParser(chaveAcesso);
        chaveParser.validaChaveNFCom();
        final String cnpjEmitente = chaveParser.getCnpjEmitente();
        if (cnpjEmitente == null) {
            throw new IllegalArgumentException(String.format("O CNPJ do emitente na chave de acesso (%s) e invalido", chaveParser.getChave()));
        }

        final NFComDetalhamentoEvento detalhamentoEvento = new NFComDetalhamentoEvento();
        detalhamentoEvento.setVersaoEvento(NFComConfig.VERSAO);
        detalhamentoEvento.setEvento(evento);

        final NFComInfoEvento infoEvento = new NFComInfoEvento();
        infoEvento.setIdentificador(String.format("ID%s%s%03d", codigoEvento, chaveParser.getChave(), sequencialEvento));
        infoEvento.setOrgao(chaveParser.getNFUnidadeFederativa());
        infoEvento.setAmbiente(this.config.getAmbiente());
        infoEvento.setCnpj(cnpjEmitente);
        infoEvento.setChave(chaveParser.getChave());
        infoEvento.setDataHoraEvento(ZonedDateTime.now(this.config.getTimeZone().toZoneId()));
        infoEvento.setCodigoEvento(codigoEvento);
        infoEvento.setNumeroSequencialEvento(sequencialEvento);
        infoEvento.setDetalheEvento(detalhamentoEvento);

        final NFComEvento nfcomEvento = new NFComEvento();
        nfcomEvento.setVersao(NFComConfig.VERSAO);
        nfcomEvento.setInfoEvento(infoEvento);
        return nfcomEvento;
    }
}
