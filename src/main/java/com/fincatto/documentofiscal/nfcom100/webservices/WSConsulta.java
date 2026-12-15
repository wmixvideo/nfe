package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFLog;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComAutorizador100;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsulta;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsultaRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.parsers.NFComChaveParser;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFSoapEnvelope;
import com.fincatto.documentofiscal.utils.DFSoapFaultException;

import java.io.IOException;

class WSConsulta implements DFLog {

    private static final String NOME_SERVICO = "CONSULTAR";
    // "nfcom" em minusculo: o MOC online grafa ".../NFCom/wsdl/...", mas os autorizadores usam ".../nfcom/wsdl/..."
    private static final String NAMESPACE_WSDL = "http://www.portalfiscal.inf.br/nfcom/wsdl/NFComConsulta";
    private static final String SOAP_ACTION = WSConsulta.NAMESPACE_WSDL + "/nfcomConsultaNF";

    private final NFComConfig config;
    private final DFHttpClient httpClient;

    WSConsulta(final NFComConfig config, final DFHttpClient httpClient) {
        this.config = config;
        this.httpClient = httpClient;
    }

    NFComNotaConsultaRetorno consultaNota(final String chaveDeAcesso) throws Exception {
        final NFComChaveParser chaveParser = new NFComChaveParser(chaveDeAcesso);
        chaveParser.validaChaveNFCom();
        final String xmlConsulta = this.gerarDadosConsulta(chaveParser.getChave()).toString();
        this.getLogger().debug(xmlConsulta);

        final String xmlResultado = this.efetuaConsulta(xmlConsulta, chaveParser);
        this.getLogger().debug(xmlResultado);

        final NFComNotaConsultaRetorno retorno = this.config.getPersister().read(NFComNotaConsultaRetorno.class, xmlResultado);
        this.getLogger().debug(retorno.toString());
        return retorno;
    }

    private String efetuaConsulta(final String xmlConsulta, final NFComChaveParser chaveParser) throws IOException, DFSoapFaultException {
        final NFComAutorizador100 autorizador = NFComAutorizador100.valueOfCodigoUF(chaveParser.getNFUnidadeFederativa());
        final String endpoint = autorizador.getNFComConsulta(this.config.getAmbiente());
        if (endpoint == null) {
            throw new IllegalArgumentException("Nao foi possivel encontrar URL para Consulta, autorizador " + autorizador.name() + ", UF " + chaveParser.getNFUnidadeFederativa().name());
        }
        this.getLogger().debug(endpoint);

        final String envelope = WSConsulta.montarEnvelope(xmlConsulta);
        final String resposta = this.httpClient.postSoap(endpoint, WSConsulta.SOAP_ACTION, envelope);
        return DFSoapEnvelope.desempacotar(resposta);
    }

    NFComNotaConsulta gerarDadosConsulta(final String chaveDeAcesso) {
        final NFComNotaConsulta notaConsulta = new NFComNotaConsulta();
        notaConsulta.setVersao(NFComConfig.VERSAO);
        notaConsulta.setAmbiente(this.config.getAmbiente());
        notaConsulta.setServico(WSConsulta.NOME_SERVICO);
        notaConsulta.setChave(chaveDeAcesso);
        return notaConsulta;
    }

    static String montarEnvelope(final String xmlConsulta) {
        return DFSoapEnvelope.envelopar(WSConsulta.NAMESPACE_WSDL, "nfcomDadosMsg", xmlConsulta);
    }
}
