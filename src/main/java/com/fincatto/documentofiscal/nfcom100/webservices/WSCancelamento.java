package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.cancelamento.NFComEnviaEventoCancelamento;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;

class WSCancelamento extends WSRecepcaoEvento {

    private static final String DESCRICAO_EVENTO = "Cancelamento";
    private static final String EVENTO_CANCELAMENTO = "110111";

    WSCancelamento(final NFComConfig config, final DFHttpClient httpClient) {
        super(config, httpClient);
    }

    NFComEventoRetorno cancelaNotaAssinada(final String chaveAcesso, final String eventoAssinadoXml) throws Exception {
        final String xmlResultado = super.efetuaEvento(eventoAssinadoXml, chaveAcesso, WSCancelamento.EVENTO_CANCELAMENTO);
        return this.config.getPersister().read(NFComEventoRetorno.class, xmlResultado);
    }

    NFComEventoRetorno cancelaNota(final String chaveAcesso, final String numeroProtocolo, final String motivo) throws Exception {
        final String xmlAssinado = this.getXmlAssinado(chaveAcesso, numeroProtocolo, motivo);
        return this.cancelaNotaAssinada(chaveAcesso, xmlAssinado);
    }

    String getXmlAssinado(final String chaveAcesso, final String numeroProtocolo, final String motivo) throws Exception {
        final String xml = this.gerarDadosCancelamento(chaveAcesso, numeroProtocolo, motivo).toString();
        return new DFAssinaturaDigital(this.config).assinarDocumento(xml);
    }

    NFComEvento gerarDadosCancelamento(final String chaveAcesso, final String numeroProtocolo, final String motivo) throws Exception {
        final NFComEnviaEventoCancelamento cancelamento = new NFComEnviaEventoCancelamento();
        cancelamento.setDescricaoEvento(WSCancelamento.DESCRICAO_EVENTO);
        cancelamento.setProtocoloAutorizacao(numeroProtocolo);
        cancelamento.setJustificativa(motivo.trim());

        DFXMLValidador.validaEventoCancelamentoNFCom(cancelamento.toString());

        // o cancelamento da NFCom aceita apenas nSeqEvento = 1 (MOC, Recepcao de Evento - Cancelamento)
        return super.gerarEvento(chaveAcesso, cancelamento, WSCancelamento.EVENTO_CANCELAMENTO, 1);
    }
}
