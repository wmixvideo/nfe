package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFCodigoAtividadeSimplesNacional;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.nfe400.classes.NFRegimeTributario;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoRegimeIBSCBS;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.math.BigDecimal;
import java.time.YearMonth;

/**
 * NT 2026.005 v1.00 - campos do Simples Nacional (tpRegimeIBSCBS, cAtivSN, gTribSN), pacote PL_010h_v1.03.
 */
public class NFNotaInfoIBSCBSSimplesNacionalTest {

    private static NFNotaInfoItemImpostoIBSCBS ibsCbsComTribSN(final NFNotaInfoItemImpostoIBSCBSTribSN tribSN) {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGrupoTributacaoSimplesNacional(tribSN);
        return ibsCbs;
    }

    @Test
    public void deveValidarNotaCompletaComCamposDoSimplesNacionalNoXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfo info = nota.getInfo();
        info.getEmitente().setRegimeTributario(NFRegimeTributario.SIMPLES_NACIONAL);
        info.getEmitente().setTipoRegimeIBSCBS(NFTipoRegimeIBSCBS.SIMPLES_NACIONAL_REGIME_REGULAR);
        info.getEmitente().setInscricaoSuframa("123456789");
        for (final NFNotaInfoItem item : info.getItens()) {
            item.getProduto().setCodigoAtividadeSimplesNacional(NFCodigoAtividadeSimplesNacional.REVENDA_OU_INDUSTRIALIZACAO_ANEXO_I);
            item.getImposto().setIbsCbs(ibsCbsComTribSN(FabricaDeObjetosFake.getNFNotaInfoItemImpostoIBSCBSTribSN()));
        }
        final NFNotaInfoIBSCBSTot ibsCbsTot = new NFNotaInfoIBSCBSTot();
        ibsCbsTot.setVBCIBSCBS(new BigDecimal("1000.00"));
        ibsCbsTot.setGrupoTributacaoSimplesNacional(FabricaDeObjetosFake.getNFNotaInfoIBSCBSTotTribSN());
        info.getTotal().setIbscbsTot(ibsCbsTot);

        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<tpRegimeIBSCBS>1</tpRegimeIBSCBS>"), xml);
        Assertions.assertTrue(xml.contains("<cAtivSN>01</cAtivSN>"), xml);
        try {
            DFXMLValidador.validaNota400(xml);
            Assertions.fail("Esperava falha de validacao apenas pela ausencia da assinatura (Signature)");
        } catch (final SAXParseException e) {
            Assertions.assertTrue(e.getMessage().contains("Signature"), e.getMessage());
        }
    }

    @Test
    public void deveGerarXmlDoItemSimplesNacionalComIBSECBS() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = ibsCbsComTribSN(FabricaDeObjetosFake.getNFNotaInfoItemImpostoIBSCBSTribSN());

        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBS><CST>000</CST><cClassTrib>000001</cClassTrib>"
                + "<gTribSN><gIBSSN><pIBSSN>1.25</pIBSSN><vIBSSN>12.50</vIBSSN></gIBSSN>"
                + "<gCBSSN><pCBSSN>2.75</pCBSSN><vCBSSN>27.50</vCBSSN></gCBSSN></gTribSN>"
                + "</NFNotaInfoItemImpostoIBSCBS>", ibsCbs.toString());
    }

    @Test
    public void naoDeveGerarGIBSSNQuandoNaoInformado() {
        final NFNotaInfoItemImpostoIBSCBSTribSN tribSN = FabricaDeObjetosFake.getNFNotaInfoItemImpostoIBSCBSTribSN();
        tribSN.setGIBSSN(null);

        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBS><CST>000</CST><cClassTrib>000001</cClassTrib>"
                + "<gTribSN><gCBSSN><pCBSSN>2.75</pCBSSN><vCBSSN>27.50</vCBSSN></gCBSSN></gTribSN>"
                + "</NFNotaInfoItemImpostoIBSCBS>", ibsCbsComTribSN(tribSN).toString());
    }

    @Test
    public void naoDeveGerarGTribSNQuandoNaoInformado() {
        final String xml = ibsCbsComTribSN(null).toString();
        Assertions.assertFalse(xml.contains("gTribSN"), xml);
        final NFNotaInfoIBSCBSTot tot = new NFNotaInfoIBSCBSTot();
        tot.setVBCIBSCBS(BigDecimal.TEN);
        Assertions.assertFalse(tot.toString().contains("gTribSN"), tot.toString());
    }

    @Test
    public void deveGerarGTribSNDepoisDoAjusteCompetenciaEAntesDoEstornoCredito() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = ibsCbsComTribSN(FabricaDeObjetosFake.getNFNotaInfoItemImpostoIBSCBSTribSN());
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(BigDecimal.ONE);
        estorno.setValorCbsEstornado(BigDecimal.ONE);
        ibsCbs.setGrupoEstornoCredito(estorno);
        final NFNotaInfoItemImpostoIBSCBS.GrupoAjusteCompetencia ajuste = new NFNotaInfoItemImpostoIBSCBS.GrupoAjusteCompetencia();
        ajuste.setDataCompetenciaApuracao(YearMonth.of(2027, 1));
        ajuste.setValorIBS(BigDecimal.ONE);
        ajuste.setValorCBS(BigDecimal.ONE);
        ibsCbs.setGrupoAjusteCompetencia(ajuste);

        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBS><CST>000</CST><cClassTrib>000001</cClassTrib>"
                + "<gAjusteCompet><competApur>2027-01</competApur><vIBS>1.00</vIBS><vCBS>1.00</vCBS></gAjusteCompet>"
                + "<gTribSN><gIBSSN><pIBSSN>1.25</pIBSSN><vIBSSN>12.50</vIBSSN></gIBSSN><gCBSSN><pCBSSN>2.75</pCBSSN><vCBSSN>27.50</vCBSSN></gCBSSN></gTribSN>"
                + "<gEstornoCred><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>1.00</vCBSEstCred></gEstornoCred></NFNotaInfoItemImpostoIBSCBS>", ibsCbs.toString());
    }

    @Test
    public void deveGerarXmlDoTotalSimplesNacional() {
        final NFNotaInfoIBSCBSTot ibsCbsTot = new NFNotaInfoIBSCBSTot();
        ibsCbsTot.setVBCIBSCBS(new BigDecimal("1000.00"));
        ibsCbsTot.setGrupoTributacaoSimplesNacional(FabricaDeObjetosFake.getNFNotaInfoIBSCBSTotTribSN());

        Assertions.assertEquals("<NFNotaInfoIBSCBSTot><vBCIBSCBS>1000.00</vBCIBSCBS>"
                + "<gTribSN><vIBSSN>12.50</vIBSSN><vCBSSN>27.50</vCBSSN></gTribSN>"
                + "</NFNotaInfoIBSCBSTot>", ibsCbsTot.toString());
    }

    @Test
    public void deveGerarELerTotalSemBaseDeCalculo() throws Exception {
        final NFNotaInfoIBSCBSTot ibsCbsTot = new NFNotaInfoIBSCBSTot();
        ibsCbsTot.setGrupoTributacaoSimplesNacional(FabricaDeObjetosFake.getNFNotaInfoIBSCBSTotTribSN());

        final String xml = "<NFNotaInfoIBSCBSTot><gTribSN><vIBSSN>12.50</vIBSSN><vCBSSN>27.50</vCBSSN></gTribSN></NFNotaInfoIBSCBSTot>";
        Assertions.assertEquals(xml, ibsCbsTot.toString());
        Assertions.assertNull(new DFPersister().read(NFNotaInfoIBSCBSTot.class, xml).getVBCIBSCBS());
    }

    @Test
    public void naoDevePermitirAliquotasForaDoTipoTDec0302a04RTC() {
        final NFNotaInfoItemImpostoIBSCBSTribSN.GIBSSN ibs = new NFNotaInfoItemImpostoIBSCBSTribSN.GIBSSN();
        final NFNotaInfoItemImpostoIBSCBSTribSN.GCBSSN cbs = new NFNotaInfoItemImpostoIBSCBSTribSN.GCBSSN();
        // limite: 3 inteiros e ate 4 casas decimais
        ibs.setPIBSSN(new BigDecimal("999.9999"));
        cbs.setPCBSSN(new BigDecimal("999.9999"));
        Assertions.assertEquals("999.9999", ibs.getPIBSSN());
        Assertions.assertEquals("999.9999", cbs.getPCBSSN());
        Assertions.assertThrows(NumberFormatException.class, () -> ibs.setPIBSSN(new BigDecimal("1000.00")));
        Assertions.assertThrows(NumberFormatException.class, () -> cbs.setPCBSSN(new BigDecimal("1000.00")));
        Assertions.assertThrows(NumberFormatException.class, () -> ibs.setPIBSSN(new BigDecimal("1.12345")));
        Assertions.assertThrows(NumberFormatException.class, () -> cbs.setPCBSSN(new BigDecimal("1.12345")));
        Assertions.assertThrows(NumberFormatException.class, () -> ibs.setPIBSSN(new BigDecimal("-1.00")));
        Assertions.assertThrows(NumberFormatException.class, () -> cbs.setPCBSSN(new BigDecimal("-1.00")));
    }

    @Test
    public void naoDevePermitirValoresForaDoTipoTDec1302RTC() {
        final NFNotaInfoItemImpostoIBSCBSTribSN.GIBSSN ibs = new NFNotaInfoItemImpostoIBSCBSTribSN.GIBSSN();
        final NFNotaInfoItemImpostoIBSCBSTribSN.GCBSSN cbs = new NFNotaInfoItemImpostoIBSCBSTribSN.GCBSSN();
        final NFNotaInfoIBSCBSTot.GTribSN tot = new NFNotaInfoIBSCBSTot.GTribSN();
        // limite: 13 inteiros e 2 casas decimais
        final BigDecimal maximo = new BigDecimal("9999999999999.99");
        ibs.setVIBSSN(maximo);
        cbs.setVCBSSN(maximo);
        tot.setVIBSSN(maximo);
        tot.setVCBSSN(maximo);
        Assertions.assertEquals("9999999999999.99", tot.getVCBSSN());
        for (final String invalido : new String[]{"10000000000000.00", "1.123", "-1.00"}) {
            final BigDecimal valor = new BigDecimal(invalido);
            Assertions.assertThrows(NumberFormatException.class, () -> ibs.setVIBSSN(valor), invalido);
            Assertions.assertThrows(NumberFormatException.class, () -> cbs.setVCBSSN(valor), invalido);
            Assertions.assertThrows(NumberFormatException.class, () -> tot.setVIBSSN(valor), invalido);
            Assertions.assertThrows(NumberFormatException.class, () -> tot.setVCBSSN(valor), invalido);
        }
    }

    @Test
    public void deveGerarCAtivSNDepoisDoIndicadorBemMovelUsado() {
        final NFNotaInfoItemProduto produto = FabricaDeObjetosFake.getNFNotaInfoItemProduto();
        produto.setIndicadorBemMovelUsado("1");
        produto.setCodigoAtividadeSimplesNacional(NFCodigoAtividadeSimplesNacional.OPERACOES_NAO_TRIBUTAVEIS);
        Assertions.assertEquals("<NFNotaInfoItemProduto><cProd>ohVRInAS7jw8LNDP4WWjssSjBHK8nJRERnAeRMcsUokF3YItT93fBto3zZcq</cProd><cEAN>36811963532505</cEAN><xProd>OBS0ztekCoG0DSSVcQwPKRV2fV842Pye7mED13P4zoDczcXi4AMNvQ7BKBLnHtLc2Z9fuIY1pcKmXSK1IJQSLEs5QWvVGyC74DyJuIM0X7L0cqWPZQii5JtP</xProd>"
                + "<NCM>99999999</NCM><NVE>AZ0123</NVE><CEST>9999999</CEST><EXTIPI>999</EXTIPI>"
                + "<CFOP>1302</CFOP><uCom>Bta64y</uCom><qCom>9999999999.9999</qCom><vUnCom>9999999999.9999999999</vUnCom><vProd>999999999999.99</vProd><vUnComLiq>9999999999.9999999999</vUnComLiq><vProdLiq>999999999999.99</vProdLiq>"
                + "<cEANTrib>36811963532505</cEANTrib><uTrib>7wqG4h</uTrib><qTrib>9999999999.9999</qTrib><vUnTrib>9999999999.9999999999</vUnTrib><vFrete>999999999999.99</vFrete><vSeg>999999999999.99</vSeg><vDesc>999999999999.99</vDesc><vOutro>999999999999.99</vOutro>"
                + "<indTot>1</indTot><indBemMovelUsado>1</indBemMovelUsado><cAtivSN>90</cAtivSN>"
                + "<DI><nDI>ZRJihqWLyHnb</nDI><dDI>2014-02-02</dDI><xLocDesemb>kiVfWKB94ggsrWND0XBXwEjJkoiTXhkmX9qKGKzjpnEHHp852bDkYeEUkzpU</xLocDesemb><UFDesemb>RS</UFDesemb><dDesemb>2014-01-01</dDesemb><tpViaTransp>4</tpViaTransp><vAFRMM>999999999999.99</vAFRMM><tpIntermedio>3</tpIntermedio><CNPJ>12345678901234</CNPJ><UFTerceiro>RS</UFTerceiro><cExportador>E9jBqM65b0MiCiRnYil203iNGJOSZs8iU1KGmQsj2N0kw6QMuvhbsQosFGcU</cExportador><adi><nAdicao>999</nAdicao><nSeqAdic>999</nSeqAdic><cFabricante>sA2FBRFMMNgF1AKRDDXYOlc3zGvzEc69l6zQ5O5uAUe82XZ3szQfw01DW0Ki</cFabricante><vDescDI>999999999999.99</vDescDI><nDraw>99999999999</nDraw></adi></DI>"
                + "<xPed>NNxQ9nrQ3HCe5Mc</xPed><nItemPed>999999</nItemPed>"
                + "<rastro><nLote>yq50jVDZsvQVNuWoS45U</nLote><qLote>9999999.999</qLote><dFab>2014-01-01</dFab><dVal>2015-01-01</dVal></rastro><med><cProdANVISA>1234567890123</cProdANVISA><vPMC>999999999999.99</vPMC></med></NFNotaInfoItemProduto>", produto.toString());
    }

    @Test
    public void deveGerarTpRegimeIBSCBSDepoisDoCRTEAntesDoISUFEmit() {
        final NFNotaInfoEmitente emitente = FabricaDeObjetosFake.getNFNotaInfoEmitente();
        emitente.setRegimeTributario(NFRegimeTributario.NORMAL);
        emitente.setTipoRegimeIBSCBS(NFTipoRegimeIBSCBS.NORMAL_OPCAO_PENDENTE_SIMPLES_NACIONAL_REGIME_REGULAR);
        emitente.setInscricaoSuframa("123456789");
        Assertions.assertEquals("<NFNotaInfoEmitente><CPF>12345678901</CPF><xNome>Rhass3yMarv7W26gljGNMGXXyPZfSFDEiN472mTU7UWxokviyHMfeD7vCVg3</xNome><xFant>TKuTABBqcwEOeMwQepTIAvhOPx8qDf8Q5C8fbGgjonxl1ML9NErg9yVk2bGn</xFant>"
                + "<enderEmit><xLgr>NKwaAJ5ZJ49aQYmqBvxMhBzkGUqvtXnqusGEtjDzKCXPGwrEZCS8LGKHyBbV</xLgr><nro>11mzXHR8rZTgfE35EqfGhiShiIwQfLCAziFDXVgs3EjLSPkZkCvfGNLMEf5y</nro><xCpl>Fr3gSvoAeKbGpQD3r98KFeB50P3Gq14XBVsv5fpiaBvJ3HTOpREiwYGs20Xw</xCpl><xBairro>67LQFlXOBK0JqAE1rFi2CEyUGW5Z8QmmHhzmZ9GABVLKa9AbV0uFR0onl7nU</xBairro><cMun>9999999</cMun><xMun>s1Cr2hWP6bptQ80A9vWBuTaODR1U82LtKQi1DEm3LsAXu9AbkSeCtfXJVTKG</xMun><UF>RS</UF><CEP>88095550</CEP><cPais>1058</cPais><fone>12345678901324</fone></enderEmit>"
                + "<IE>12345678901234</IE><IEST>84371964648860</IEST><IM>zjfBnFVG8TBq8iW</IM><CNAE>0111111</CNAE>"
                + "<CRT>3</CRT><tpRegimeIBSCBS>4</tpRegimeIBSCBS><ISUFEmit>123456789</ISUFEmit></NFNotaInfoEmitente>", emitente.toString());
    }

    @Test
    public void naoDevePermitirInscricaoSuframaEmitenteForaDoPadrao() {
        final NFNotaInfoEmitente emitente = new NFNotaInfoEmitente();
        emitente.setInscricaoSuframa("12345678");
        Assertions.assertEquals("12345678", emitente.getInscricaoSuframa());
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567"));
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567890"));
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567A"));
    }

    @Test
    public void naoDeveGerarTpRegimeIBSCBSNemCAtivSNQuandoNaoInformados() {
        Assertions.assertFalse(FabricaDeObjetosFake.getNFNotaInfoEmitente().toString().contains("tpRegimeIBSCBS"));
        Assertions.assertFalse(FabricaDeObjetosFake.getNFNotaInfoItemProduto().toString().contains("cAtivSN"));
    }
}
