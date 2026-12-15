package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComDiferimentoTest {

    @Test
    public void naoDevePermitirPercentualDiferimentoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComDiferimento().setPercentualDiferimento(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirPercentualDiferimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComDiferimento objeto = FabricaDeObjetosFakeNFCom.getNFComDiferimento();
            objeto.setPercentualDiferimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDiferimentoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComDiferimento().setValorDiferimento(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDiferimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComDiferimento objeto = FabricaDeObjetosFakeNFCom.getNFComDiferimento();
            objeto.setValorDiferimento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gDif xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pDif>17.50</pDif><vDif>100.00</vDif></gDif>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComDiferimento().toString());
    }
}
