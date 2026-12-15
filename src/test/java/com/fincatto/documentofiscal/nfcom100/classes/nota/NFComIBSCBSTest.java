package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComIBSCBSTest {

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSCBS().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComIBSCBS();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIbsUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComIBSCBS();
            objeto.setIbsUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIbsMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComIBSCBS();
            objeto.setIbsMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSCBS().setValorIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComIBSCBS();
            objeto.setValorIBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCbsNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComIBSCBS();
            objeto.setCbs(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBC>100.00</vBC><gIBSUF><pIBSUF>17.50</pIBSUF><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSUF>100.00</vIBSUF></gIBSUF><gIBSMun><pIBSMun>17.50</pIBSMun><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSMun>100.00</vIBSMun></gIBSMun><vIBS>100.00</vIBS><gCBS><pCBS>17.50</pCBS><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><gALCZFMCBS><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gALCZFMCBS><vCBS>100.00</vCBS></gCBS><gTribRegular><CSTReg>000</CSTReg><cClassTribReg>123456</cClassTribReg><pAliqEfetRegIBSUF>17.50</pAliqEfetRegIBSUF><vTribRegIBSUF>100.00</vTribRegIBSUF><pAliqEfetRegIBSMun>17.50</pAliqEfetRegIBSMun><vTribRegIBSMun>100.00</vTribRegIBSMun><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gTribRegular><gTribCompraGov><pAliqIBSUF>17.50</pAliqIBSUF><vTribIBSUF>100.00</vTribIBSUF><pAliqIBSMun>17.50</pAliqIBSMun><vTribIBSMun>100.00</vTribIBSMun><pAliqCBS>17.50</pAliqCBS><vTribCBS>100.00</vTribCBS></gTribCompraGov></gIBSCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComIBSCBS().toString());
    }
}
