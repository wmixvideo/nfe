package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoPagamentoVinculadoTest {

    @Test
    public void naoDevePermitirPagamentosComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoPagamentoVinculado().setPagamentos(java.util.Collections.nCopies(100, FabricaDeObjetosFakeNFCom.getNFComPagamento())));
    }

    @Test
    public void naoDevePermitirPagamentosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoPagamentoVinculado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoPagamentoVinculado();
            objeto.setPagamentos(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<pgtoVinc xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pgto nPag=\"12\" idTransacao=\"ABCDEFGH\"><tpMeioPgto>12</tpMeioPgto><CNPJReceb>12345678000195</CNPJReceb><CNPJBasePSP>ABCDEFGH</CNPJBasePSP></pgto></pgtoVinc>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoPagamentoVinculado().toString());
    }
}
