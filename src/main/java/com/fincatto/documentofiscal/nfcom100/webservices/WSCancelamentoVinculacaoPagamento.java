package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoCancelamentoVinculacaoPagamento;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;

class WSCancelamentoVinculacaoPagamento extends WSRecepcaoEvento {

    private static final String DESCRICAO_EVENTO = "Cancelamento da vinculação do pagamento";
    private static final String EVENTO_CANCELAMENTO_VINCULACAO_PAGAMENTO = "110301";

    WSCancelamentoVinculacaoPagamento(final NFComConfig config, final DFHttpClient httpClient) {
        super(config, httpClient);
    }

    NFComEventoRetorno cancelaVinculacaoPagamentoAssinado(final String chaveAcesso, final String eventoAssinadoXml) throws Exception {
        final String xmlResultado = super.efetuaEvento(eventoAssinadoXml, chaveAcesso, WSCancelamentoVinculacaoPagamento.EVENTO_CANCELAMENTO_VINCULACAO_PAGAMENTO);
        return this.config.getPersister().read(NFComEventoRetorno.class, xmlResultado);
    }

    NFComEventoRetorno cancelaVinculacaoPagamento(final String chaveAcesso, final String numeroProtocolo, final String protocoloVinculacaoPagamento, final int sequencialEvento) throws Exception {
        final String xmlAssinado = this.getXmlAssinado(chaveAcesso, numeroProtocolo, protocoloVinculacaoPagamento, sequencialEvento);
        return this.cancelaVinculacaoPagamentoAssinado(chaveAcesso, xmlAssinado);
    }

    String getXmlAssinado(final String chaveAcesso, final String numeroProtocolo, final String protocoloVinculacaoPagamento, final int sequencialEvento) throws Exception {
        final String xml = this.gerarDadosCancelamentoVinculacaoPagamento(chaveAcesso, numeroProtocolo, protocoloVinculacaoPagamento, sequencialEvento).toString();
        return new DFAssinaturaDigital(this.config).assinarDocumento(xml);
    }

    NFComEvento gerarDadosCancelamentoVinculacaoPagamento(final String chaveAcesso, final String numeroProtocolo, final String protocoloVinculacaoPagamento, final int sequencialEvento) throws Exception {
        final NFComEnviaEventoCancelamentoVinculacaoPagamento cancelamento = new NFComEnviaEventoCancelamentoVinculacaoPagamento();
        cancelamento.setDescricaoEvento(WSCancelamentoVinculacaoPagamento.DESCRICAO_EVENTO);
        cancelamento.setProtocoloAutorizacao(numeroProtocolo);
        cancelamento.setProtocoloVinculacaoPagamento(protocoloVinculacaoPagamento);

        DFXMLValidador.validaEventoCancelamentoVinculacaoPagamentoNFCom(cancelamento.toString());

        return super.gerarEvento(chaveAcesso, cancelamento, WSCancelamentoVinculacaoPagamento.EVENTO_CANCELAMENTO_VINCULACAO_PAGAMENTO, sequencialEvento);
    }
}
