package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoVinculacaoPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComPagamento;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;

class WSVinculacaoPagamento extends WSRecepcaoEvento {

    private static final String DESCRICAO_EVENTO = "Vinculação do Pagamento";
    private static final String EVENTO_VINCULACAO_PAGAMENTO = "110300";

    WSVinculacaoPagamento(final NFComConfig config, final DFHttpClient httpClient) {
        super(config, httpClient);
    }

    NFComEventoRetorno vinculaPagamentoAssinado(final String chaveAcesso, final String eventoAssinadoXml) throws Exception {
        final String xmlResultado = super.efetuaEvento(eventoAssinadoXml, chaveAcesso, WSVinculacaoPagamento.EVENTO_VINCULACAO_PAGAMENTO);
        return this.config.getPersister().read(NFComEventoRetorno.class, xmlResultado);
    }

    NFComEventoRetorno vinculaPagamento(final String chaveAcesso, final String numeroProtocolo, final NFComPagamento pagamento, final int sequencialEvento) throws Exception {
        final String xmlAssinado = this.getXmlAssinado(chaveAcesso, numeroProtocolo, pagamento, sequencialEvento);
        return this.vinculaPagamentoAssinado(chaveAcesso, xmlAssinado);
    }

    String getXmlAssinado(final String chaveAcesso, final String numeroProtocolo, final NFComPagamento pagamento, final int sequencialEvento) throws Exception {
        final String xml = this.gerarDadosVinculacaoPagamento(chaveAcesso, numeroProtocolo, pagamento, sequencialEvento).toString();
        return new DFAssinaturaDigital(this.config).assinarDocumento(xml);
    }

    NFComEvento gerarDadosVinculacaoPagamento(final String chaveAcesso, final String numeroProtocolo, final NFComPagamento pagamento, final int sequencialEvento) throws Exception {
        final NFComEnviaEventoVinculacaoPagamento vinculacao = new NFComEnviaEventoVinculacaoPagamento();
        vinculacao.setDescricaoEvento(WSVinculacaoPagamento.DESCRICAO_EVENTO);
        vinculacao.setProtocoloAutorizacao(numeroProtocolo);
        vinculacao.setPagamento(pagamento);

        DFXMLValidador.validaEventoVinculacaoPagamentoNFCom(vinculacao.toString());

        // pode haver mais de uma vinculacao para a mesma NFCom: o autor numera o nSeqEvento (MOC, Recepcao de Evento)
        return super.gerarEvento(chaveAcesso, vinculacao, WSVinculacaoPagamento.EVENTO_VINCULACAO_PAGAMENTO, sequencialEvento);
    }
}
