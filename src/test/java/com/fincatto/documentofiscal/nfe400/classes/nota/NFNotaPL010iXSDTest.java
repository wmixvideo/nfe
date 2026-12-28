package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFCodigoOperacaoContranota;
import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorTributoEstornoPerda;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.Collections;

/**
 * Campos do PL_010i_v1.03 validados contra o leiauteNFe_v4.00.xsd.
 */
public class NFNotaPL010iXSDTest {

    private static final String CHAVE = NFNotaInfoItemPagamentoAntecipadoTest.CHAVE;

    @Test
    public void deveGerarGruposNovosDoEmitenteNaOrdemDoXSD() {
        final NFNotaInfoEmitente emitente = FabricaDeObjetosFake.getNFNotaInfoEmitente();
        emitente.setInscricaoSuframa("123456789");
        emitente.setIdentificacaoAdicional(getIdentificacaoAdicional());
        emitente.setGrupoContranotaProdutorRural(getContranota());
        Assertions.assertTrue(emitente.toString().endsWith("</CRT><ISUFEmit>123456789</ISUFEmit><gIdentificacaoAdicional><CNPJAdicional>12345678901234</CNPJAdicional></gIdentificacaoAdicional>"
                + "<gContranotaPR><cIndOpCN>1</cIndOpCN></gContranotaPR></NFNotaInfoEmitente>"), emitente.toString());
    }

    @Test
    public void naoDeveGerarISUFEmitQuandoNulo() {
        Assertions.assertFalse(FabricaDeObjetosFake.getNFNotaInfoEmitente().toString().contains("ISUFEmit"));
    }

    @Test
    public void naoDevePermitirInscricaoSuframaEmitenteForaDoPadrao() {
        final NFNotaInfoEmitente emitente = new NFNotaInfoEmitente();
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567"));
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567890"));
        Assertions.assertThrows(IllegalStateException.class, () -> emitente.setInscricaoSuframa("1234567A"));
        emitente.setInscricaoSuframa("12345678");
    }

    @Test
    public void deveGerarCamposNovosDoDestinatarioNaOrdemDoXSD() {
        final NFNotaInfoDestinatario destinatario = FabricaDeObjetosFake.getNFNotaInfoDestinatario();
        destinatario.setCodigoCIBObra("123456789012");
        destinatario.setIdentificacaoAdicional(getIdentificacaoAdicional());
        Assertions.assertTrue(destinatario.toString().endsWith("</email><cCIBObra>123456789012</cCIBObra>"
                + "<gIdentificacaoAdicional><CNPJAdicional>12345678901234</CNPJAdicional></gIdentificacaoAdicional></NFNotaInfoDestinatario>"), destinatario.toString());
    }

    @Test
    public void naoDevePermitirCodigoCIBObraComTamanhoDiferenteDe12() {
        final NFNotaInfoDestinatario destinatario = new NFNotaInfoDestinatario();
        Assertions.assertThrows(IllegalStateException.class, () -> destinatario.setCodigoCIBObra("12345678901"));
        Assertions.assertThrows(IllegalStateException.class, () -> destinatario.setCodigoCIBObra("1234567890123"));
    }

    @Test
    public void naoDevePermitirNumeroDPIForaDoPadrao() {
        final NFNotaInfoItemProduto produto = new NFNotaInfoItemProduto();
        Assertions.assertThrows(IllegalStateException.class, () -> produto.setNumeroDPI("192600000000001"));
        Assertions.assertThrows(IllegalStateException.class, () -> produto.setNumeroDPI("20260000000001"));
        Assertions.assertThrows(IllegalStateException.class, () -> produto.setNumeroDPI("2026000000000012"));
        produto.setNumeroDPI("202600000000001");
    }

