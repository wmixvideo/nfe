package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComCBSTest {

    @Test
    public void naoDevePermitirAliquotaCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBS().setAliquotaCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBS objeto = FabricaDeObjetosFakeNFCom.getNFComCBS();
            objeto.setAliquotaCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBS().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBS objeto = FabricaDeObjetosFakeNFCom.getNFComCBS();
            objeto.setValorCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pCBS>17.50</pCBS><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><gALCZFMCBS><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gALCZFMCBS><vCBS>100.00</vCBS></gCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComCBS().toString());
    }
}
