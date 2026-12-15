package com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnviaEventoVinculacaoPagamentoTest {

    @Test
    public void naoDevePermitirProtocoloAutorizacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoVinculacaoPagamento().setProtocoloAutorizacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoVinculacaoPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoVinculacaoPagamento();
            objeto.setProtocoloAutorizacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPagamentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoVinculacaoPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoVinculacaoPagamento();
            objeto.setPagamento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<evVincPgto xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><descEvento>Vinculação do Pagamento</descEvento><nProt>3432600000012345</nProt><pgto nPag=\"12\" idTransacao=\"ABCDEFGH\"><tpMeioPgto>12</tpMeioPgto><CNPJReceb>12345678000195</CNPJReceb><CNPJBasePSP>ABCDEFGH</CNPJBasePSP></pgto></evVincPgto>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEnviaEventoVinculacaoPagamento().toString());
    }

    @Test
    public void deveGerarXMLValidoNoXSD() throws Exception {
        Assertions.assertTrue(DFXMLValidador.validaEventoVinculacaoPagamentoNFCom(FabricaDeObjetosFakeNFCom.getNFComEnviaEventoVinculacaoPagamento().toString()));
    }
}
