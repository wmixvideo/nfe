package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFLog;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComAutorizador100;
import com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico.NFComConsStatServ;
import com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico.NFComConsStatServRet;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFSoapEnvelope;
import com.fincatto.documentofiscal.utils.DFSoapFaultException;

import java.io.IOException;

class WSStatusConsulta implements DFLog {

    private static final String NOME_SERVICO = "STATUS";
    // "nfcom" em minusculo: o MOC online grafa ".../NFCom/wsdl/...", mas os autorizadores usam ".../nfcom/wsdl/..."
    private static final String NAMESPACE_WSDL = "http://www.portalfiscal.inf.br/nfcom/wsdl/NFComStatusServico";
    private static final String SOAP_ACTION = WSStatusConsulta.NAMESPACE_WSDL + "/nfcomStatusServicoNF";

    private final NFComConfig config;
    private final DFHttpClient httpClient;

    WSStatusConsulta(final NFComConfig config, final DFHttpClient httpClient) {
        this.config = config;
        this.httpClient = httpClient;
    }

    NFComConsStatServRet consultaStatus(final DFUnidadeFederativa uf) throws Exception {
        final String xmlConsulta = WSStatusConsulta.gerarDadosConsulta(this.config).toString();
        this.getLogger().debug(xmlConsulta);

        final String xmlResultado = this.efetuaConsultaStatus(xmlConsulta, uf);
        this.getLogger().debug(xmlResultado);

        return this.config.getPersister().read(NFComConsStatServRet.class, xmlResultado);
    }

    static NFComConsStatServ gerarDadosConsulta(final NFComConfig config) {
        final NFComConsStatServ consStatServ = new NFComConsStatServ();
        consStatServ.setVersao(NFComConfig.VERSAO);
        consStatServ.setAmbiente(config.getAmbiente());
        consStatServ.setServico(WSStatusConsulta.NOME_SERVICO);
        return consStatServ;
    }

    private String efetuaConsultaStatus(final String xmlConsulta, final DFUnidadeFederativa unidadeFederativa) throws IOException, DFSoapFaultException {
        final NFComAutorizador100 autorizador = NFComAutorizador100.valueOfCodigoUF(unidadeFederativa);
        final String endpoint = autorizador.getNFComStatusServico(this.config.getAmbiente());
        if (endpoint == null) {
            throw new IllegalArgumentException("Nao foi possivel encontrar URL para StatusServico, autorizador " + autorizador.name() + ", UF " + unidadeFederativa.name());
        }

        final String envelope = WSStatusConsulta.montarEnvelope(xmlConsulta);
        final String resposta = this.httpClient.postSoap(endpoint, WSStatusConsulta.SOAP_ACTION, envelope);
        return DFSoapEnvelope.desempacotar(resposta);
    }

    /**
     * Monta o envelope SOAP 1.2 desta operacao - sem {@code soap:Header} (o MOC da NFCom diz que
     * o SOAP Header nao deve ser informado). Metodo puro (sem I/O) para poder ser testado sem
     * servidor HTTP.
     */
    static String montarEnvelope(final String xmlConsulta) {
        return DFSoapEnvelope.envelopar(WSStatusConsulta.NAMESPACE_WSDL, "nfcomDadosMsg", xmlConsulta);
    }
}
