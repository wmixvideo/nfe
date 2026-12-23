package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.mdfe3.classes.def.MDFUnidadeMedidaPesoBrutoCarga;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeFormatador;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.oned.Code128Reader;
import com.google.zxing.qrcode.QRCodeReader;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Testes do topo do DAMDFE: emitente, identificacao, codigos e protocolo.
 */
class DamdfeCabecalhoTest {

    private static final String CHAVE = "33200736293264000128580010000000301045981192";
    private static final String AVISO_HOMOLOGACAO = "EMITIDO EM AMBIENTE DE HOMOLOGAÇÃO – SEM VALOR FISCAL";
    private static final float PIXELS_POR_MM = 300 / 25.4f;

    private static void contem(final String texto, final String... trechos) {
        for (final String trecho : trechos) {
            Assertions.assertTrue(texto.contains(trecho), () -> "Faltou \"" + trecho + "\" em: " + texto);
        }
    }

    private static String textoDoXml(final String xml) throws Exception {
        return String.join(" ", DamdfeTexto.folhas(new MDFGeraDamdfe().gerar(xml, null)));
    }

    /** Recorta uma area da primeira folha, em milimetros, a 300 dpi (a resolucao minima do manual). */
    private static BufferedImage area(final MDFProcessado manifesto, final float x, final float y, final float largura, final float altura) throws Exception {
        try (final PDDocument documento = Loader.loadPDF(new MDFGeraDamdfe().gerar(manifesto, null))) {
            final BufferedImage folha = new PDFRenderer(documento).renderImageWithDPI(0, 300);
            return folha.getSubimage(Math.round(x * PIXELS_POR_MM), Math.round(y * PIXELS_POR_MM), Math.round(largura * PIXELS_POR_MM), Math.round(altura * PIXELS_POR_MM));
        }
    }

    private static BufferedImage areaDoQrCode() throws Exception {
        return area(DamdfeTexto.manifesto(), 175, 5, 34, 32);
    }

    private static BufferedImage areaDasBarras() throws Exception {
        return area(DamdfeTexto.manifesto(), 101, 57, 100, 17);
    }

    private static String decodificar(final Reader leitor, final BufferedImage imagem) throws Exception {
        final int largura = imagem.getWidth();
        final int[] pixels = imagem.getRGB(0, 0, largura, imagem.getHeight(), null, 0, largura);
        return leitor.decode(new BinaryBitmap(new HybridBinarizer(new RGBLuminanceSource(largura, imagem.getHeight(), pixels)))).getText();
    }

    /** Menor retangulo com todos os pixels escuros, em pixels. */
    private static Rectangle desenho(final BufferedImage imagem) {
        Rectangle desenho = null;
        for (int y = 0; y < imagem.getHeight(); y++) {
            for (int x = 0; x < imagem.getWidth(); x++) {
                if ((imagem.getRGB(x, y) & 0xFF) < 128) {
                    final Rectangle pixel = new Rectangle(x, y, 1, 1);
                    desenho = desenho == null ? pixel : desenho.union(pixel);
                }
            }
        }
        return desenho;
    }

    @Test
    void deveImprimirOEmitente() throws Exception {
        contem(DamdfeTexto.texto(DamdfeTexto.manifesto()), "XXXXXXXXXXXXXXXXXXXX", "VVVVVVVVVVVVV, 1234, ASDFG - BBBBBBBBBB", "Angra dos Reis - RJ", "CEP 99999-999",
                "CNPJ: 99.999.999/9999-99", "IE: 9999999999", "RNTRC: 87654321");
    }

    @Test
    void deveImprimirIdentificacao() throws Exception {
        contem(DamdfeTexto.texto(DamdfeTexto.manifesto()), "DAMDFE - Documento Auxiliar de Manifesto Eletrônico de Documentos Fiscais",
                "Modelo 58", "Série 1", "Número 123654", "FL 1/1", "Data e hora de Emissão 28/05/2019 11:07:55", "UF Carreg. RJ", "UF Descarreg. ES");
    }

