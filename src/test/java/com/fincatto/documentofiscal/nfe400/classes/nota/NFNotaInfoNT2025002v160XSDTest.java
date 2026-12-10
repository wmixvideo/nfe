package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorReferenciaPerda;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.nfe400.classes.lote.envio.NFLoteEnvio;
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
 * NT 2025.002 v1.60 - validação no XSD do pacote PL_010i_v1.02 das tags novas
 * (competApur, dPerda, xDecPag, indRefPerda, DFeReferenciado múltiplo e gPagAntecipado no item).
 */
public class NFNotaInfoNT2025002v160XSDTest {

    private static void validaFaltandoApenasAssinatura(final String xml) throws Exception {
        try {
            DFXMLValidador.validaNota400(xml);
            Assertions.fail("Esperava falha de validacao apenas pela ausencia da assinatura (Signature)");
        } catch (final SAXParseException e) {
            Assertions.assertTrue(e.getMessage().contains("Signature"), e.getMessage());
        }
    }

    private static NFNotaInfoIBSCBSGrupoEstornoCredito estorno(final LocalDate dataPerda) {
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1.50"));
        estorno.setValorCbsEstornado(new BigDecimal("2.50"));
        estorno.setDataPerda(dataPerda);
        return estorno;
    }

    private static NFNotaInfoItemImpostoIBSCBS ibsCbsComTagsDaV160() {
        final NFNotaInfoItemImpostoIBSCBSTransfCred transfCred = new NFNotaInfoItemImpostoIBSCBSTransfCred();
        transfCred.setCompetenciaApuracao(YearMonth.of(2026, 12));
        transfCred.setVIBS(new BigDecimal("10.00"));
        transfCred.setVCBS(new BigDecimal("5.00"));

        final NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres gIBS = new NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres();
        gIBS.setPCredPres(new BigDecimal("1.00"));
        gIBS.setVCredPres(new BigDecimal("10.00"));
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres gCBS = new NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres();
        gCBS.setPCredPres(new BigDecimal("2.00"));
        gCBS.setVCredPres(new BigDecimal("20.00"));
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credPresOper = new NFNotaInfoItemImpostoIBSCBSGCredPresOper();
        credPresOper.setValorBaseCalculoCreditoPresumido(new BigDecimal("1000.00"));
        credPresOper.setClassificacaoCreditoPresumido("01");
        credPresOper.setDeclaracaoPagamento(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO);
        credPresOper.setGrupoIBSCreditoPresumido(gIBS);
        credPresOper.setGrupoCBSCreditoPresumido(gCBS);

        final NFNotaInfoItemImpostoIBSCBS ibsCbs = new NFNotaInfoItemImpostoIBSCBS();
        ibsCbs.setCst(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        ibsCbs.setcClassTrib("000001");
        ibsCbs.setGTransfCred(transfCred);
        ibsCbs.setGrupoEstornoCredito(estorno(LocalDate.of(2026, 11, 30)));
        ibsCbs.setGrupoCreditoPresumidoOperacao(credPresOper);
        return ibsCbs;
    }

    @Test
    public void deveValidarNotaComTodasAsTagsDaV160() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        for (final NFNotaInfoItem item : nota.getInfo().getItens()) {
            item.getImposto().setIbsCbs(ibsCbsComTagsDaV160());
            final NFNotaInfoDFeReferenciado comPerda = NFNotaInfoDFeReferenciadoTest.dfeReferenciado();
            comPerda.setIndicadorReferenciaPerda(NFIndicadorReferenciaPerda.IBS_CBS_E_ICMS);
            item.setDFeReferenciados(Arrays.asList(NFNotaInfoDFeReferenciadoTest.dfeReferenciado(), comPerda));
            item.setPagamentoAntecipado(NFNotaInfoItemPagamentoAntecipadoTest.pagamentoAntecipado());
        }

        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<competApur>2026-12</competApur>"), xml);
        Assertions.assertTrue(xml.contains("<dPerda>2026-11-30</dPerda>"), xml);
        Assertions.assertTrue(xml.contains("<xDecPag>"), xml);
        Assertions.assertTrue(xml.contains("<indRefPerda>3</indRefPerda>"), xml);
        Assertions.assertTrue(xml.contains("<gPagAntecipado><gRefNFe>"), xml);
        validaFaltandoApenasAssinatura(xml);
    }

    @Test
    @SuppressWarnings("deprecation")
    public void deveValidarNotaComGPagAntecipadoDepreciadoNoCabecalho() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoIdentificacaoPagAntecipado pagAntecipado = new NFNotaInfoIdentificacaoPagAntecipado();
        pagAntecipado.setRefNFe(Collections.singletonList(NFNotaInfoItemPagamentoAntecipadoTest.CHAVE_1));
        nota.getInfo().getIdentificacao().setGPagAntecipado(pagAntecipado);

        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<gPagAntecipado><refNFe>" + NFNotaInfoItemPagamentoAntecipadoTest.CHAVE_1 + "</refNFe></gPagAntecipado>"), xml);
        validaFaltandoApenasAssinatura(xml);
    }

    @Test
    public void deveRejeitarDPerdaNoTotal() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoIBSCBSTot ibsCbsTot = new NFNotaInfoIBSCBSTot();
        ibsCbsTot.setVBCIBSCBS(new BigDecimal("1000.00"));
        ibsCbsTot.setGrupoEstornoCredito(estorno(null));
        nota.getInfo().getTotal().setIbscbsTot(ibsCbsTot);
        validaFaltandoApenasAssinatura(nota.toString());

        ibsCbsTot.setGrupoEstornoCredito(estorno(LocalDate.of(2026, 11, 30)));
        final SAXParseException erro = Assertions.assertThrows(SAXParseException.class, () -> DFXMLValidador.validaNota400(nota.toString()));
        Assertions.assertTrue(erro.getMessage().contains("dPerda"), erro.getMessage());
    }

    @Test
    public void deveValidarLoteNoPacoteNovo() throws Exception {
        try {
            final NFLoteEnvio lote = FabricaDeObjetosFake.getNFLoteEnvio();
            lote.setNotas(Collections.singletonList(FabricaDeObjetosFake.getNFNota()));
            DFXMLValidador.validaLote400(lote.toString());
            Assertions.fail("Esperava falha de validacao apenas pela ausencia da assinatura (Signature)");
        } catch (final SAXParseException e) {
            Assertions.assertTrue(e.getMessage().contains("Signature"), e.getMessage());
        }
    }
}
