package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoTest {

    @Test
    public void naoDevePermitirIdentificacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setIdentificacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirEmitenteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setEmitente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDestinatarioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setDestinatario(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAssinanteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setAssinante(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirItensComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfo().setItens(java.util.Collections.nCopies(991, FabricaDeObjetosFakeNFCom.getNFComInfoItem())));
    }

    @Test
    public void naoDevePermitirItensNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setItens(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTotalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setTotal(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAutorizacaoDownloadComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfo().setAutorizacaoDownload(java.util.Collections.nCopies(11, FabricaDeObjetosFakeNFCom.getNFComInfoAutorizacaoDownload())));
    }

    @Test
    public void naoDevePermitirIdentificadorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfo objeto = FabricaDeObjetosFakeNFCom.getNFComInfo();
            objeto.setIdentificador(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<infNFCom versao=\"1.00\" Id=\"NFCom43260512345678000195620010000001231012345673\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><ide><cUF>43</cUF><tpAmb>2</tpAmb><mod>62</mod><serie>1</serie><nNF>123</nNF><cNF>1234567</cNF><cDV>4</cDV><dhEmi>2026-05-10T10:30:00-03:00</dhEmi><tpEmis>1</tpEmis><nSiteAutoriz>0</nSiteAutoriz><cMunFG>4314902</cMunFG><finNFCom>0</finNFCom><tpFat>0</tpFat><verProc>java-nfe-1.0</verProc></ide><emit><CNPJ>12345678000195</CNPJ><IE>0961234567</IE><CRT>3</CRT><xNome>TELECOM TESTE LTDA</xNome><xFant>TELECOM TESTE</xFant><enderEmit><xLgr>Rua dos Andradas</xLgr><nro>1000</nro><xBairro>Centro Historico</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90020000</CEP><UF>RS</UF><fone>5132101000</fone><email>fiscal@empresa.com.br</email></enderEmit></emit><dest><xNome>NF-E EMITIDA EM AMBIENTE DE HOMOLOGACAO - SEM VALOR FISCAL</xNome><CPF>12345678909</CPF><indIEDest>9</indIEDest><enderDest><xLgr>Avenida Ipiranga</xLgr><nro>6681</nro><xBairro>Partenon</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90619900</CEP><UF>RS</UF></enderDest></dest><assinante><iCodAssinante>998877</iCodAssinante><tpAssinante>3</tpAssinante><tpServUtil>4</tpServUtil><nContrato>CT-2026-0001</nContrato><dContratoIni>2026-01-01</dContratoIni></assinante><gSub><chNFCom>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chNFCom><gNF><CNPJ>12345678000195</CNPJ><mod>21</mod><serie>ABC</serie><nNF>12345678</nNF><CompetEmis>123456</CompetEmis><hash115>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hash115></gNF><motSub>01</motSub></gSub><gCofat><chNFComLocal>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chNFComLocal><gNF><CNPJ>12345678000195</CNPJ><mod>21</mod><serie>ABC</serie><nNF>12345678</nNF><CompetEmis>123456</CompetEmis><hash115>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hash115></gNF></gCofat><det nItem=\"1\"><prod><cProd>PLANO100</cProd><xProd>Plano de internet 100 Mbps</xProd><cClass>0400401</cClass><CFOP>5307</CFOP><uMed>4</uMed><qFaturada>1.00</qFaturada><vItem>100.00</vItem><vProd>100.00</vProd></prod><imposto><ICMS00><CST>00</CST><vBC>100.00</vBC><pICMS>17.00</pICMS><vICMS>17.00</vICMS></ICMS00><PIS><CST>01</CST><vBC>100.00</vBC><pPIS>0.65</pPIS><vPIS>0.65</vPIS></PIS><COFINS><CST>01</CST><vBC>100.00</vBC><pCOFINS>3.00</pCOFINS><vCOFINS>3.00</vCOFINS></COFINS></imposto></det><pgtoVinc><pgto nPag=\"12\" idTransacao=\"ABCDEFGH\"><tpMeioPgto>12</tpMeioPgto><CNPJReceb>12345678000195</CNPJReceb><CNPJBasePSP>ABCDEFGH</CNPJBasePSP></pgto></pgtoVinc><total><vProd>100.00</vProd><ICMSTot><vBC>100.00</vBC><vICMS>17.00</vICMS><vICMSDeson>0.00</vICMSDeson><vFCP>0.00</vFCP></ICMSTot><vCOFINS>3.00</vCOFINS><vPIS>0.65</vPIS><vFUNTTEL>0.00</vFUNTTEL><vFUST>0.00</vFUST><vRetTribTot><vRetPIS>0.00</vRetPIS><vRetCofins>0.00</vRetCofins><vRetCSLL>0.00</vRetCSLL><vIRRF>0.00</vIRRF></vRetTribTot><vDesc>0.00</vDesc><vOutro>0.00</vOutro><vNF>100.00</vNF></total><gFidelidade><qtdSaldoPts>12345678</qtdSaldoPts><dRefSaldoPts>2026-01-15</dRefSaldoPts><qtdPtsResg>12345678</qtdPtsResg><dRefResgPts>2026-01-15</dRefResgPts></gFidelidade><gFat><CompetFat>202605</CompetFat><dVencFat>2026-06-10</dVencFat><dPerUsoIni>2026-04-01</dPerUsoIni><dPerUsoFim>2026-04-30</dPerUsoFim><codBarras>23790000000000000000000000000000000000000000</codBarras></gFat><gFatCentral><CNPJ>12345678000195</CNPJ><cUF>43</cUF></gFatCentral><autXML><CNPJ>12345678000195</CNPJ><CPF>12345678909</CPF></autXML><infAdic><infAdFisco>ABCDEFGH</infAdFisco><infCpl>Informacao complementar</infCpl></infAdic><gRespTec><CNPJ>12345678000195</CNPJ><xContato>ABCDEFGH</xContato><email>fiscal@empresa.com.br</email><fone>5132101000</fone><idCSRT>123</idCSRT><hashCSRT>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hashCSRT></gRespTec></infNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfo().toString());
    }
}
