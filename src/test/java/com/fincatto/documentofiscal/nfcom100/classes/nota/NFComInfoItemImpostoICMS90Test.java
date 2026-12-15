package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMS90Test {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS90 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS90();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirAliquotaICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setAliquotaICMS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setValorICMS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSDesoneradoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setValorICMSDesonerado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirCodigoBeneficioFiscalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS90().setCodigoBeneficioFiscal("ABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirPercentualFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setPercentualFundoCombatePobreza(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS90().setValorFundoCombatePobreza(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMS90 xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>90</CST><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS90>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS90().toString());
    }
}
