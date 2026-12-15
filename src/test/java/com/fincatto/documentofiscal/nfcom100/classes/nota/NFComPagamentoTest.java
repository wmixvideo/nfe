package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComPagamentoTest {

    @Test
    public void naoDevePermitirTipoMeioPagamentoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setTipoMeioPagamento("123"));
    }

    @Test
    public void naoDevePermitirTipoMeioPagamentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComPagamento();
            objeto.setTipoMeioPagamento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCnpjRecebedorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setCnpjRecebedor("123"));
    }

    @Test
    public void naoDevePermitirCnpjRecebedorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComPagamento();
            objeto.setCnpjRecebedor(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCnpjBasePSPComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setCnpjBasePSP("ABCDEFGHI"));
    }

    @Test
    public void naoDevePermitirCnpjBasePSPNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComPagamento();
            objeto.setCnpjBasePSP(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroPagamentoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setNumeroPagamento("1234"));
    }

    @Test
    public void naoDevePermitirNumeroPagamentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComPagamento();
            objeto.setNumeroPagamento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIdentificadorTransacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setIdentificadorTransacao("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEF"));
    }

    @Test
    public void naoDevePermitirIdentificadorTransacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComPagamento();
            objeto.setIdentificadorTransacao(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<pgto nPag=\"12\" idTransacao=\"ABCDEFGH\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpMeioPgto>12</tpMeioPgto><CNPJReceb>12345678000195</CNPJReceb><CNPJBasePSP>ABCDEFGH</CNPJBasePSP></pgto>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComPagamento().toString());
    }

    @Test
    public void naoDevePermitirNumeroPagamentoForaDoPadrao() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setNumeroPagamento("0"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComPagamento().setNumeroPagamento("991"));
        new NFComPagamento().setNumeroPagamento("990");
    }
}
