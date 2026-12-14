package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTributacaoIBSCBSTest {


    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoIBSCBS();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirClassificacaoTributariaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTributacaoIBSCBS().setClassificacaoTributaria("1234567"));
    }

    @Test
    public void naoDevePermitirClassificacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoIBSCBS();
            objeto.setClassificacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIndicadorDoacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTributacaoIBSCBS().setIndicadorDoacao("AB"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<IBSCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>000</CST><cClassTrib>123456</cClassTrib><indDoacao>1</indDoacao><gIBSCBS><vBC>100.00</vBC><gIBSUF><pIBSUF>17.50</pIBSUF><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSUF>100.00</vIBSUF></gIBSUF><gIBSMun><pIBSMun>17.50</pIBSMun><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSMun>100.00</vIBSMun></gIBSMun><vIBS>100.00</vIBS><gCBS><pCBS>17.50</pCBS><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><gALCZFMCBS><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gALCZFMCBS><vCBS>100.00</vCBS></gCBS><gTribRegular><CSTReg>000</CSTReg><cClassTribReg>123456</cClassTribReg><pAliqEfetRegIBSUF>17.50</pAliqEfetRegIBSUF><vTribRegIBSUF>100.00</vTribRegIBSUF><pAliqEfetRegIBSMun>17.50</pAliqEfetRegIBSMun><vTribRegIBSMun>100.00</vTribRegIBSMun><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gTribRegular><gTribCompraGov><pAliqIBSUF>17.50</pAliqIBSUF><vTribIBSUF>100.00</vTribIBSUF><pAliqIBSMun>17.50</pAliqIBSMun><vTribIBSMun>100.00</vTribIBSMun><pAliqCBS>17.50</pAliqCBS><vTribCBS>100.00</vTribCBS></gTribCompraGov></gIBSCBS><gTribSN><gIBSSN><pIBSSN>17.50</pIBSSN><vIBSSN>100.00</vIBSSN></gIBSSN><gCBSSN><pCBSSN>17.50</pCBSSN><vCBSSN>100.00</vCBSSN></gCBSSN></gTribSN><gEstornoCred><vIBSEstCred>100.00</vIBSEstCred><vCBSEstCred>100.00</vCBSEstCred></gEstornoCred></IBSCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTributacaoIBSCBS().toString());
    }

    @Test
    public void naoDevePermitirIndicadorDoacaoDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTributacaoIBSCBS().setIndicadorDoacao("0"));
    }
}
