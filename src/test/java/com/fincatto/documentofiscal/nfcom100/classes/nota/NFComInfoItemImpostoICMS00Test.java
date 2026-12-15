package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMS00Test {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS00 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS00().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS00 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS00().setAliquotaICMS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaICMSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS00 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00();
            objeto.setAliquotaICMS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS00().setValorICMS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS00 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00();
            objeto.setValorICMS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPercentualFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS00().setPercentualFundoCombatePobreza(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS00().setValorFundoCombatePobreza(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMS00 xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>00</CST><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS00>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00().toString());
    }
}
