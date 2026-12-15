package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalCBSTest {

    @Test
    public void naoDevePermitirValorDiferimentoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalCBS().setValorDiferimento(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDiferimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalCBS();
            objeto.setValorDiferimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalCBS().setValorDevolucaoTributo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalCBS();
            objeto.setValorDevolucaoTributo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalCBS().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalCBS();
            objeto.setValorCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vCBS>100.00</vCBS></gCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalCBS().toString());
    }
}
