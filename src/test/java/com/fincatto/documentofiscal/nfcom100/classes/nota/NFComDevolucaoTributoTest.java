package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComDevolucaoTributoTest {

    @Test
    public void naoDevePermitirPercentualDevolucaoTributoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComDevolucaoTributo().setPercentualDevolucaoTributo(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComDevolucaoTributo().setValorDevolucaoTributo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComDevolucaoTributo objeto = FabricaDeObjetosFakeNFCom.getNFComDevolucaoTributo();
            objeto.setValorDevolucaoTributo(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gDevTrib xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComDevolucaoTributo().toString());
    }
}
