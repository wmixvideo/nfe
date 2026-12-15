package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMS40Test {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMS40 objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS40();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSDesoneradoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMS40().setValorICMSDesonerado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirCodigoBeneficioFiscalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS40().setCodigoBeneficioFiscal("ABCDEFGHIJA"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMS40 xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>40</CST><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef></ICMS40>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS40().toString());
    }
}
