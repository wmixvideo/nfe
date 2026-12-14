package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMS20Test {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS20 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPercentualReducaoBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setPercentualReducaoBaseCalculo(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirPercentualReducaoBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS20 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20();
            objeto.setPercentualReducaoBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS20 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setAliquotaICMS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaICMSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS20 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20();
            objeto.setAliquotaICMS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setValorICMS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS20 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20();
            objeto.setValorICMS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSDesoneradoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setValorICMSDesonerado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirCodigoBeneficioFiscalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS20().setCodigoBeneficioFiscal("ABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirPercentualFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setPercentualFundoCombatePobreza(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS20().setValorFundoCombatePobreza(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMS20 xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>20</CST><pRedBC>10.00</pRedBC><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS20>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20().toString());
    }

    @Test
    public void devePermitirCodigoBeneficioFiscalSomenteCom8Ou10Caracteres() {
        new NFComInfoItemImpostoICMS20().setCodigoBeneficioFiscal("RS123456");
        new NFComInfoItemImpostoICMS20().setCodigoBeneficioFiscal("RS12345678");
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS20().setCodigoBeneficioFiscal("RS1234567"));
    }
}