    @Test
    public void identificacaoProdutoDeveSerExclusivaComDemaisGruposDoChoice() {
        final NFNotaInfoItemProduto produto = new NFNotaInfoItemProduto();
        produto.setNumeroRECOPI("12345678901234567890");
        Assertions.assertThrows(IllegalStateException.class, () -> produto.setIdentificacaoProduto(NFNotaInfoItemProdutoIdentificacaoTest.getIdentificacao()));

        final NFNotaInfoItemProduto outro = new NFNotaInfoItemProduto();
        outro.setIdentificacaoProduto(NFNotaInfoItemProdutoIdentificacaoTest.getIdentificacao());
        Assertions.assertThrows(IllegalStateException.class, () -> outro.setNumeroRECOPI("12345678901234567890"));
    }

    @Test
    public void deveGerarGRedBCEIndTransicao408NaOrdemDoXSD() {
        final String xml = getGrupoIBSCBS().toString();
        Assertions.assertTrue(xml.contains("<vBC>1000.00</vBC><gRedBC><vRedBCIBS>10.00</vRedBCIBS><vRedBCCBS>20.00</vRedBCCBS></gRedBC><gIBSUF>"), xml);
        Assertions.assertTrue(xml.contains("<gCBS><pCBS>5.5555</pCBS><indTransicao408>1</indTransicao408><vCBS>"), xml);
    }

    @Test
    public void naoDeveGerarCamposOpcionaisNovosDoGrupoIBSCBSQuandoNulos() {
        final NFNotaInfoItemImpostoIBSCBSTIBS grupo = getGrupoIBSCBS();
        grupo.setGRedBC(null);
        grupo.getGCBS().setIndicadorTransicao408(null);
        final String xml = grupo.toString();
        Assertions.assertFalse(xml.contains("gRedBC"), xml);
        Assertions.assertFalse(xml.contains("indTransicao408"), xml);
        Assertions.assertEquals("<GRedBC/>", new NFNotaInfoItemImpostoIBSCBSTIBS.GRedBC().toString());
    }

    @Test
    public void naoDevePermitirValoresInvalidosNosCamposNovosDoGrupoIBSCBS() {
        final NFNotaInfoItemImpostoIBSCBSTIBS.GRedBC redBC = new NFNotaInfoItemImpostoIBSCBSTIBS.GRedBC();
        Assertions.assertThrows(NumberFormatException.class, () -> redBC.setVRedBCIBS(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> redBC.setVRedBCCBS(new BigDecimal("1.001")));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemImpostoIBSCBSTIBS.GCBS().setIndicadorTransicao408("0"));
    }

    @Test
    public void deveGerarCompetenciaApuracaoNoInicioDoGrupoTransferenciaCredito() {
        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBSTransfCred><competApur>2026-12</competApur><vIBS>1.00</vIBS><vCBS>2.00</vCBS></NFNotaInfoItemImpostoIBSCBSTransfCred>", getTransferenciaCredito().toString());
    }

    @Test
    public void deveGerarDataPerdaNoEstornoDeCreditoApenasQuandoInformada() {
        final NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1"));
        estorno.setValorCbsEstornado(new BigDecimal("2"));
        Assertions.assertFalse(estorno.toString().contains("dPerda"));
        estorno.setDataPerda(LocalDate.of(2026, 11, 30));
        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>2.00</vCBSEstCred><dPerda>2026-11-30</dPerda></NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito>", estorno.toString());
    }

    @Test
    public void deveGerarDataPerdaNoGrupoIBSCBSDoItem() {
        final NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1"));
        estorno.setValorCbsEstornado(new BigDecimal("2"));
        estorno.setDataPerda(LocalDate.of(2026, 11, 30));
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGrupoEstornoCredito(estorno);
        Assertions.assertSame(estorno, ibsCbs.getGrupoEstornoCredito());
        Assertions.assertTrue(ibsCbs.toString().contains("<gEstornoCred><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>2.00</vCBSEstCred><dPerda>2026-11-30</dPerda></gEstornoCred>"), ibsCbs.toString());
    }

