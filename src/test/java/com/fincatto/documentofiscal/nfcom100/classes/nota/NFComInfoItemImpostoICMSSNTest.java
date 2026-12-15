package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMSSNTest {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSSN objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSSN();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIndicadorSimplesNacionalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMSSN().setIndicadorSimplesNacional("AB"));
    }

    @Test
    public void naoDevePermitirIndicadorSimplesNacionalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSSN objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSSN();
            objeto.setIndicadorSimplesNacional(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMSSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>90</CST><indSN>1</indSN></ICMSSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSSN().toString());
    }

    @Test
    public void naoDevePermitirIndicadorSimplesNacionalDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMSSN().setIndicadorSimplesNacional("0"));
    }
}
