package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMS51Test {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS51 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS51();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSDesoneradoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS51().setValorICMSDesonerado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirCodigoBeneficioFiscalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS51().setCodigoBeneficioFiscal("ABCDEFGHIJA"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMS51 xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>51</CST><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef></ICMS51>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS51().toString());
    }
}