    @Test
    public void deveManterCompatibilidadeDoEstornoDeCreditoSemDataPerdaNoItem() {
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = getEstornoCredito();
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGrupoEstornoCredito(estorno);
        Assertions.assertEquals("1.00", ibsCbs.getGrupoEstornoCredito().getValorIbsEstornado());
        Assertions.assertEquals("2.00", ibsCbs.getGrupoEstornoCredito().getValorCbsEstornado());
        Assertions.assertTrue(ibsCbs.toString().contains("<gEstornoCred><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>2.00</vCBSEstCred></gEstornoCred>"), ibsCbs.toString());
        ibsCbs.setGrupoEstornoCredito(null);
        Assertions.assertNull(ibsCbs.getGrupoEstornoCredito());
    }

    @Test
    public void deveAceitarApenasOsTextosDeDeclaracaoDePagamentoDoLeiaute() {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credito = new NFNotaInfoItemImpostoIBSCBSGCredPresOper();
        Assertions.assertThrows(IllegalStateException.class, () -> credito.setDeclaracaoPagamentoFornecedor("Declaro que paguei"));
        credito.setDeclaracaoPagamentoFornecedor(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_FORNECEDOR_SEM_ACENTOS);
        credito.setDeclaracaoPagamentoFornecedor(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_FORNECEDOR);
        credito.setDeclaracaoPagamentoFornecedor(null);
    }

    @Test
    public void deveGerarXDecPagDepoisDoCCredPres() {
        final String xml = getCreditoPresumidoOperacao().toString();
        Assertions.assertTrue(xml.contains("<cCredPres>04</cCredPres><xDecPag>Declaro, para fins de apropriacao"), xml);
    }

    @Test
    public void deveManterCompatibilidadeDoSetterDeDFeReferenciadoUnico() {
        final NFNotaInfoItem item = new NFNotaInfoItem();
        Assertions.assertNull(item.getDFeReferenciado());
        final NFNotaInfoDFeReferenciado referenciado = getDFeReferenciado();
        item.setDFeReferenciado(referenciado);
        Assertions.assertSame(referenciado, item.getDFeReferenciado());
        Assertions.assertEquals(Collections.singletonList(referenciado), item.getDFeReferenciados());
        item.setDFeReferenciado(null);
        Assertions.assertNull(item.getDFeReferenciados());
    }

