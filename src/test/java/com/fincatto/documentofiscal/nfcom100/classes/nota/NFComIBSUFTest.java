package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComIBSUFTest {

    @Test
    public void naoDevePermitirAliquotaIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSUF().setAliquotaIBSUF(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSUF objeto = FabricaDeObjetosFakeNFCom.getNFComIBSUF();
            objeto.setAliquotaIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSUF().setValorIBSUF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSUF objeto = FabricaDeObjetosFakeNFCom.getNFComIBSUF();
            objeto.setValorIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSUF xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pIBSUF>17.50</pIBSUF><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSUF>100.00</vIBSUF></gIBSUF>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComIBSUF().toString());
    }
}
