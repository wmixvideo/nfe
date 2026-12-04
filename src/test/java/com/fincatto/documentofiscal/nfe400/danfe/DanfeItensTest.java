package com.fincatto.documentofiscal.nfe400.danfe;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItem;

/**
 * Testes da tabela de itens do DANFE.
 *
 * @author Marcos Lombardi de Andrade
 */
class DanfeItensTest {

    private static final class Resultado {
        private String texto;
        private int paginas;
    }

    private static Resultado desenhar(final List<NFNotaInfoItem> itens) throws Exception {
        try (final PDDocument documento = new PDDocument(); final ByteArrayOutputStream saida = new ByteArrayOutputStream()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            DanfeItens.desenhar(canvas, itens);
            final Resultado resultado = new Resultado();
            resultado.paginas = canvas.paginas();
            canvas.fechar();
            documento.save(saida);
            try (final PDDocument lido = Loader.loadPDF(saida.toByteArray())) {
                resultado.texto = new PDFTextStripper().getText(lido).replaceAll("\\s+", " ");
            }
            return resultado;
        }
    }

    private static String valor(final String xml) {
        return DanfeFormatador.valor(xml);
    }

    @Test
    void deveDesenharDescricaoClassificacaoEValoresDeIbsCbsIs() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(false);
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.contains("DADOS DOS PRODUTOS / SERVI\u00c7OS"));
        for (final String coluna : new String[]{"DESCRI\u00c7\u00c3O DO PRODUTO / SERVI\u00c7O", "BASES DE C\u00c1LCULO", "AL\u00cdQUOTAS", "VALOR DOS TRIBUTOS"}) {
            Assertions.assertTrue(texto.contains(coluna), coluna);
        }
        Assertions.assertTrue(texto.contains(item.getProduto().getDescricao().substring(0, 15)));
        Assertions.assertTrue(texto.contains("[NCM " + item.getProduto().getNcm() + "]"));
        Assertions.assertTrue(texto.contains("[cClassTrib 123456]"));
        Assertions.assertTrue(texto.contains(valor("77.77")), "vIBSUF");
        Assertions.assertTrue(texto.contains(valor("66.66")), "vIBSMun");
        Assertions.assertTrue(texto.contains(valor("55.55")), "vCBS");
        Assertions.assertTrue(texto.contains(valor("88.88")), "vIS");
        Assertions.assertTrue(texto.contains(valor("1000.00")), "vBC IBS/CBS");
        Assertions.assertTrue(texto.contains(valor("900.00")), "vBCIS");
        Assertions.assertTrue(texto.contains(valor("9.9999") + "%"), "pIS");
    }

    @Test
    void deveImprimirAliquotaNominalQuandoNaoHaGRed() throws Exception {
        final String texto = desenhar(Collections.singletonList(DanfeFixtures.itemComIbsCbs(false))).texto;
        for (final String nominal : new String[]{"7.7777", "6.6666", "5.5555"}) {
            Assertions.assertTrue(texto.contains(valor(nominal) + "%"), nominal);
        }
        for (final String efetiva : new String[]{"3.3333", "2.2222", "4.4444"}) {
            Assertions.assertFalse(texto.contains(valor(efetiva) + "%"), efetiva);
        }
    }

    @Test
    void deveImprimirAliquotaEfetivaQuandoHaGRed() throws Exception {
        final String texto = desenhar(Collections.singletonList(DanfeFixtures.itemComIbsCbs(true))).texto;
        for (final String efetiva : new String[]{"3.3333", "2.2222", "4.4444"}) {
            Assertions.assertTrue(texto.contains(valor(efetiva) + "%"), efetiva);
        }
        for (final String nominal : new String[]{"7.7777", "6.6666", "5.5555"}) {
            Assertions.assertFalse(texto.contains(valor(nominal) + "%"), nominal);
        }
    }

    @Test
    void naoDeveFalharParaItemSemGruposIbsCbsEIs() throws Exception {
        final NFNotaInfoItem item = FabricaDeObjetosFake.getNFNotaInfoItem();
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.contains(item.getProduto().getDescricao().substring(0, 15)));
        Assertions.assertFalse(texto.contains("cClassTrib"));
    }

    @Test
    void naoDeveEstourarComDescricaoEInformacoesAdicionaisNoTamanhoMaximo() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(true);
        item.getProduto().setDescricao(String.join("", Collections.nCopies(120, "W")));
        item.setInformacoesAdicionais(String.join("", Collections.nCopies(500, "Z")));
        final Resultado resultado = desenhar(Collections.singletonList(item));
        Assertions.assertTrue(resultado.texto.contains("WWWWWWWWWW"));
        Assertions.assertTrue(resultado.texto.contains("ZZZZZZZZZZ"));
    }

    @Test
    void deveRepetirOCabecalhoEPaginarSemPerderItens() throws Exception {
        final List<NFNotaInfoItem> itens = new ArrayList<>();
        for (int i = 1; i <= 300; i++) {
            final NFNotaInfoItem item = FabricaDeObjetosFake.getNFNotaInfoItem();
            item.getProduto().setDescricao(String.format("PRODUTO%05d", i));
            itens.add(item);
        }
        final Resultado resultado = desenhar(itens);
        Assertions.assertTrue(resultado.paginas > 1);
        for (final int numero : new int[]{1, 150, 300}) {
            final String marca = String.format("PRODUTO%05d", numero);
            Assertions.assertEquals(1, ocorrencias(resultado.texto, marca), marca);
        }
        Assertions.assertEquals(resultado.paginas, ocorrencias(resultado.texto, "DESCRI\u00c7\u00c3O DO PRODUTO / SERVI\u00c7O"));
    }

    private static int ocorrencias(final String texto, final String trecho) {
        int total = 0;
        for (int i = texto.indexOf(trecho); i >= 0; i = texto.indexOf(trecho, i + trecho.length())) {
            total++;
        }
        return total;
    }

    @Test
    void naoDeveFalharComListaDeItensNulaOuVazia() throws Exception {
        Assertions.assertTrue(desenhar(Collections.emptyList()).texto.contains("DADOS DOS PRODUTOS / SERVI\u00c7OS"));
        Assertions.assertTrue(desenhar(null).texto.contains("DADOS DOS PRODUTOS / SERVI\u00c7OS"));
    }

    private static NFNotaInfoItem itemSimples() {
        final NFNotaInfoItem item = FabricaDeObjetosFake.getNFNotaInfoItem();
        item.setInformacoesAdicionais(null);
        item.getProduto().setDescricao("Produto simples");
        item.getProduto().setNcm("04061010");
        item.getProduto().setCfop("5102");
        item.getProduto().setQuantidadeComercial(new java.math.BigDecimal("2"));
        item.getProduto().setValorUnitario(new java.math.BigDecimal("50"));
        return item;
    }

    @Test
    void deveCompletarDuasCasasNaQuantidadeENoValorUnitario() throws Exception {
        final String texto = desenhar(Collections.singletonList(itemSimples())).texto;
        Assertions.assertTrue(texto.contains("2,00 [") , "quantidade");
        Assertions.assertTrue(texto.contains("50,00"), "valor unit\u00e1rio");
    }

    @Test
    void naoDeveQuebrarCstECfopNaColunaEstreita() throws Exception {
        try (final PDDocument documento = new PDDocument()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            final NFNotaInfoItem item = itemSimples();
            item.getProduto().setCodigo("1");
            item.getProduto().setCodigoDeBarrasGtin("SEM GTIN");
            DanfeItens.desenhar(canvas, Collections.singletonList(item));
            final float antes = canvas.y();
            DanfeItens.desenhar(canvas, Collections.singletonList(item));
            final float alturaDaLinha = antes - canvas.y() - DanfeLeiaute.RETRATO.espacoEntreBlocos - DanfeCanvas.ALTURA_TITULO - 14f;
            // descricao, NCM e as 2 linhas de CST/CFOP cabem nas 4 linhas das bases de calculo, como no modelo da NT 2026.010
            Assertions.assertEquals(4 * canvas.alturaLinha(5f) + 3f, alturaDaLinha, 0.01f);
        }
    }

    @Test
    void deveMapearValoresDoIcms02NaTabelaDeItens() throws Exception {
        final NFNotaInfoItem item = itemSimples();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS02 icms02 = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS02();
        icms02.setOrigem(com.fincatto.documentofiscal.nfe400.classes.NFOrigem.NACIONAL);
        icms02.setSituacaoTributaria(com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS.CST_02);
        icms02.setQuantidadeBaseCalculo(new java.math.BigDecimal("1234.56"));
        icms02.setPercentualAliquota(new java.math.BigDecimal("1.2345"));
        icms02.setValorTributo(new java.math.BigDecimal("77.66"));
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS icms = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS();
        icms.setIcms02(icms02);
        item.getImposto().setIcms(icms);
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.matches("(?s).*ICMS\\.+\\s*R\\$ 1,2345.*"), "al\u00edquota ad rem em reais");
        Assertions.assertFalse(texto.contains("1,2345%"), "ad rem n\u00e3o \u00e9 percentual");
        Assertions.assertTrue(texto.contains("77,66"), "valor do ICMS monof\u00e1sico");
    }

    @Test
    void deveMapearValoresDoIcms15NaTabelaDeItens() throws Exception {
        final NFNotaInfoItem item = itemSimples();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS15 icms15 = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS15();
        icms15.setOrigem(com.fincatto.documentofiscal.nfe400.classes.NFOrigem.NACIONAL);
        icms15.setSituacaoTributaria(com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS.CST_15);
        icms15.setQuantidadeBaseCalculo(new java.math.BigDecimal("1234.56"));
        icms15.setPercentualAliquota(new java.math.BigDecimal("1.2345"));
        icms15.setValorTributo(new java.math.BigDecimal("88.77"));
        icms15.setQuantidadeBaseCalculoTributadaSujeitaRetencao(new java.math.BigDecimal("10.00"));
        icms15.setPercentualAliquotaRetencao(new java.math.BigDecimal("2.0000"));
        icms15.setValorTributoRetencao(new java.math.BigDecimal("5.55"));
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS icms = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS();
        icms.setIcms15(icms15);
        item.getImposto().setIcms(icms);
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.matches("(?s).*ICMS\\.+\\s*R\\$ 1,2345.*"), "al\u00edquota ad rem em reais");
        Assertions.assertFalse(texto.contains("1,2345%"), "ad rem n\u00e3o \u00e9 percentual");
        Assertions.assertTrue(texto.contains("88,77"), "valor do ICMS monof\u00e1sico pr\u00f3prio");
    }

    @Test
    void deveMapearValoresDoIcms53NaTabelaDeItens() throws Exception {
        final NFNotaInfoItem item = itemSimples();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS53 icms53 = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS53();
        icms53.setOrigem(com.fincatto.documentofiscal.nfe400.classes.NFOrigem.NACIONAL);
        icms53.setSituacaoTributaria(com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS.CST_53);
        icms53.setQuantidadeBaseCalculo(new java.math.BigDecimal("4321.09"));
        icms53.setPercentualAliquota(new java.math.BigDecimal("1.2345"));
        icms53.setValorTributo(new java.math.BigDecimal("55.33"));
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS icms = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS();
        icms.setIcms53(icms53);
        item.getImposto().setIcms(icms);
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.contains("4.321,09"), "quantidade tributada (base)");
        Assertions.assertTrue(texto.matches("(?s).*ICMS\\.+\\s*R\\$ 1,2345.*"), "al\u00edquota ad rem em reais");
        Assertions.assertTrue(texto.contains("55,33"), "valor do ICMS monof\u00e1sico");
    }

    @Test
    void deveMapearValoresDoIcms61NaTabelaDeItens() throws Exception {
        final NFNotaInfoItem item = itemSimples();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS61 icms61 = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS61();
        icms61.setOrigem(com.fincatto.documentofiscal.nfe400.classes.NFOrigem.NACIONAL);
        icms61.setSituacaoTributaria(com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS.CST_61);
        icms61.setQuantidadeBaseCalculo(new java.math.BigDecimal("1234.56"));
        icms61.setPercentualAliquota(new java.math.BigDecimal("1.2345"));
        icms61.setValorTributo(new java.math.BigDecimal("66.44"));
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS icms = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItemImpostoICMS();
        icms.setIcms61(icms61);
        item.getImposto().setIcms(icms);
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.matches("(?s).*ICMS\\.+\\s*R\\$ 1,2345.*"), "al\u00edquota ad rem em reais");
        Assertions.assertFalse(texto.contains("1,2345%"), "ad rem n\u00e3o \u00e9 percentual");
        Assertions.assertTrue(texto.contains("66,44"), "valor do ICMS monof\u00e1sico cobrado anteriormente");
    }

    @Test
    void deveExibirCodigoNaDescricaoEEanEntreColchetesAntesDoNcm() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(false);
        item.getProduto().setCodigo("ABC-123");
        item.getProduto().setDescricao("Parafuso");
        item.getProduto().setCodigoDeBarrasGtin("7891234567895");
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.contains("ABC-123 - Parafuso"), texto);
        Assertions.assertTrue(texto.contains("[EAN 7891234567895] [NCM " + item.getProduto().getNcm() + "]"), texto);
        Assertions.assertFalse(texto.contains("[C\u00f3d"), texto);
    }

    @Test
    void naoDeveExibirEanSemGtin() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(false);
        item.getProduto().setCodigo("ABC-123");
        item.getProduto().setDescricao("Parafuso");
        item.getProduto().setCodigoDeBarrasGtin("SEM GTIN");
        final String texto = desenhar(Collections.singletonList(item)).texto;
        Assertions.assertTrue(texto.contains("ABC-123 - Parafuso"), texto);
        Assertions.assertTrue(texto.contains("[NCM "), texto);
        Assertions.assertFalse(texto.contains("[EAN"), texto);
    }

    @Test
    void deveQuebrarCodigoEEanLongosSemPerderTexto() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(false);
        item.getProduto().setCodigo("CODIGO-MUITO-LONGO-DO-PRODUTO-0123456789-0123456789");
        item.getProduto().setDescricao("Parafuso");
        item.getProduto().setCodigoDeBarrasGtin("78912345678950");
        final String texto = desenhar(Collections.singletonList(item)).texto.replace(" ", "");
        Assertions.assertTrue(texto.contains("CODIGO-MUITO-LONGO-DO-PRODUTO-0123456789-0123456789-Parafuso"), texto);
        Assertions.assertTrue(texto.contains("[EAN78912345678950]"), texto);
        Assertions.assertTrue(texto.contains("[cClassTrib123456]"), texto);
    }

    @Test
    void naoDeveDeixarOCabecalhoSozinhoNoFimDaPagina() throws Exception {
        final NFNotaInfoItem item = DanfeFixtures.itemComIbsCbs(false);
        item.setInformacoesAdicionais(String.join(" ", Collections.nCopies(80, "texto")));
        try (final PDDocument documento = new PDDocument()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            // cabem o titulo, as colunas e um item comum, mas nao este
            canvas.avancar(canvas.restante() - 65);
            DanfeItens.desenhar(canvas, Collections.singletonList(item));
            canvas.fechar();
            Assertions.assertEquals(2, documento.getNumberOfPages());
            final PDFTextStripper leitor = new PDFTextStripper();
            leitor.setEndPage(1);
            Assertions.assertFalse(leitor.getText(documento).contains("DADOS DOS PRODUTOS"));
        }
    }
}
