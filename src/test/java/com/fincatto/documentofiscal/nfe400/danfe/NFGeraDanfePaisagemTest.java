package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.nfe400.classes.NFTipoImpressao;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfo;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItem;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaProcessada;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Testes do DANFE da NF-e em paisagem: escolha da orientacao, blocos e canhoto lateral.
 *
 * @author Marcos Lombardi de Andrade
 */
class NFGeraDanfePaisagemTest {

    private final NFGeraDanfe paisagem = new NFGeraDanfe(DanfeOrientacao.PAISAGEM);

    private static NFNotaProcessada nota(final NFTipoImpressao tipo) {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getNota().getInfo().getIdentificacao().setTipoImpressao(tipo);
        return nota;
    }

    private static NFNotaProcessada notaCompleta() {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        final NFNotaInfo info = DanfeFixtures.infoComIbsCbs(true);
        final List<NFNotaInfoItem> itens = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            itens.add(DanfeFixtures.itemComIbsCbs(i % 2 == 0));
        }
        info.setItens(itens);
        nota.getNota().setInfo(info);
        return nota;
    }

    private static float larguraDaPagina(final byte[] pdf) throws Exception {
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            return documento.getPage(0).getMediaBox().getWidth();
        }
    }

    @Test
    void deveSeguirOTpImpDoXml() throws Exception {
        final NFGeraDanfe gerador = new NFGeraDanfe();
        Assertions.assertEquals(PDRectangle.A4.getHeight(), larguraDaPagina(gerador.gerar(nota(NFTipoImpressao.DANFE_NORMAL_PAISAGEM), null)), 0.01f);
        // a mesma instancia nao guarda a orientacao da nota anterior
        Assertions.assertEquals(PDRectangle.A4.getWidth(), larguraDaPagina(gerador.gerar(nota(NFTipoImpressao.DANFE_NORMAL_RETRATO), null)), 0.01f);
        Assertions.assertEquals(PDRectangle.A4.getWidth(), larguraDaPagina(gerador.gerar(nota(NFTipoImpressao.SEM_GERACAO_DANFE), null)), 0.01f);
        Assertions.assertEquals(PDRectangle.A4.getWidth(), larguraDaPagina(gerador.gerar(nota(null), null)), 0.01f);
    }

    @Test
    void oParametroDeveVencerOXml() throws Exception {
        Assertions.assertEquals(PDRectangle.A4.getHeight(), larguraDaPagina(
                paisagem.gerar(nota(NFTipoImpressao.DANFE_NORMAL_RETRATO), null)), 0.01f);
        Assertions.assertEquals(PDRectangle.A4.getWidth(), larguraDaPagina(
                new NFGeraDanfe(DanfeOrientacao.RETRATO).gerar(nota(NFTipoImpressao.DANFE_NORMAL_PAISAGEM), null)), 0.01f);
        Assertions.assertEquals(PDRectangle.A4.getWidth(), larguraDaPagina(
                new NFGeraDanfe(null).gerar(nota(NFTipoImpressao.DANFE_NORMAL_RETRATO), null)), 0.01f);
    }

    @Test
    void deveImprimirTodosOsBlocosEmPaisagem() throws Exception {
        final NFNotaProcessada nota = notaCompleta();
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(nota, null))) {
            final String texto = new PDFTextStripper().getText(documento);
            for (final String esperado : new String[]{"DESTINATÁRIO / REMETENTE", "TOTAL DO IBS / CBS / IS",
                    "TRANSPORTADOR / VOLUMES TRANSPORTADOS", "DADOS DOS PRODUTOS / SERVIÇOS", "DADOS ADICIONAIS", "111,11", "999,99",
                    DanfeFormatador.chaveAcesso(nota.getNota().getInfo().getChaveAcesso()), "FOLHA 1/" + documento.getNumberOfPages()}) {
                Assertions.assertTrue(texto.replaceAll("\\s+", " ").contains(esperado), esperado);
            }
            documento.getPages().forEach(pagina -> Assertions.assertEquals(PDRectangle.A4.getHeight(), pagina.getMediaBox().getWidth(), 0.01f));
        }
    }

    @Test
    void deveImprimirInformacoesComplementaresLongasEmPaisagemSemPerderTexto() throws Exception {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoInformacoesAdicionais adicionais =
                new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoInformacoesAdicionais();
        adicionais.setInformacoesComplementaresInteresseContribuinte(
                "INICIODOTEXTO " + String.join(" ", Collections.nCopies(800, "zzz")) + " FIMDOTEXTO");
        nota.getNota().getInfo().setInformacoesAdicionais(adicionais);
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(nota, null))) {
            final String texto = new PDFTextStripper().getText(documento);
            Assertions.assertTrue(texto.contains("INICIODOTEXTO"));
            Assertions.assertTrue(texto.contains("FIMDOTEXTO"));
            Assertions.assertEquals(800, org.apache.commons.lang3.StringUtils.countMatches(texto, "zzz"));
        }
    }

    @Test
    void deveGerarCanceladaEmPaisagem() throws Exception {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        final String evento = NFGeraDanfeTest.xmlEvento(nota.getNota().getInfo().getChaveAcesso(), "110111", "135");
        final byte[] pdf = paisagem.gerarCancelada(nota.toString(), evento, null, null);
        Assertions.assertEquals(PDRectangle.A4.getHeight(), larguraDaPagina(pdf), 0.01f);
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            // o texto girado traz tambem o do canhoto, alem da marca d'agua
            Assertions.assertTrue(NFGeraDanfeTest.textoGirado(documento, 1).contains("CANCELADA"));
        }
    }

    /** Texto girado em 90 graus da pagina, sem espacos; xs recebe a posicao horizontal de cada letra. */
    private static String textoVertical(final PDDocument documento, final int pagina, final List<Float> xs) throws Exception {
        final StringBuilder texto = new StringBuilder();
        final PDFTextStripper leitor = new PDFTextStripper() {
            @Override
            protected void processTextPosition(final TextPosition letra) {
                // os espacos ficam de fora, para o indice de cada letra no texto ser o mesmo em xs
                if (letra.getDir() == 90 && !letra.getUnicode().trim().isEmpty()) {
                    texto.append(letra.getUnicode());
                    xs.add(letra.getTextMatrix().getTranslateX());
                }
            }
        };
        leitor.setStartPage(pagina);
        leitor.setEndPage(pagina);
        leitor.getText(documento);
        return texto.toString();
    }

    @Test
    void deveDesenharOCanhotoNaLateralDireita() throws Exception {
        final String razaoSocial = "EMPRESA DE NOME MUITO COMPRIDO COMERCIO E INDUSTRIA LTDA MEX";
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getNota().getInfo().getEmitente().setRazaoSocial(razaoSocial.substring(0, 60));
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(nota, null))) {
            final List<Float> xs = new ArrayList<>();
            final String vertical = textoVertical(documento, 1, xs);
            final String numero = DanfeFormatador.numeroNota(nota.getNota().getInfo().getIdentificacao().getNumeroNota());
            for (final String esperado : new String[]{"RECEBEMOSDE" + razaoSocial.substring(0, 60).replace(" ", ""), "INDICADAAOLADO",
                    "IDENTIFICAÇÃOEASSINATURADORECEBEDOR", "DATADERECEBIMENTO", "NF-e", numero.replaceAll("\\s", "")}) {
                Assertions.assertTrue(vertical.contains(esperado), esperado + " em " + vertical);
            }
            final float fim = PDRectangle.A4.getHeight() - DanfeCanvas.MARGEM;
            for (final float x : xs) {
                Assertions.assertTrue(x >= fim - DanfeLeiaute.LARGURA_CANHOTO && x <= fim, "x " + x);
            }
            final String horizontal = new PDFTextStripper().getText(documento).replaceAll("\\s", "");
            Assertions.assertTrue(horizontal.contains(razaoSocial.substring(0, 60).replace(" ", "")));
        }
    }

    @Test
    void deveDesenharOCanhotoSoNaPrimeiraFolha() throws Exception {
        final NFNotaProcessada nota = notaCompleta();
        nota.getNota().getInfo().setRetirada(com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake.getNFNotaInfoLocal());
        nota.getNota().getInfo().setEntrega(com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake.getNFNotaInfoLocal());
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(nota, null))) {
            Assertions.assertTrue(documento.getNumberOfPages() > 1);
            Assertions.assertTrue(textoVertical(documento, 1, new ArrayList<>()).contains("DATADERECEBIMENTO"));
            Assertions.assertEquals("", textoVertical(documento, 2, new ArrayList<>()));
        }
    }

    @Test
    void osCreditosNaoDevemInvadirOCanhoto() throws Exception {
        final byte[] pdf = paisagem.gerar(DanfeFixtures.notaProcessada(), null, new DanfeCreditos(null, "www.exemplo.com.br"));
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            final List<Float> fins = new ArrayList<>();
            final PDFTextStripper leitor = new PDFTextStripper() {
                @Override
                protected void writeString(final String texto, final List<TextPosition> letras) {
                    if (texto.contains("www.exemplo.com.br")) {
                        final TextPosition ultima = letras.get(letras.size() - 1);
                        fins.add(ultima.getXDirAdj() + ultima.getWidthDirAdj());
                    }
                }
            };
            leitor.getText(documento);
            Assertions.assertFalse(fins.isEmpty());
            final float limite = PDRectangle.A4.getHeight() - DanfeCanvas.MARGEM - DanfeLeiaute.LARGURA_CANHOTO - DanfeLeiaute.ESPACO_CANHOTO;
            fins.forEach(fim -> Assertions.assertTrue(fim <= limite, "fim " + fim));
        }
    }

    @Test
    void deveCaberEmUmaPaginaAPaisagemSimples() throws Exception {
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(NFGeraDanfeCompletoTest.xmlBasico(), null))) {
            Assertions.assertEquals(1, documento.getNumberOfPages());
        }
    }

    @Test
    void deveManterADeclaracaoDeRecebimentoEmUmaLinhaQuandoARazaoSocialECurta() throws Exception {
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(NFGeraDanfeCompletoTest.xmlBasico(), null))) {
            final List<Float> xs = new ArrayList<>();
            final String vertical = textoVertical(documento, 1, xs);
            final int inicio = vertical.indexOf("RECEBEMOS");
            final int fim = vertical.indexOf("AOLADO") + "AOLADO".length() - 1;
            Assertions.assertEquals(xs.get(inicio), xs.get(fim), 0.01f);
        }
    }

    @Test
    void deveManterADeclaracaoDeRecebimentoDentroDaColunaDoCanhoto() throws Exception {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getNota().getInfo().getEmitente().setRazaoSocial("EMPRESA DE NOME MUITO COMPRIDO COMERCIO E INDUSTRIA LTDA ME");
        try (final PDDocument documento = Loader.loadPDF(paisagem.gerar(nota, null))) {
            final List<Float> xs = new ArrayList<>();
            final String vertical = textoVertical(documento, 1, xs);
            final float inicio = PDRectangle.A4.getHeight() - DanfeCanvas.MARGEM - DanfeLeiaute.LARGURA_CANHOTO;
            for (int i = vertical.indexOf("RECEBEMOS"); i < vertical.indexOf("AOLADO") + "AOLADO".length(); i++) {
                // a coluna da declaracao tem 28 pt
                Assertions.assertTrue(xs.get(i) > inicio && xs.get(i) < inicio + 28f, vertical.charAt(i) + " em " + xs.get(i));
            }
        }
    }
}
