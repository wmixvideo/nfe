package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoTotalICMSTest {

    @Test
    public void naoDevePermitirValorTotalBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalICMS().setValorTotalBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalICMS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalICMS();
            objeto.setValorTotalBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalICMS().setValorTotalICMS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalICMSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalICMS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalICMS();
            objeto.setValorTotalICMS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalICMSDesoneradoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalICMS().setValorTotalICMSDesonerado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalICMSDesoneradoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalICMS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalICMS();
            objeto.setValorTotalICMSDesonerado(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalICMS().setValorTotalFundoCombatePobreza(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalFundoCombatePobrezaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalICMS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalICMS();
            objeto.setValorTotalFundoCombatePobreza(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMSTot xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBC>100.00</vBC><vICMS>100.00</vICMS><vICMSDeson>100.00</vICMSDeson><vFCP>100.00</vFCP></ICMSTot>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoTotalICMS().toString());
    }
}