    @Test
    public void naoDevePermitirMaisDe99DFeReferenciados() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItem().setDFeReferenciados(Collections.nCopies(100, getDFeReferenciado())));
    }

    @Test
    public void deveGerarDFeReferenciadosEPagamentoAntecipadoNaOrdemDoXSD() {
        final NFNotaInfoItem item = FabricaDeObjetosFake.getNFNotaInfoItem();
        item.setVItem(new BigDecimal("10"));
        item.setDFeReferenciados(Arrays.asList(getDFeReferenciado(), getDFeReferenciado()));
        item.setPagamentoAntecipado(NFNotaInfoItemPagamentoAntecipadoTest.getPagamentoAntecipado());
        final String referenciado = "<DFeReferenciado><chaveAcesso>" + CHAVE + "</chaveAcesso><nItem>1</nItem><indRefPerda>3</indRefPerda></DFeReferenciado>";
        Assertions.assertTrue(item.toString().endsWith("<vItem>10.00</vItem>" + referenciado + referenciado
                + "<gPagAntecipado><gRefNFe><refNFe>" + CHAVE + "</refNFe></gRefNFe><gRefNFe><refNFe>" + CHAVE + "</refNFe></gRefNFe></gPagAntecipado></NFNotaInfoItem>"), item.toString());
    }

    /**
     * Sem certificado, o unico erro esperado e a ausencia da Signature.
     */
    @Test
    public void deveValidarCamposNovosContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfo info = nota.getInfo();
        info.getEmitente().setInscricaoSuframa("123456789");
        info.getEmitente().setIdentificacaoAdicional(getIdentificacaoAdicional());
        info.getEmitente().setGrupoContranotaProdutorRural(getContranota());
        info.getDestinatario().setCodigoCIBObra("123456789012");
        info.getDestinatario().setIdentificacaoAdicional(getIdentificacaoAdicional());

        final NFNotaInfoItem item = info.getItens().get(0);
        final NFNotaInfoItemProduto produto = item.getProduto();
        produto.setNumeroDPI("202600000000001");
        produto.setIndicadorBemMovelUsado("2");
        produto.setMedicamento(null);
        produto.setIdentificacaoProduto(NFNotaInfoItemProdutoIdentificacaoTest.getIdentificacao());

        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGIBSCBS(getGrupoIBSCBS());
        final NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1"));
        estorno.setValorCbsEstornado(new BigDecimal("2"));
        estorno.setDataPerda(LocalDate.of(2026, 11, 30));
        ibsCbs.setGrupoEstornoCredito(estorno);
        ibsCbs.setGrupoCreditoPresumidoOperacao(getCreditoPresumidoOperacao());
        item.getImposto().setIbsCbs(ibsCbs);

        item.setVItem(new BigDecimal("10"));
        item.setDFeReferenciados(Arrays.asList(getDFeReferenciado(), getDFeReferenciado()));
        item.setPagamentoAntecipado(NFNotaInfoItemPagamentoAntecipadoTest.getPagamentoAntecipado());

        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveValidarTransferenciaDeCreditoComCompetenciaContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGTransfCred(getTransferenciaCredito());
        nota.getInfo().getItens().get(0).getImposto().setIbsCbs(ibsCbs);
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveGerarAjusteCompetenciaAntesDoEstornoDeCredito() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = getIBSCBSComAjusteCompetenciaEEstorno();
        Assertions.assertTrue(ibsCbs.toString().endsWith("<cClassTrib>000001</cClassTrib><gAjusteCompet><competApur>2026-10</competApur><vIBS>1.00</vIBS><vCBS>2.00</vCBS></gAjusteCompet>"
                + "<gEstornoCred><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>2.00</vCBSEstCred></gEstornoCred></NFNotaInfoItemImpostoIBSCBS>"), ibsCbs.toString());
    }

    @Test
    public void deveGerarCreditoPresumidoZFMDepoisDoEstornoDeCredito() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = getIBSCBSComEstornoECreditoPresumidoZFM();
        Assertions.assertTrue(ibsCbs.toString().contains("<gEstornoCred><vIBSEstCred>1.00</vIBSEstCred><vCBSEstCred>2.00</vCBSEstCred></gEstornoCred>"
                + "<gCredPresIBSZFM><competApur>2026-10</competApur><tpCredPresIBSZFM>1</tpCredPresIBSZFM><vCredPresIBSZFM>3.00</vCredPresIBSZFM></gCredPresIBSZFM></NFNotaInfoItemImpostoIBSCBS>"), ibsCbs.toString());
    }

    @Test
    @SuppressWarnings("deprecation")
    public void deveManterCompatibilidadeDoSetterDeCompetenciaDoCreditoPresumidoZFM() {
        final NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM zfm = new NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM();
        zfm.setAnoMesReferenciaApuracao(LocalDate.of(2026, 10, 15));
        Assertions.assertEquals(YearMonth.of(2026, 10), zfm.getCompetenciaApuracao());
        Assertions.assertEquals(LocalDate.of(2026, 10, 1), zfm.getAnoMesReferenciaApuracao());
        zfm.setAnoMesReferenciaApuracao(null);
        Assertions.assertNull(zfm.getCompetenciaApuracao());
        Assertions.assertNull(zfm.getAnoMesReferenciaApuracao());
    }

    @Test
    public void deveValidarAjusteCompetenciaComEstornoDeCreditoContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getItens().get(0).getImposto().setIbsCbs(getIBSCBSComAjusteCompetenciaEEstorno());
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveValidarEstornoDeCreditoComCreditoPresumidoZFMContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getItens().get(0).getImposto().setIbsCbs(getIBSCBSComEstornoECreditoPresumidoZFM());
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    private static NFNotaInfoItemImpostoIBSCBS getIBSCBSComAjusteCompetenciaEEstorno() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        final NFNotaInfoItemImpostoIBSCBS.GrupoAjusteCompetencia ajuste = new NFNotaInfoItemImpostoIBSCBS.GrupoAjusteCompetencia();
        ajuste.setDataCompetenciaApuracao(YearMonth.of(2026, 10));
        ajuste.setValorIBS(new BigDecimal("1"));
        ajuste.setValorCBS(new BigDecimal("2"));
        ibsCbs.setGrupoAjusteCompetencia(ajuste);
        ibsCbs.setGrupoEstornoCredito(getEstornoCredito());
        return ibsCbs;
    }

    private static NFNotaInfoItemImpostoIBSCBS getIBSCBSComEstornoECreditoPresumidoZFM() {
        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGIBSCBS(getGrupoIBSCBS());
        ibsCbs.setGrupoEstornoCredito(getEstornoCredito());
        final NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM zfm = new NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM();
        zfm.setCompetenciaApuracao(YearMonth.of(2026, 10));
        zfm.setTpCredPresIBSZFM("1");
        zfm.setVCredPresIBSZFM(new BigDecimal("3"));
        ibsCbs.setGCredPresIBSZFM(zfm);
        return ibsCbs;
    }

    private static NFNotaInfoIBSCBSGrupoEstornoCredito getEstornoCredito() {
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1"));
        estorno.setValorCbsEstornado(new BigDecimal("2"));
        return estorno;
    }

    @Test
    public void deveValidarPagamentoAntecipadoComChaveDeCNPJAlfanumericoContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoItemPagamentoAntecipado pagamento = new NFNotaInfoItemPagamentoAntecipado();
        pagamento.setReferencias(Collections.singletonList(new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe(NFNotaInfoItemPagamentoAntecipadoTest.CHAVE_CNPJ_ALFANUMERICO)));
        nota.getInfo().getItens().get(0).setPagamentoAntecipado(pagamento);
        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<gPagAntecipado><gRefNFe><refNFe>" + NFNotaInfoItemPagamentoAntecipadoTest.CHAVE_CNPJ_ALFANUMERICO + "</refNFe></gRefNFe></gPagAntecipado>"), xml);
        validaApenasAusenciaDeAssinatura(xml);
    }

    @Test
    public void deveValidarVariosCodigosDeIdentificacaoDoProdutoContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoItemProdutoIdentificacao identificacao = NFNotaInfoItemProdutoIdentificacaoTest.getIdentificacao();
        identificacao.setCodigos(Collections.nCopies(500, "ABC1234567"));
        final NFNotaInfoItemProduto produto = nota.getInfo().getItens().get(0).getProduto();
        produto.setMedicamento(null);
        produto.setIdentificacaoProduto(identificacao);
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveValidarTotalIBSCBSSemBaseDeCalculoContraXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoIBSCBSTot total = new NFNotaInfoIBSCBSTot();
        total.setGrupoTributacaoSimplesNacional(FabricaDeObjetosFake.getNFNotaInfoIBSCBSTotTribSN());
        nota.getInfo().getTotal().setIbscbsTot(total);
        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<IBSCBSTot><gTribSN>"), xml);
        validaApenasAusenciaDeAssinatura(xml);
    }

    private static void validaApenasAusenciaDeAssinatura(final String xml) throws Exception {
        try {
            DFXMLValidador.validaNota400(xml);
            Assertions.fail("Esperava falha de validacao apenas pela ausencia da assinatura (Signature)");
        } catch (final SAXParseException e) {
            Assertions.assertTrue(e.getMessage().contains("Signature"), e.getMessage() + "\n" + xml);
        }
    }

    private static NFNotaInfoIdentificacaoAdicional getIdentificacaoAdicional() {
        final NFNotaInfoIdentificacaoAdicional identificacao = new NFNotaInfoIdentificacaoAdicional();
        identificacao.setCnpj("12345678901234");
        return identificacao;
    }

    private static NFNotaInfoEmitente.GrupoContranotaProdutorRural getContranota() {
        final NFNotaInfoEmitente.GrupoContranotaProdutorRural contranota = new NFNotaInfoEmitente.GrupoContranotaProdutorRural();
        contranota.setCodigoOperacao(NFCodigoOperacaoContranota.CONTRANOTA_FIXACAO);
        return contranota;
    }

    private static NFNotaInfoDFeReferenciado getDFeReferenciado() {
        final NFNotaInfoDFeReferenciado referenciado = new NFNotaInfoDFeReferenciado();
        referenciado.setChaveAcesso(CHAVE);
        referenciado.setNItem(1);
        referenciado.setIndicadorTributoEstornoPerda(NFIndicadorTributoEstornoPerda.IBS_CBS_ICMS);
        return referenciado;
    }

    private static NFNotaInfoItemImpostoIBSCBSTransfCred getTransferenciaCredito() {
        final NFNotaInfoItemImpostoIBSCBSTransfCred transferencia = new NFNotaInfoItemImpostoIBSCBSTransfCred();
        transferencia.setCompetenciaApuracao(YearMonth.of(2026, 12));
        transferencia.setVIBS(new BigDecimal("1"));
        transferencia.setVCBS(new BigDecimal("2"));
        return transferencia;
    }

    private static NFNotaInfoItemImpostoIBSCBSGCredPresOper getCreditoPresumidoOperacao() {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credito = new NFNotaInfoItemImpostoIBSCBSGCredPresOper();
        credito.setValorBaseCalculoCreditoPresumido(new BigDecimal("100"));
        credito.setClassificacaoCreditoPresumido("04");
        credito.setDeclaracaoPagamentoFornecedor(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_FORNECEDOR_SEM_ACENTOS);
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres ibs = new NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres();
        ibs.setPCredPres(new BigDecimal("1"));
        ibs.setVCredPres(new BigDecimal("1"));
        credito.setGrupoIBSCreditoPresumido(ibs);
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres cbs = new NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres();
        cbs.setPCredPres(new BigDecimal("1"));
        cbs.setVCredPres(new BigDecimal("1"));
        credito.setGrupoCBSCreditoPresumido(cbs);
        return credito;
    }

    private static NFNotaInfoItemImpostoIBSCBSTIBS getGrupoIBSCBS() {
        final NFNotaInfoItemImpostoIBSCBSTIBS grupo = new NFNotaInfoItemImpostoIBSCBSTIBS();
        grupo.setVBC(new BigDecimal("1000.00"));
        final NFNotaInfoItemImpostoIBSCBSTIBS.GRedBC redBC = new NFNotaInfoItemImpostoIBSCBSTIBS.GRedBC();
        redBC.setVRedBCIBS(new BigDecimal("10"));
        redBC.setVRedBCCBS(new BigDecimal("20"));
        grupo.setGRedBC(redBC);
        final NFNotaInfoItemImpostoIBSCBSTIBS.GIBSUF uf = new NFNotaInfoItemImpostoIBSCBSTIBS.GIBSUF();
        uf.setPIBSUF(new BigDecimal("7.7777"));
        uf.setVIBSUF(new BigDecimal("77.77"));
        final NFNotaInfoItemImpostoIBSCBSTIBS.GIBSMun mun = new NFNotaInfoItemImpostoIBSCBSTIBS.GIBSMun();
        mun.setPIBSMun(new BigDecimal("6.6666"));
        mun.setVIBSMun(new BigDecimal("66.66"));
        final NFNotaInfoItemImpostoIBSCBSTIBS.GCBS cbs = new NFNotaInfoItemImpostoIBSCBSTIBS.GCBS();
        cbs.setPCBS(new BigDecimal("5.5555"));
        cbs.setIndicadorTransicao408("1");
        cbs.setVCBS(new BigDecimal("55.55"));
        grupo.setGIBSUF(uf);
        grupo.setGIBSMun(mun);
        grupo.setGCBS(cbs);
        grupo.setVIBS(new BigDecimal("144.43"));
        return grupo;
    }
}
