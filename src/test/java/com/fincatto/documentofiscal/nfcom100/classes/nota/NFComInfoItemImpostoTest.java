package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoTest {

    @Test
    public void naoDevePermitirIndicadorSemCSTComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImposto().setIndicadorSemCST("AB"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<imposto xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><ICMS00><CST>00</CST><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS00><ICMS20><CST>20</CST><pRedBC>10.00</pRedBC><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS20><ICMS40><CST>40</CST><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef></ICMS40><ICMS51><CST>51</CST><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef></ICMS51><ICMS90><CST>90</CST><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><vICMSDeson>100.00</vICMSDeson><cBenef>ABCDEFGH</cBenef><pFCP>17.50</pFCP><vFCP>100.00</vFCP></ICMS90><ICMSSN><CST>90</CST><indSN>1</indSN></ICMSSN><gICMSPrevistoPagtoAntecip><vICMSPrevisto>100.00</vICMSPrevisto></gICMSPrevistoPagtoAntecip><ICMSUFDest cUFDest=\"43\"><vBCUFDest>100.00</vBCUFDest><pFCPUFDest>10.00</pFCPUFDest><pICMSUFDest>10.00</pICMSUFDest><vFCPUFDest>100.00</vFCPUFDest><vICMSUFDest>100.00</vICMSUFDest><vICMSUFEmi>100.00</vICMSUFEmi><cBenefUFDest>ABCDEFGH</cBenefUFDest></ICMSUFDest><indSemCST>1</indSemCST><PIS><CST>01</CST><vBC>100.00</vBC><pPIS>17.50</pPIS><vPIS>100.00</vPIS></PIS><COFINS><CST>01</CST><vBC>100.00</vBC><pCOFINS>17.50</pCOFINS><vCOFINS>100.00</vCOFINS></COFINS><FUST><vBC>100.00</vBC><pFUST>17.50</pFUST><vFUST>100.00</vFUST></FUST><FUNTTEL><vBC>100.00</vBC><pFUNTTEL>17.50</pFUNTTEL><vFUNTTEL>100.00</vFUNTTEL></FUNTTEL><retTrib><vRetPIS>1.2345</vRetPIS><vRetCofins>1.2345</vRetCofins><vRetCSLL>1.2345</vRetCSLL><vBCIRRF>1.2345</vBCIRRF><vIRRF>1.2345</vIRRF></retTrib><IBSCBS><CST>000</CST><cClassTrib>123456</cClassTrib><indDoacao>1</indDoacao><gIBSCBS><vBC>100.00</vBC><gIBSUF><pIBSUF>17.50</pIBSUF><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSUF>100.00</vIBSUF></gIBSUF><gIBSMun><pIBSMun>17.50</pIBSMun><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSMun>100.00</vIBSMun></gIBSMun><vIBS>100.00</vIBS><gCBS><pCBS>17.50</pCBS><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><gALCZFMCBS><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gALCZFMCBS><vCBS>100.00</vCBS></gCBS><gTribRegular><CSTReg>000</CSTReg><cClassTribReg>123456</cClassTribReg><pAliqEfetRegIBSUF>17.50</pAliqEfetRegIBSUF><vTribRegIBSUF>100.00</vTribRegIBSUF><pAliqEfetRegIBSMun>17.50</pAliqEfetRegIBSMun><vTribRegIBSMun>100.00</vTribRegIBSMun><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gTribRegular><gTribCompraGov><pAliqIBSUF>17.50</pAliqIBSUF><vTribIBSUF>100.00</vTribIBSUF><pAliqIBSMun>17.50</pAliqIBSMun><vTribIBSMun>100.00</vTribIBSMun><pAliqCBS>17.50</pAliqCBS><vTribCBS>100.00</vTribCBS></gTribCompraGov></gIBSCBS><gTribSN><gIBSSN><pIBSSN>17.50</pIBSSN><vIBSSN>100.00</vIBSSN></gIBSSN><gCBSSN><pCBSSN>17.50</pCBSSN><vCBSSN>100.00</vCBSSN></gCBSSN></gTribSN><gEstornoCred><vIBSEstCred>100.00</vIBSEstCred><vCBSEstCred>100.00</vCBSEstCred></gEstornoCred></IBSCBS></imposto>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImposto().toString());
    }

    @Test
    public void naoDevePermitirIndicadorSemCSTDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImposto().setIndicadorSemCST("0"));
    }
}