    @Test
    void deveImprimirQuantidadesProtocoloEChave() throws Exception {
        contem(DamdfeTexto.texto(DamdfeTexto.manifesto()), "Modelo Rodoviário de Carga", "Qtd. CTe 1", "Qtd. NFe 1", "456.589,5800", "CONTROLE DO FISCO",
                "Protocolo de autorização 999999999999999 - 02/07/2020 às 23:29:33", "Chave de Acesso " + DanfeFormatador.chaveAcesso(CHAVE),
                "Consulte em https://dfe-portal.svrs.rs.gov.br/MDFe/consulta");
    }

    @Test
    void deveImprimirZeroNaQuantidadeNaoInformada() throws Exception {
        contem(textoDoXml(DamdfeTexto.manifesto().toString().replace("<qCTe>1</qCTe>", "")), "Qtd. CTe 0", "Qtd. NFe 1");
    }

    @Test
    void deveImprimirUnidadeDoPeso() throws Exception {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().getInfoTotal().setUnidadeMedidaPesoBrutoCarga(MDFUnidadeMedidaPesoBrutoCarga.KG);
        contem(DamdfeTexto.texto(manifesto), "Peso total (Kg)");
        manifesto.getMdfe().getInfo().getInfoTotal().setUnidadeMedidaPesoBrutoCarga(MDFUnidadeMedidaPesoBrutoCarga.TON);
        contem(DamdfeTexto.texto(manifesto), "Peso total (Ton)");
    }

    @Test
    void deveImprimirAvisoSoEmHomologacao() throws Exception {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        contem(DamdfeTexto.texto(manifesto), AVISO_HOMOLOGACAO);
        manifesto.getMdfe().getInfo().getIdentificacao().setAmbiente(DFAmbiente.PRODUCAO);
        Assertions.assertFalse(DamdfeTexto.texto(manifesto).contains("SEM VALOR"));
    }

    /** O texto na diagonal complementa o aviso da area do protocolo, que o manual exige (item 2.5). */
    @Test
    void deveEscreverSemValorFiscalNaDiagonalEmTodasAsFolhasSoEmHomologacao() throws Exception {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().getInformacoesAdicionais().setInformacoesComplementaresInteresseContribuinte(StringUtils.repeat("OBSERVACAO\n", 400).trim());
        final List<Boolean> homologacao = folhasComTextoDiagonal(manifesto);
        Assertions.assertTrue(homologacao.size() > 1);
        Assertions.assertFalse(homologacao.contains(false));
        manifesto.getMdfe().getInfo().getIdentificacao().setAmbiente(DFAmbiente.PRODUCAO);
        Assertions.assertFalse(folhasComTextoDiagonal(manifesto).contains(true));
    }

    private static List<Boolean> folhasComTextoDiagonal(final MDFProcessado manifesto) throws Exception {
        final List<Boolean> folhas = new ArrayList<>();
        try (PDDocument documento = Loader.loadPDF(new MDFGeraDamdfe().gerar(manifesto, null))) {
            for (int i = 0; i < documento.getNumberOfPages(); i++) {
                final BufferedImage folha = new PDFRenderer(documento).renderImageWithDPI(i, 72);
                boolean vermelho = false;
                for (int x = folha.getWidth() / 2 - 20; x < folha.getWidth() / 2 + 20; x++) {
                    final Color cor = new Color(folha.getRGB(x, folha.getHeight() / 2));
                    vermelho |= cor.getRed() - cor.getGreen() > 40 && cor.getRed() - cor.getBlue() > 40;
                }
                folhas.add(vermelho);
            }
        }
        return folhas;
    }

