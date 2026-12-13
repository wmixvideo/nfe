package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEvento;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSVinculacaoPagamentoTest {

    private static final String PROTOCOLO = "3432600000012345";

    @Test
    public void deveGerarEventoDeVinculacaoDePagamento() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final NFComEvento evento = new WSVinculacaoPagamento(new NFComConfigFake(), null).gerarDadosVinculacaoPagamento(chave, WSVinculacaoPagamentoTest.PROTOCOLO, FabricaDeObjetosFakeNFCom.getNFComPagamento(), 2);
        final NFComInfoEvento info = evento.getInfoEvento();

        Assertions.assertEquals("ID110300" + chave + "002", info.getIdentificador());
        Assertions.assertEquals("110300", info.getCodigoEvento());
        Assertions.assertEquals(Integer.valueOf(2), info.getNumeroSequencialEvento());
        Assertions.assertEquals("Vinculação do Pagamento", info.getDetalheEvento().getVinculacaoPagamento().getDescricaoEvento());
        Assertions.assertEquals(WSVinculacaoPagamentoTest.PROTOCOLO, info.getDetalheEvento().getVinculacaoPagamento().getProtocoloAutorizacao());
        Assertions.assertEquals("ABCDEFGH", info.getDetalheEvento().getVinculacaoPagamento().getPagamento().getIdentificadorTransacao());
    }

    @Test
    public void deveGerarEventoDeVinculacaoDePagamentoAssinadoValidoNoXSD() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final String xmlAssinado = new WSVinculacaoPagamento(new NFComConfigFake(), null).getXmlAssinado(chave, WSVinculacaoPagamentoTest.PROTOCOLO, FabricaDeObjetosFakeNFCom.getNFComPagamento(), 1);

        Assertions.assertTrue(xmlAssinado.contains("<Signature"));
        Assertions.assertTrue(DFXMLValidador.validaEventoNFCom(xmlAssinado));
    }

    @Test
    public void naoDevePermitirSequencialForaDoIntervalo() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSVinculacaoPagamento(new NFComConfigFake(), null).gerarDadosVinculacaoPagamento(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSVinculacaoPagamentoTest.PROTOCOLO, FabricaDeObjetosFakeNFCom.getNFComPagamento(), 1000));
    }
}
