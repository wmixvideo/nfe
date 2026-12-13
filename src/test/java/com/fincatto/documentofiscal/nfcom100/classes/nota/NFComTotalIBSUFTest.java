package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalIBSUFTest {

    @Test
    public void naoDevePermitirValorDiferimentoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSUF().setValorDiferimento(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDiferimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSUF objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSUF();
            objeto.setValorDiferimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSUF().setValorDevolucaoTributo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSUF objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSUF();
            objeto.setValorDevolucaoTributo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSUF().setValorIBSUF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSUF objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSUF();
            objeto.setValorIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSUF xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSUF>100.00</vIBSUF></gIBSUF>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalIBSUF().toString());
    }
}