    @Test
    void deveImprimirCpfDoEmitente() throws Exception {
        contem(textoDoXml(DamdfeTexto.manifesto().toString().replace("<emit><CNPJ>99999999999999</CNPJ>", "<emit><CPF>12345678901</CPF>")), "CPF: 123.456.789-01");
    }

    @Test
    void deveImprimirCnpjAlfanumerico() throws Exception {
        contem(textoDoXml(DamdfeTexto.manifesto().toString().replace("<emit><CNPJ>99999999999999</CNPJ>", "<emit><CNPJ>AB999999999999</CNPJ>")), "CNPJ: AB.999.999/9999-99");
    }

    @Test
    void deveImprimirEmitenteComTextosNoTamanhoMaximo() throws Exception {
        final String nome = StringUtils.repeat("M", 60);
        final String logradouro = StringUtils.repeat("RUA GRANDE ", 23) + "F";
        final String texto = textoDoXml(DamdfeTexto.manifesto().toString().replace("XXXXXXXXXXXXXXXXXXXX", nome).replace("VVVVVVVVVVVVV", logradouro));
        contem(texto, nome, logradouro, "Angra dos Reis - RJ");
    }

    @Test
    void deveGerarQrCodeLegivel() throws Exception {
        Assertions.assertEquals(DamdfeTexto.manifesto().getMdfe().getMdfInfoSuplementar().getQrCodMDFe(), decodificar(new QRCodeReader(), areaDoQrCode()));
    }

    @Test
    void deveGerarCodigoDeBarrasLegivel() throws Exception {
        Assertions.assertEquals(CHAVE, decodificar(new Code128Reader(), areaDasBarras()));
    }

    /** CNPJ alfanumerico na chave (NT 2025.001): o codigo de barras alterna os subconjuntos do CODE-128, porque o C so tem numeros. */
    @Test
    void deveImprimirChaveComCnpjAlfanumerico() throws Exception {
        final String chave = "33200712ABC34501DE35580010000000301045981192";
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().setIdentificador(chave);
        manifesto.getMdfe().getMdfInfoSuplementar().setQrCodMDFe("https://dfe-portal.svrs.rs.gov.br/mdfe/qrCode?chMDFe=" + chave + "&tpAmb=2");
        contem(DamdfeTexto.texto(manifesto), DanfeFormatador.chaveAcesso(chave));
        Assertions.assertEquals(chave, decodificar(new Code128Reader(), area(manifesto, 101, 57, 100, 17)));
        Assertions.assertTrue(decodificar(new QRCodeReader(), area(manifesto, 175, 5, 34, 32)).contains(chave));
    }

    @Test
    void deveRespeitarMedidasDoManual() throws Exception {
        final Rectangle qrCode = desenho(areaDoQrCode());
        Assertions.assertEquals(22f, qrCode.width / PIXELS_POR_MM, 0.2f);
        Assertions.assertEquals(22f, qrCode.height / PIXELS_POR_MM, 0.2f);

        final Rectangle barras = desenho(areaDasBarras());
        // o manual aceita de 15 a 25 mm; a tolerancia e a do arredondamento para pixels
        Assertions.assertEquals(15f, barras.height / PIXELS_POR_MM, 0.1f);
        // 277 modulos dentro de 9 cm, que ainda guardam 10 modulos de margem clara de cada lado
        Assertions.assertEquals(277 * 90f / 297, barras.width / PIXELS_POR_MM, 0.3f);
    }

    @Test
    void deveGerarSemQrCode() throws Exception {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().setMdfInfoSuplementar(null);
        contem(DamdfeTexto.texto(manifesto), "Número 123654");
    }

    @Test
    void devePintarOFundoDosQuadros() throws Exception {
        final float topo = DanfeCanvas.MM * 8 + 76 + 2;
        final BufferedImage quadro = area(DamdfeTexto.manifesto(), 9, topo / DanfeCanvas.MM, 1, 0.3f);
        Assertions.assertEquals(235, quadro.getRGB(1, 1) & 0xFF);
    }
}
