package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEvento;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSCancelamentoVinculacaoPagamentoTest {

    private static final String PROTOCOLO = "3432600000012345";
    private static final String PROTOCOLO_VINCULACAO = "3432600000012347";

    @Test
    public void deveGerarEventoDeCancelamentoDaVinculacaoDePagamento() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final NFComEvento evento = new WSCancelamentoVinculacaoPagamento(new NFComConfigFake(), null).gerarDadosCancelamentoVinculacaoPagamento(chave, WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO, WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO_VINCULACAO, 1);
        final NFComInfoEvento info = evento.getInfoEvento();

        Assertions.assertEquals("ID110301" + chave + "001", info.getIdentificador());
        Assertions.assertEquals("110301", info.getCodigoEvento());
        Assertions.assertEquals("Cancelamento da vinculação do pagamento", info.getDetalheEvento().getCancelamentoVinculacaoPagamento().getDescricaoEvento());
        Assertions.assertEquals(WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO_VINCULACAO, info.getDetalheEvento().getCancelamentoVinculacaoPagamento().getProtocoloVinculacaoPagamento());
    }

    @Test
    public void deveGerarEventoDeCancelamentoDaVinculacaoAssinadoValidoNoXSD() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final String xmlAssinado = new WSCancelamentoVinculacaoPagamento(new NFComConfigFake(), null).getXmlAssinado(chave, WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO, WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO_VINCULACAO, 1);

        Assertions.assertTrue(xmlAssinado.contains("<Signature"));
        Assertions.assertTrue(DFXMLValidador.validaEventoNFCom(xmlAssinado));
    }

    @Test
    public void naoDevePermitirProtocoloDaVinculacaoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new WSCancelamentoVinculacaoPagamento(new NFComConfigFake(), null).gerarDadosCancelamentoVinculacaoPagamento(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoVinculacaoPagamentoTest.PROTOCOLO, "123", 1));
    }
}
