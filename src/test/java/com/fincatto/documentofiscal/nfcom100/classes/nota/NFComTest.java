package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class NFComTest {

    private static String assina(final NFCom nfcom) throws Exception {
        return new DFAssinaturaDigital(new NFComConfigFake()).assinarDocumento(nfcom.toString(), "infNFCom");
    }

    @Test
    public void deveGerarXmlAssinadoValidoNoSchemaOficial() throws Exception {
        final String xmlAssinado = assina(FabricaDeObjetosFakeNFCom.getNFCom());
        Assertions.assertTrue(DFXMLValidador.validaNFCom(xmlAssinado));
    }

    @Test
    public void assinaturaDeveSerValida() throws Exception {
        final String xmlAssinado = assina(FabricaDeObjetosFakeNFCom.getNFCom());
        Assertions.assertTrue(DFAssinaturaDigital.isValida(new ByteArrayInputStream(xmlAssinado.getBytes(StandardCharsets.UTF_8))));
    }

    @Test
    public void deveGerarIdNoPadraoDoSchema() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        Assertions.assertTrue(nfcom.getInfo().getIdentificador().matches("NFCom[0-9]{6}[A-Z0-9]{12}[0-9]{26}"));
        Assertions.assertTrue(nfcom.toString().contains("Id=\"" + nfcom.getInfo().getIdentificador() + "\""));
    }

    @Test
    public void deveLerXmlAssinadoDeVolta() throws Exception {
        final NFCom original = FabricaDeObjetosFakeNFCom.getNFCom();
        final String xmlAssinado = assina(original);
        final NFCom lido = new DFPersister().read(NFCom.class, xmlAssinado);
        Assertions.assertEquals(original.getInfo().getIdentificador(), lido.getInfo().getIdentificador());
        Assertions.assertEquals(original.getInfo().getIdentificacao().getNumero(), lido.getInfo().getIdentificacao().getNumero());
        Assertions.assertEquals(original.getInfo().getItens().get(0).getProduto().getValorProduto(), lido.getInfo().getItens().get(0).getProduto().getValorProduto());
        Assertions.assertNotNull(lido.getAssinatura());
        Assertions.assertTrue(DFXMLValidador.validaNFCom(lido.toString()));
    }

    @Test
    public void deveGerarXmlComIBSCBSValidoNoSchemaOficial() throws Exception {
        final String xmlAssinado = assina(FabricaDeObjetosFakeNFCom.getNFComComIBSCBS());
        Assertions.assertTrue(xmlAssinado.contains("<IBSCBS><CST>000</CST><cClassTrib>000001</cClassTrib><gIBSCBS><vBC>100.00</vBC>"));
        Assertions.assertTrue(DFXMLValidador.validaNFCom(xmlAssinado));
    }

    @Test
    public void schemaDeveRecusarNotaSemItem() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        final String xmlAssinado = assina(nfcom).replaceAll("<det .*</det>", "");
        Assertions.assertFalse(xmlAssinado.contains("<det"));
        Assertions.assertThrows(Exception.class, () -> DFXMLValidador.validaNFCom(xmlAssinado));
    }

    @Test
    public void naoDevePermitirInfoSuplementarNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFCom objeto = FabricaDeObjetosFakeNFCom.getNFCom();
            objeto.setInfoSuplementar(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIdentificadorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfo().setIdentificador("4326051234567800019562001000000123101234567"));
    }

    @Test
    public void grupoDeICMSDeveRecusarCstDeOutroGrupo() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS00().setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_20));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMS40().setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_90));
        new NFComInfoItemImpostoICMS40().setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_41);
    }

    @Test
    public void deveGerarXmlEsperadoComCamposNaOrdemDoSchema() throws Exception {
        final String xmlEsperado = "<NFCom xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><infNFCom versao=\"1.00\" Id=\"NFCom43260512345678000195620010000001231012345673\"><ide><cUF>43</cUF><tpAmb>2</tpAmb><mod>62</mod><serie>1</serie><nNF>123</nNF><cNF>1234567</cNF><cDV>3</cDV><dhEmi>2026-05-10T10:30:00-03:00</dhEmi><tpEmis>1</tpEmis><nSiteAutoriz>0</nSiteAutoriz><cMunFG>4314902</cMunFG><finNFCom>0</finNFCom><tpFat>0</tpFat><verProc>java-nfe-1.0</verProc></ide><emit><CNPJ>12345678000195</CNPJ><IE>0961234567</IE><CRT>3</CRT><xNome>TELECOM TESTE LTDA</xNome><xFant>TELECOM TESTE</xFant><enderEmit><xLgr>Rua dos Andradas</xLgr><nro>1000</nro><xBairro>Centro Historico</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90020000</CEP><UF>RS</UF><fone>5132101000</fone><email>fiscal@empresa.com.br</email></enderEmit></emit><dest><xNome>NF-E EMITIDA EM AMBIENTE DE HOMOLOGACAO - SEM VALOR FISCAL</xNome><CPF>12345678909</CPF><indIEDest>9</indIEDest><enderDest><xLgr>Avenida Ipiranga</xLgr><nro>6681</nro><xBairro>Partenon</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90619900</CEP><UF>RS</UF></enderDest></dest><assinante><iCodAssinante>998877</iCodAssinante><tpAssinante>3</tpAssinante><tpServUtil>4</tpServUtil><nContrato>CT-2026-0001</nContrato><dContratoIni>2026-01-01</dContratoIni></assinante><det nItem=\"1\"><prod><cProd>PLANO100</cProd><xProd>Plano de internet 100 Mbps</xProd><cClass>0400401</cClass><CFOP>5307</CFOP><uMed>4</uMed><qFaturada>1.00</qFaturada><vItem>100.00</vItem><vProd>100.00</vProd></prod><imposto><ICMS00><CST>00</CST><vBC>100.00</vBC><pICMS>17.00</pICMS><vICMS>17.00</vICMS></ICMS00><PIS><CST>01</CST><vBC>100.00</vBC><pPIS>0.65</pPIS><vPIS>0.65</vPIS></PIS><COFINS><CST>01</CST><vBC>100.00</vBC><pCOFINS>3.00</pCOFINS><vCOFINS>3.00</vCOFINS></COFINS><IBSCBS><CST>000</CST><cClassTrib>000001</cClassTrib><gIBSCBS><vBC>100.00</vBC><gIBSUF><pIBSUF>0.10</pIBSUF><vIBSUF>0.10</vIBSUF></gIBSUF><gIBSMun><pIBSMun>0.00</pIBSMun><vIBSMun>0.00</vIBSMun></gIBSMun><vIBS>0.10</vIBS><gCBS><pCBS>0.90</pCBS><vCBS>0.90</vCBS></gCBS></gIBSCBS></IBSCBS></imposto></det><total><vProd>100.00</vProd><ICMSTot><vBC>100.00</vBC><vICMS>17.00</vICMS><vICMSDeson>0.00</vICMSDeson><vFCP>0.00</vFCP></ICMSTot><vCOFINS>3.00</vCOFINS><vPIS>0.65</vPIS><vFUNTTEL>0.00</vFUNTTEL><vFUST>0.00</vFUST><vRetTribTot><vRetPIS>0.00</vRetPIS><vRetCofins>0.00</vRetCofins><vRetCSLL>0.00</vRetCSLL><vIRRF>0.00</vIRRF></vRetTribTot><vDesc>0.00</vDesc><vOutro>0.00</vOutro><vNF>100.00</vNF><IBSCBSTot><vBCIBSCBS>100.00</vBCIBSCBS><gIBS><gIBSUF><vDif>0.00</vDif><vDevTrib>0.00</vDevTrib><vIBSUF>0.10</vIBSUF></gIBSUF><gIBSMun><vDif>0.00</vDif><vDevTrib>0.00</vDevTrib><vIBSMun>0.00</vIBSMun></gIBSMun><vIBS>0.10</vIBS></gIBS><gCBS><vDif>0.00</vDif><vDevTrib>0.00</vDevTrib><vCBS>0.90</vCBS></gCBS></IBSCBSTot><vTotDFe>101.00</vTotDFe></total><gFat><CompetFat>202605</CompetFat><dVencFat>2026-06-10</dVencFat><dPerUsoIni>2026-04-01</dPerUsoIni><dPerUsoFim>2026-04-30</dPerUsoFim><codBarras>23790000000000000000000000000000000000000000</codBarras></gFat></infNFCom><infNFComSupl><qrCodNFCom><![CDATA[https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode?chNFCom=43260512345678000195620010000001231012345673&tpAmb=2]]></qrCodNFCom></infNFComSupl></NFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComComIBSCBS().toString());
    }
}
