package com.fincatto.documentofiscal.nfe400.danfe;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDFormContentStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.pdmodel.font.encoding.WinAnsiEncoding;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.util.Matrix;

import java.awt.Color;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Primitivas de desenho do DANFE sobre o PDFBox: caixas com rotulo, texto com quebra, codigo de barras, QR Code, imagem e paginacao.
 * Todas as medidas sao em pontos; o eixo x e relativo a margem esquerda e o cursor vertical marca o topo do proximo elemento.
 * Os metodos de desenho nao movem o cursor: quem chama usa {@link #avancar(float)}.
 *
 * <p>Publica so para os geradores de outros documentos desta biblioteca (ex.: DAMDFE): e de uso interno e pode mudar sem aviso.
 *
 * @author Marcos Lombardi de Andrade
 */
public final class DanfeCanvas {

    /**
     * Alinhamento horizontal do valor dentro de uma caixa.
     */
    public enum Alinhamento {ESQUERDA, CENTRO, DIREITA}

    public static final float MM = 72f / 25.4f;
    static final float MARGEM = 8 * MM;

    static final float ALTURA_TITULO = 8.5f;

    private static final float TAMANHO_ROTULO = 5.5f;
    private static final float TAMANHO_TITULO = 6.5f;
    private static final float TAMANHO_RODAPE = 6f;
    private static final Color COR_RODAPE = new Color(64, 64, 64);
    private static final float ALTURA_RODAPE = 10f;
    private static final float TAMANHO_VALOR = 6f;
    private static final float TAMANHO_MINIMO_VALOR = 4f;
    private static final float ALTURA_CAIXA_BAIXA = 15f;
    private static final float ESPACO_LINHA = 1.2f;

    private final PDDocument documento;
    private final PDFont fonte;
    private final PDFont negrito;
    private final PDFont monoespacada;
    private PDPageContentStream conteudo;
    private float y;
    private final List<String> marcasDagua = new ArrayList<>();
    private final DanfeCreditos creditos;
    private boolean paginar = true;
    private boolean encolherUltimaPagina;
    private Runnable cabecalhoDasFolhasSeguintes;
    private PDFormXObject totalDeFolhas;
    private float tamanhoDoTotalDeFolhas;
    private final PDRectangle pagina;
    private final float margem;
    private final float margemEsquerda;
    private final float margemDireita;
    private final DanfeLeiaute leiaute;

    public DanfeCanvas(final PDDocument documento) {
        this(documento, null);
    }

    /**
     * @param documento documento onde as paginas sao criadas
     * @param creditos rodape personalizado impresso em todas as paginas, ou null; quando informado, reserva a faixa inferior da pagina
     */
    DanfeCanvas(final PDDocument documento, final DanfeCreditos creditos) {
        this(documento, DanfeLeiaute.RETRATO, creditos);
    }

    /**
     * @param documento documento onde as paginas sao criadas
     * @param leiaute medidas da orientacao: tamanho da pagina e margem da direita
     * @param creditos rodape personalizado impresso em todas as paginas, ou null
     */
    DanfeCanvas(final PDDocument documento, final DanfeLeiaute leiaute, final DanfeCreditos creditos) {
        this(documento, leiaute.pagina, MARGEM, MARGEM, leiaute.margemDireita, creditos, leiaute);
    }

    /**
     * @param documento documento onde as paginas sao criadas
     * @param pagina tamanho das paginas
     * @param margem margem das quatro bordas, em pontos
     */
    DanfeCanvas(final PDDocument documento, final PDRectangle pagina, final float margem) {
        this(documento, pagina, margem, margem, margem, null, DanfeLeiaute.RETRATO);
    }

    /**
     * @param documento documento onde as paginas sao criadas
     * @param pagina tamanho das paginas
     * @param margem margem de cima e de baixo, em pontos
     * @param margemEsquerda margem da esquerda, em pontos
     * @param margemDireita margem da direita, em pontos
     */
    DanfeCanvas(final PDDocument documento, final PDRectangle pagina, final float margem, final float margemEsquerda, final float margemDireita) {
        this(documento, pagina, margem, margemEsquerda, margemDireita, null, DanfeLeiaute.RETRATO);
    }

    private DanfeCanvas(final PDDocument documento, final PDRectangle pagina, final float margem, final float margemEsquerda, final float margemDireita,
                        final DanfeCreditos creditos, final DanfeLeiaute leiaute) {
        this.documento = documento;
        this.pagina = pagina;
        this.margem = margem;
        this.margemEsquerda = margemEsquerda;
        this.margemDireita = margemDireita;
        this.leiaute = leiaute;
        // sem nenhum texto nao ha o que imprimir, entao tambem nao reserva a faixa inferior
        this.creditos = creditos != null && (creditos.getEsquerda() != null || creditos.getDireita() != null) ? creditos : null;
        // fontes padrao do PDF, sem embutir: o WinAnsi delas cobre todo o Latin-1 que o XSD aceita nos textos da nota (TString)
        this.fonte = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        this.negrito = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
        this.monoespacada = new PDType1Font(Standard14Fonts.FontName.COURIER);
        abrirPagina();
    }

    /**
     * Prepara o texto para o PDF: troca caracteres de controle por espaco e o que esta fora do WinAnsi das fontes por "?".
     *
     * @param texto texto original, ou null
     * @return texto que a fonte consegue desenhar
     */
    private String limpar(final String texto) {
        final StringBuilder resultado = new StringBuilder();
        DanfeFormatador.semCaracteresDeControle(texto).codePoints()
                .forEach(codigo -> resultado.appendCodePoint(WinAnsiEncoding.INSTANCE.contains(GlyphList.getAdobeGlyphList().codePointToName(codigo)) ? codigo : '?'));
        return resultado.toString();
    }

    /**
     * Adiciona uma pagina ao documento e posiciona o cursor no topo, dentro da margem.
     */
    private void abrirPagina() {
        try {
            final PDPage novaPagina = new PDPage(this.pagina);
            this.documento.addPage(novaPagina);
            this.conteudo = new PDPageContentStream(this.documento, novaPagina);
            this.y = this.pagina.getHeight() - this.margem;
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Fecha a pagina corrente e abre uma nova, ja com o cabecalho das folhas seguintes, se definido.
     */
    public void novaPagina() {
        try {
            this.conteudo.close();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
        abrirPagina();
        if (this.cabecalhoDasFolhasSeguintes != null) {
            this.cabecalhoDasFolhasSeguintes.run();
        }
    }

    /**
     * Define o que e desenhado no topo de cada pagina aberta por {@link #novaPagina()}, antes do restante do conteudo.
     *
     * @param cabecalho desenho do cabecalho, que deixa o cursor logo abaixo dele
     */
    public void cabecalhoDasFolhasSeguintes(final Runnable cabecalho) {
        this.cabecalhoDasFolhasSeguintes = cabecalho;
    }

    /**
     * Escreve o texto seguido de "FOLHA n/N", com o numero desta pagina, numa linha centralizada na largura; nao move o cursor.
     * O total de folhas so e conhecido ao fechar o documento, entao fica num XObject desenhado em todas as paginas e preenchido
     * em {@link #fechar()}; para centralizar, supoe-se que o total tem tantos digitos quanto o numero da folha.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto antes da folha, ou vazio
     * @param tamanhoFonte tamanho da fonte, em pontos
     */
    void folha(final float x, final float largura, final String texto, final float tamanhoFonte) {
        final String folha = limpar(texto) + "FOLHA " + paginas() + "/";
        final float sobra = Math.max(0f, largura - larguraNaFonte(this.fonte, folha + paginas(), tamanhoFonte));
        final float inicio = this.margemEsquerda + x + sobra / 2;
        final float yBase = this.y - tamanhoFonte;
        escrever(this.fonte, tamanhoFonte, Color.BLACK, inicio, yBase, folha);
        if (this.totalDeFolhas == null) {
            this.totalDeFolhas = new PDFormXObject(this.documento);
            this.totalDeFolhas.setResources(new PDResources());
            this.totalDeFolhas.setBBox(new PDRectangle(0, -tamanhoFonte, 10 * tamanhoFonte, 3 * tamanhoFonte));
            this.tamanhoDoTotalDeFolhas = tamanhoFonte;
        }
        try {
            this.conteudo.saveGraphicsState();
            this.conteudo.transform(Matrix.getTranslateInstance(inicio + larguraNaFonte(this.fonte, folha, tamanhoFonte), yBase));
            this.conteudo.drawForm(this.totalDeFolhas);
            this.conteudo.restoreGraphicsState();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * @return posicao vertical do cursor, em pontos a partir da base da pagina
     */
    public float y() {
        return this.y;
    }

    /**
     * @return medidas da orientacao das paginas
     */
    DanfeLeiaute leiaute() {
        return this.leiaute;
    }

    /**
     * @return largura entre as margens esquerda e direita, em pontos
     */
    public float larguraUtil() {
        return this.pagina.getWidth() - this.margemEsquerda - this.margemDireita;
    }

    /**
     * Move o cursor para baixo (ou para cima, se negativo).
     *
     * @param altura deslocamento em pontos
     */
    public void avancar(final float altura) {
        this.y -= altura;
    }

    /**
     * @return espaco vertical que ainda cabe na pagina, em pontos
     */
    public float restante() {
        return this.y - this.margem - (this.creditos == null ? 0 : ALTURA_RODAPE);
    }

    /**
     * @return numero de paginas do documento ate agora
     */
    public int paginas() {
        return this.documento.getNumberOfPages();
    }

    /**
     * Abre uma nova pagina quando o espaco restante e menor que a altura pedida; sem efeito depois de {@link #semPaginacao()}.
     *
     * @param altura espaco necessario, em pontos
     */
    public void garantir(final float altura) {
        if (this.paginar && restante() < altura) {
            novaPagina();
        }
    }

    /**
     * Desenha a barra de titulo de um bloco, com a largura util e {@link #ALTURA_TITULO}; nao move o cursor.
     *
     * @param texto titulo do bloco
     */
    void titulo(final String texto) {
        titulo(0, larguraUtil(), texto, Alinhamento.ESQUERDA);
    }

    /**
     * Desenha a barra de titulo de um bloco na largura informada, com {@link #ALTURA_TITULO}; nao move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura da barra, em pontos
     * @param texto titulo do bloco
     * @param alinhamento alinhamento do titulo dentro da barra
     */
    void titulo(final float x, final float largura, final String texto, final Alinhamento alinhamento) {
        try {
            this.conteudo.setLineWidth(0.5f);
            this.conteudo.setStrokingColor(Color.BLACK);
            this.conteudo.setNonStrokingColor(new Color(225, 225, 225));
            this.conteudo.addRect(this.margemEsquerda + x, this.y - ALTURA_TITULO, largura, ALTURA_TITULO);
            this.conteudo.fillAndStroke();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
        final String limpo = limpar(texto);
        final float sobra = Math.max(0f, largura - 4 - larguraNaFonte(this.negrito, limpo, TAMANHO_TITULO));
        final float deslocamento = alinhamento == Alinhamento.DIREITA ? sobra : alinhamento == Alinhamento.CENTRO ? sobra / 2 : 0;
        escrever(this.negrito, TAMANHO_TITULO, Color.BLACK, this.margemEsquerda + x + 2 + deslocamento, this.y - 6.3f, limpo);
    }

    /**
     * Acrescenta uma linha a marca d'agua, aplicada em todas as paginas ao fechar o documento; a primeira linha fica em cima.
     *
     * @param texto texto da marca d'agua
     */
    void marcaDagua(final String texto) {
        this.marcasDagua.add(texto);
    }

    /**
     * Escreve na folha atual um texto grande, em vermelho claro e em diagonal, centralizado na pagina. Chamado antes do restante
     * do conteudo, fica atras dele. Nao move o cursor.
     *
     * @param texto texto a escrever
     * @param tamanhoFonte tamanho da fonte, em pontos
     */
    public void textoDiagonal(final String texto, final float tamanhoFonte) {
        final String limpo = limpar(texto);
        try {
            this.conteudo.saveGraphicsState();
            this.conteudo.transform(Matrix.getRotateInstance(Math.toRadians(53), this.pagina.getWidth() / 2, this.pagina.getHeight() / 2));
            escrever(this.negrito, tamanhoFonte, new Color(222, 148, 148), -larguraNaFonte(this.negrito, limpo, tamanhoFonte) / 2, -0.36f * tamanhoFonte, limpo);
            this.conteudo.restoreGraphicsState();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return altura de uma linha de texto, em pontos
     */
    public float alturaLinha(final float tamanhoFonte) {
        return tamanhoFonte * ESPACO_LINHA;
    }

    /**
     * @param texto texto a medir
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return largura do texto na fonte padrao, em pontos
     */
    float largura(final String texto, final float tamanhoFonte) {
        return larguraNaFonte(this.fonte, limpar(texto), tamanhoFonte);
    }

    /**
     * @param texto texto a medir
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return largura do texto na fonte em negrito, em pontos
     */
    float larguraNegrito(final String texto, final float tamanhoFonte) {
        return larguraNaFonte(this.negrito, limpar(texto), tamanhoFonte);
    }

    /**
     * Mede o texto na fonte informada.
     *
     * @return largura em pontos
     */
    private float larguraNaFonte(final PDFont fonte, final String texto, final float tamanhoFonte) {
        try {
            return fonte.getStringWidth(texto) / 1000f * tamanhoFonte;
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Quebra o texto por palavras (e por caractere, quando a palavra nao cabe), respeitando as quebras de linha.
     *
     * @param texto texto a quebrar, ou null
     * @param largura largura maxima de cada linha, em pontos
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return linhas que cabem na largura (pelo menos uma)
     */
    List<String> quebrar(final String texto, final float largura, final float tamanhoFonte) {
        return quebrar(this.fonte, texto, largura, tamanhoFonte);
    }

    /**
     * Como {@link #quebrar(String, float, float)}, medindo na fonte em negrito quando pedido.
     *
     * @param texto texto a quebrar, ou null
     * @param largura largura maxima de cada linha, em pontos
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param negrito true para medir na fonte em negrito
     * @return linhas que cabem na largura (pelo menos uma)
     */
    public List<String> quebrar(final String texto, final float largura, final float tamanhoFonte, final boolean negrito) {
        return quebrar(negrito ? this.negrito : this.fonte, texto, largura, tamanhoFonte);
    }

    private List<String> quebrar(final PDFont fonteDoTexto, final String texto, final float largura, final float tamanhoFonte) {
        if (texto == null) {
            return Collections.singletonList("");
        }
        final List<String> linhas = new ArrayList<>();
        for (final String paragrafo : texto.split("\r?\n", -1)) {
            quebrarParagrafo(fonteDoTexto, limpar(paragrafo), largura, tamanhoFonte, linhas);
        }
        return linhas;
    }

    /**
     * Quebra um paragrafo (sem quebras de linha) e acrescenta as linhas resultantes a lista.
     */
    private void quebrarParagrafo(final PDFont fonteDoTexto, final String paragrafo, final float largura, final float tamanhoFonte, final List<String> linhas) {
        StringBuilder atual = new StringBuilder();
        for (final String palavra : paragrafo.split(" ")) {
            if (palavra.isEmpty()) {
                continue;
            }
            final String candidato = atual.length() == 0 ? palavra : atual + " " + palavra;
            if (larguraNaFonte(fonteDoTexto, candidato, tamanhoFonte) <= largura) {
                atual = new StringBuilder(candidato);
                continue;
            }
            if (atual.length() > 0) {
                linhas.add(atual.toString());
                atual = new StringBuilder();
            }
            if (larguraNaFonte(fonteDoTexto, palavra, tamanhoFonte) <= largura) {
                atual.append(palavra);
                continue;
            }
            for (final char c : palavra.toCharArray()) {
                if (atual.length() > 0 && larguraNaFonte(fonteDoTexto, atual.toString() + c, tamanhoFonte) > largura) {
                    linhas.add(atual.toString());
                    atual = new StringBuilder();
                }
                atual.append(c);
            }
        }
        linhas.add(atual.toString());
    }

    /**
     * Texto ja quebrado em linhas, com o tamanho de fonte escolhido para caber no quadro.
     */
    static final class TextoAjustado {
        final float tamanho;
        final List<String> linhas;

        /**
         * @param tamanho tamanho da fonte, em pontos
         * @param linhas linhas que cabem no quadro
         */
        private TextoAjustado(final float tamanho, final List<String> linhas) {
            this.tamanho = tamanho;
            this.linhas = linhas;
        }

        /**
         * @return as linhas unidas por quebra de linha
         */
        String texto() {
            return String.join("\n", this.linhas);
        }
    }

    /**
     * Reduz a fonte (do maximo ao minimo, em passos de 0,5) ate o texto caber na altura; se ainda nao couber, corta as ultimas linhas.
     *
     * @param texto texto a ajustar
     * @param largura largura do quadro, em pontos
     * @param altura altura do quadro, em pontos
     * @param tamanhoMaximo maior fonte tentada
     * @param tamanhoMinimo menor fonte tentada
     * @return texto ajustado
     */
    TextoAjustado ajustarAoQuadro(final String texto, final float largura, final float altura, final float tamanhoMaximo, final float tamanhoMinimo) {
        float tamanho = tamanhoMaximo;
        List<String> linhas = quebrar(texto, largura, tamanho);
        while (linhas.size() * alturaLinha(tamanho) > altura && tamanho - 0.5f >= tamanhoMinimo) {
            tamanho -= 0.5f;
            linhas = quebrar(texto, largura, tamanho);
        }
        final int capacidade = Math.max(1, (int) (altura / alturaLinha(tamanho)));
        return new TextoAjustado(tamanho, linhas.size() > capacidade ? new ArrayList<>(linhas.subList(0, capacidade)) : linhas);
    }

    /**
     * Desenha o texto quebrado a partir do cursor; nao pagina.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return altura ocupada, em pontos
     */
    float texto(final float x, final float largura, final String texto, final float tamanhoFonte) {
        return texto(x, largura, texto, tamanhoFonte, Alinhamento.ESQUERDA, false);
    }

    /**
     * Desenha o texto quebrado a partir do cursor, com cada linha alinhada dentro da largura; nao pagina.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param alinhamento alinhamento de cada linha dentro da largura
     * @param negrito true para desenhar na fonte em negrito
     * @return altura ocupada, em pontos
     */
    public float texto(final float x, final float largura, final String texto, final float tamanhoFonte, final Alinhamento alinhamento, final boolean negrito) {
        return texto(x, largura, texto, tamanhoFonte, alinhamento, negrito, Color.BLACK);
    }

    /**
     * Como {@link #texto(float, float, String, float, Alinhamento, boolean)}, na cor informada.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param alinhamento alinhamento de cada linha dentro da largura
     * @param negrito true para desenhar na fonte em negrito
     * @param cor cor do texto
     * @return altura ocupada, em pontos
     */
    float texto(final float x, final float largura, final String texto, final float tamanhoFonte, final Alinhamento alinhamento, final boolean negrito,
                final Color cor) {
        final PDFont fonteDoTexto = negrito ? this.negrito : this.fonte;
        final List<String> linhas = quebrar(fonteDoTexto, texto, largura, tamanhoFonte);
        for (int i = 0; i < linhas.size(); i++) {
            final float sobra = Math.max(0f, largura - larguraNaFonte(fonteDoTexto, linhas.get(i), tamanhoFonte));
            final float deslocamento = alinhamento == Alinhamento.DIREITA ? sobra : alinhamento == Alinhamento.CENTRO ? sobra / 2 : 0;
            escrever(fonteDoTexto, tamanhoFonte, cor, this.margemEsquerda + x + deslocamento, this.y - tamanhoFonte - i * alturaLinha(tamanhoFonte), linhas.get(i));
        }
        return linhas.size() * alturaLinha(tamanhoFonte);
    }

    /**
     * Desenha uma linha com o rotulo a esquerda e o valor a direita, ligados por pontos, como nos itens do modelo da NT 2026.010;
     * sem valor, so o rotulo. Quando os dois nao cabem juntos, o rotulo e cortado. Nao quebra nem move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param rotulo rotulo, desenhado com os pontos na cor informada
     * @param valor valor, em preto, ou null
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param corDoRotulo cor do rotulo e dos pontos
     */
    void pontilhado(final float x, final float largura, final String rotulo, final String valor, final float tamanhoFonte, final Color corDoRotulo) {
        final String textoDoValor = valor == null ? "" : limpar(valor);
        final float larguraDoValor = larguraNaFonte(this.fonte, textoDoValor, tamanhoFonte);
        final float espaco = textoDoValor.isEmpty() ? 0 : larguraDoValor + 1;
        final String textoDoRotulo = cortar(limpar(rotulo), tamanhoFonte, Math.max(0f, largura - espaco));
        final StringBuilder rotuloComPontos = new StringBuilder(textoDoRotulo);
        if (!textoDoValor.isEmpty()) {
            final float sobra = largura - espaco - larguraNaFonte(this.fonte, textoDoRotulo, tamanhoFonte);
            for (int i = (int) (sobra / larguraNaFonte(this.fonte, ".", tamanhoFonte)); i > 0; i--) {
                rotuloComPontos.append('.');
            }
        }
        escrever(this.fonte, tamanhoFonte, corDoRotulo, this.margemEsquerda + x, this.y - tamanhoFonte, rotuloComPontos.toString());
        escrever(this.fonte, tamanhoFonte, Color.BLACK, this.margemEsquerda + x + largura - larguraDoValor, this.y - tamanhoFonte, textoDoValor);
    }

    /**
     * Como {@link #texto(float, float, String, float, Alinhamento, boolean)}, mas linha a linha e movendo o cursor: se o cupom for
     * paginado, o texto continua na pagina seguinte em vez de passar do limite de altura da pagina.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param alinhamento alinhamento de cada linha dentro da largura
     * @param negrito true para desenhar na fonte em negrito
     */
    public void textoPaginado(final float x, final float largura, final String texto, final float tamanhoFonte, final Alinhamento alinhamento, final boolean negrito) {
        final PDFont fonteDoTexto = negrito ? this.negrito : this.fonte;
        for (final String linha : quebrar(fonteDoTexto, texto, largura, tamanhoFonte)) {
            garantir(alturaLinha(tamanhoFonte));
            final float sobra = Math.max(0f, largura - larguraNaFonte(fonteDoTexto, linha, tamanhoFonte));
            final float deslocamento = alinhamento == Alinhamento.DIREITA ? sobra : alinhamento == Alinhamento.CENTRO ? sobra / 2 : 0;
            escrever(fonteDoTexto, tamanhoFonte, Color.BLACK, this.margemEsquerda + x + deslocamento, this.y - tamanhoFonte, linha);
            avancar(alturaLinha(tamanhoFonte));
        }
    }

    /**
     * Desenha uma unica linha de texto centralizada na largura informada, a partir do cursor; nao quebra nem pagina.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     */
    void textoCentralizado(final float x, final float largura, final String texto, final float tamanhoFonte) {
        final float sobra = Math.max(0f, largura - larguraNaFonte(this.fonte, texto, tamanhoFonte));
        escrever(this.fonte, tamanhoFonte, Color.BLACK, this.margemEsquerda + x + sobra / 2, this.y - tamanhoFonte, texto);
    }

    /**
     * Desenha texto ja formatado em colunas, em fonte monoespacada, a partir do cursor: preserva os espacos e as quebras de
     * linha do texto e quebra por caractere a linha que passar da largura. Nao pagina nem move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar, com quebras de linha {@code \n} ou {@code \r\n}
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @return altura ocupada, em pontos
     */
    float textoPreformatado(final float x, final float largura, final String texto, final float tamanhoFonte) {
        final List<String> linhas = linhasPreformatadas(largura, texto, tamanhoFonte);
        for (int i = 0; i < linhas.size(); i++) {
            escrever(this.monoespacada, tamanhoFonte, Color.BLACK, this.margemEsquerda + x, this.y - tamanhoFonte - i * alturaLinha(tamanhoFonte), linhas.get(i));
        }
        return linhas.size() * alturaLinha(tamanhoFonte);
    }

    /**
     * Como {@link #textoPreformatado}, mas reserva espaco para cada linha visual (ja quebrada pela largura) antes de desenha-la e
     * move o cursor: se o cupom for paginado, o texto continua na pagina seguinte, mesmo no meio de uma linha original muito longa.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura disponivel, em pontos
     * @param texto texto a desenhar, com quebras de linha {@code \n} ou {@code \r\n}
     * @param tamanhoFonte tamanho da fonte, em pontos
     */
    void textoPreformatadoPaginado(final float x, final float largura, final String texto, final float tamanhoFonte) {
        for (final String linha : linhasPreformatadas(largura, texto, tamanhoFonte)) {
            garantir(alturaLinha(tamanhoFonte));
            escrever(this.monoespacada, tamanhoFonte, Color.BLACK, this.margemEsquerda + x, this.y - tamanhoFonte, linha);
            avancar(alturaLinha(tamanhoFonte));
        }
    }

    /**
     * Passa a ignorar {@link #garantir}: todo o conteudo fica na mesma pagina, qualquer que seja o tamanho.
     */
    void semPaginacao() {
        this.paginar = false;
    }

    /**
     * Ao fechar, reduz a ultima pagina a altura que o conteudo ocupou (mais as margens), em vez de deixa-la com a altura cheia.
     */
    void encolherUltimaPagina() {
        this.encolherUltimaPagina = true;
    }

    private List<String> linhasPreformatadas(final float largura, final String texto, final float tamanhoFonte) {
        final List<String> linhas = new ArrayList<>();
        // fonte monoespacada: todos os caracteres tem a mesma largura, entao o corte e direto (a folga cobre erro de ponto flutuante)
        final int cabem = Math.max(1, (int) ((largura + 0.001f) / larguraNaFonte(this.monoespacada, "M", tamanhoFonte)));
        for (final String linha : (texto == null ? "" : texto).split("\r?\n", -1)) {
            String resto = limpar(linha);
            while (resto.length() > cabem) {
                linhas.add(resto.substring(0, cabem));
                resto = resto.substring(cabem);
            }
            linhas.add(resto);
        }
        return linhas;
    }

    /**
     * Pinta um retangulo sem borda do cursor para baixo, para servir de fundo ao texto desenhado depois; nao move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura do retangulo, em pontos
     * @param altura altura do retangulo, em pontos
     * @param cor cor do fundo
     */
    public void fundo(final float x, final float largura, final float altura, final Color cor) {
        try {
            this.conteudo.setNonStrokingColor(cor);
            this.conteudo.addRect(this.margemEsquerda + x, this.y - altura, largura, altura);
            this.conteudo.fill();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha uma linha horizontal no nivel do cursor; nao move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura comprimento da linha, em pontos
     * @param espessura espessura do traco, em pontos
     * @param tracejada true para tracejada (3 pontos de traco e 2 de vazio), false para inteira
     */
    public void linhaHorizontal(final float x, final float largura, final float espessura, final boolean tracejada) {
        try {
            this.conteudo.setStrokingColor(Color.BLACK);
            this.conteudo.setLineWidth(espessura);
            this.conteudo.setLineDashPattern(tracejada ? new float[]{3f, 2f} : new float[0], 0);
            this.conteudo.moveTo(this.margemEsquerda + x, this.y);
            this.conteudo.lineTo(this.margemEsquerda + x + largura, this.y);
            this.conteudo.stroke();
            this.conteudo.setLineDashPattern(new float[0], 0);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha uma linha vertical do cursor para baixo; nao move o cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param altura comprimento da linha, em pontos
     * @param espessura espessura do traco, em pontos
     * @param tracejada true para tracejada (3 pontos de traco e 2 de vazio), false para inteira
     */
    void linhaVertical(final float x, final float altura, final float espessura, final boolean tracejada) {
        try {
            this.conteudo.setStrokingColor(Color.BLACK);
            this.conteudo.setLineWidth(espessura);
            this.conteudo.setLineDashPattern(tracejada ? new float[]{3f, 2f} : new float[0], 0);
            this.conteudo.moveTo(this.margemEsquerda + x, this.y);
            this.conteudo.lineTo(this.margemEsquerda + x, this.y - altura);
            this.conteudo.stroke();
            this.conteudo.setLineDashPattern(new float[0], 0);
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha texto girado em 90 graus, lido de baixo para cima, entre o cursor e a altura informada abaixo dele. O texto quebra
     * pela altura, e as linhas seguintes ficam a direita da primeira. Nao move o cursor.
     *
     * @param x deslocamento horizontal da primeira linha a partir da margem, em pontos
     * @param altura comprimento disponivel para cada linha, em pontos
     * @param texto texto a desenhar
     * @param tamanhoFonte tamanho da fonte, em pontos
     * @param alinhamento alinhamento de cada linha na altura; {@code ESQUERDA} comeca embaixo
     * @param negrito true para desenhar na fonte em negrito
     * @param cor cor do texto
     */
    void textoVertical(final float x, final float altura, final String texto, final float tamanhoFonte, final Alinhamento alinhamento, final boolean negrito,
                       final Color cor) {
        final PDFont fonteDoTexto = negrito ? this.negrito : this.fonte;
        final List<String> linhas = quebrar(fonteDoTexto, texto, altura, tamanhoFonte);
        try {
            for (int i = 0; i < linhas.size(); i++) {
                final float sobra = Math.max(0f, altura - larguraNaFonte(fonteDoTexto, linhas.get(i), tamanhoFonte));
                final float deslocamento = alinhamento == Alinhamento.DIREITA ? sobra : alinhamento == Alinhamento.CENTRO ? sobra / 2 : 0;
                this.conteudo.beginText();
                this.conteudo.setFont(fonteDoTexto, tamanhoFonte);
                this.conteudo.setNonStrokingColor(cor);
                this.conteudo.setTextMatrix(Matrix.getRotateInstance(Math.PI / 2,
                        this.margemEsquerda + x + tamanhoFonte + i * alturaLinha(tamanhoFonte), this.y - altura + deslocamento));
                this.conteudo.showText(linhas.get(i));
                this.conteudo.endText();
            }
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha um quadro com rotulo pequeno no topo e valor abaixo. O rotulo mais largo que a caixa e cortado; o valor primeiro
     * diminui de fonte, ate {@link #TAMANHO_MINIMO_VALOR}, e so e cortado se ainda assim nao couber.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura do quadro, em pontos
     * @param altura altura do quadro, em pontos
     * @param rotulo rotulo do quadro
     * @param valor valor do quadro
     * @param alinhamento alinhamento do valor
     */
    void caixa(final float x, final float largura, final float altura, final String rotulo, final String valor, final Alinhamento alinhamento) {
        caixa(x, largura, altura, rotulo, valor, alinhamento, TAMANHO_ROTULO);
    }

    /**
     * Como {@link #caixa(float, float, float, String, String, Alinhamento)}, com o rotulo no tamanho informado.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura do quadro, em pontos
     * @param altura altura do quadro, em pontos
     * @param rotulo rotulo do quadro
     * @param valor valor do quadro
     * @param alinhamento alinhamento do valor
     * @param tamanhoRotulo tamanho da fonte do rotulo, em pontos
     */
    void caixa(final float x, final float largura, final float altura, final String rotulo, final String valor, final Alinhamento alinhamento,
               final float tamanhoRotulo) {
        try {
            this.conteudo.setLineWidth(0.5f);
            this.conteudo.setStrokingColor(Color.BLACK);
            this.conteudo.addRect(this.margemEsquerda + x, this.y - altura, largura, altura);
            this.conteudo.stroke();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
        final float disponivel = largura - 4;
        // nas caixas baixas (paisagem) o rotulo sobe e o valor desce, para a cedilha e os acentos nao encostarem
        final boolean baixa = altura < ALTURA_CAIXA_BAIXA;
        final float baseDoValor = baixa ? altura - 1.7f : Math.min(15.5f, altura - 2.5f);
        escrever(this.fonte, tamanhoRotulo, Color.GRAY, this.margemEsquerda + x + 2, this.y - (baixa ? 5.4f : 6.5f), cortar(limpar(rotulo), tamanhoRotulo, disponivel));
        // diminuir a fonte antes de cortar evita perder digitos e casas decimais de valores grandes
        final String limpo = limpar(valor);
        float tamanhoValor = TAMANHO_VALOR;
        while (tamanhoValor > TAMANHO_MINIMO_VALOR && larguraNaFonte(this.fonte, limpo, tamanhoValor) > disponivel) {
            tamanhoValor -= 0.5f;
        }
        final String texto = cortar(limpo, tamanhoValor, disponivel);
        final float sobra = disponivel - larguraNaFonte(this.fonte, texto, tamanhoValor);
        final float deslocamento = alinhamento == Alinhamento.DIREITA ? sobra : alinhamento == Alinhamento.CENTRO ? sobra / 2 : 0;
        escrever(this.fonte, tamanhoValor, Color.BLACK, this.margemEsquerda + x + 2 + deslocamento, this.y - baseDoValor, texto);
    }

    /**
     * Remove caracteres do fim ate o texto caber na largura.
     */
    private String cortar(final String texto, final float tamanhoFonte, final float largura) {
        String cortado = texto;
        while (!cortado.isEmpty() && larguraNaFonte(this.fonte, cortado, tamanhoFonte) > largura) {
            cortado = cortado.substring(0, cortado.length() - 1);
        }
        return cortado;
    }

    /**
     * Escreve uma linha de texto na posicao informada.
     */
    private void escrever(final PDFont fonte, final float tamanho, final Color cor, final float x, final float yBase, final String texto) {
        if (texto.isEmpty()) {
            return;
        }
        try {
            this.conteudo.beginText();
            this.conteudo.setFont(fonte, tamanho);
            this.conteudo.setNonStrokingColor(cor);
            this.conteudo.newLineAtOffset(x, yBase);
            this.conteudo.showText(texto);
            this.conteudo.endText();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha um codigo de barras Code 128 a partir do cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura do codigo, em pontos
     * @param altura altura das barras, em pontos
     * @param texto conteudo codificado
     */
    public void codigoBarras128(final float x, final float largura, final float altura, final String texto) {
        final boolean[] bits = new Code128Writer().encode(texto);
        final float modulo = largura / bits.length;
        try {
            this.conteudo.setNonStrokingColor(Color.BLACK);
            int i = 0;
            while (i < bits.length) {
                if (!bits[i]) {
                    i++;
                    continue;
                }
                int fim = i;
                while (fim < bits.length && bits[fim]) {
                    fim++;
                }
                this.conteudo.addRect(this.margemEsquerda + x + i * modulo, this.y - altura, (fim - i) * modulo, altura);
                i = fim;
            }
            this.conteudo.fill();
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Desenha um QR Code quadrado a partir do cursor.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param tamanho lado do quadrado, em pontos
     * @param texto conteudo codificado
     * @throws IllegalArgumentException se o conteudo nao puder ser codificado
     */
    public void qrCode(final float x, final float tamanho, final String texto) {
        try {
            final Map<EncodeHintType, Object> parametros = new EnumMap<>(EncodeHintType.class);
            parametros.put(EncodeHintType.MARGIN, 0);
            // o ZXing usa o nivel L por padrao; o Manual de Padroes Tecnicos do DANFE NFC-e e QR Code (versao 5.1, item 4.5.2) exige o M
            parametros.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
            final BitMatrix matriz = new QRCodeWriter().encode(texto, BarcodeFormat.QR_CODE, 0, 0, parametros);
            final float modulo = tamanho / matriz.getWidth();
            this.conteudo.setNonStrokingColor(Color.BLACK);
            for (int linha = 0; linha < matriz.getHeight(); linha++) {
                for (int coluna = 0; coluna < matriz.getWidth(); coluna++) {
                    if (matriz.get(coluna, linha)) {
                        this.conteudo.addRect(this.margemEsquerda + x + coluna * modulo, this.y - (linha + 1) * modulo, modulo, modulo);
                    }
                }
            }
            this.conteudo.fill();
        } catch (final Exception e) {
            throw new IllegalArgumentException("N\u00e3o foi poss\u00edvel gerar o QR Code", e);
        }
    }

    /**
     * Desenha a imagem centralizada na caixa, mantendo a proporcao; imagem nula ou ilegivel e ignorada.
     *
     * @param x deslocamento horizontal a partir da margem, em pontos
     * @param largura largura da caixa, em pontos
     * @param altura altura da caixa, em pontos
     * @param imagem bytes da imagem, ou null
     */
    public void imagem(final float x, final float largura, final float altura, final byte[] imagem) {
        if (imagem == null) {
            return;
        }
        try {
            final PDImageXObject figura = PDImageXObject.createFromByteArray(this.documento, imagem, "logo");
            final float escala = Math.min(largura / figura.getWidth(), altura / figura.getHeight());
            final float w = figura.getWidth() * escala;
            final float h = figura.getHeight() * escala;
            this.conteudo.drawImage(figura, this.margemEsquerda + x + (largura - w) / 2, this.y - altura + (altura - h) / 2, w, h);
        } catch (final Exception e) {
            // logotipo invalido: o espaco fica em branco
        }
    }

    /**
     * Fecha a ultima pagina, escreve o total de folhas de {@link #folha(float, float, String, float)} e aplica a marca d'agua, se houver, em todas elas.
     */
    public void fechar() {
        try {
            this.conteudo.close();
            if (this.totalDeFolhas != null) {
                try (final PDFormContentStream fluxo = new PDFormContentStream(this.totalDeFolhas)) {
                    fluxo.beginText();
                    fluxo.setFont(this.fonte, this.tamanhoDoTotalDeFolhas);
                    fluxo.newLineAtOffset(0, 0);
                    fluxo.showText(String.valueOf(this.documento.getNumberOfPages()));
                    fluxo.endText();
                }
            }
            if (this.encolherUltimaPagina) {
                encolher(this.documento.getPage(this.documento.getNumberOfPages() - 1));
            }
            for (final PDPage pagina : this.documento.getPages()) {
                if (this.creditos != null) {
                    desenharRodape(pagina);
                }
                if (!this.marcasDagua.isEmpty()) {
                    desenharMarcaDagua(pagina);
                }
            }
        } catch (final IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /**
     * Corta a base da pagina logo abaixo do conteudo: o conteudo desce a distancia cortada, para continuar a margem de cima.
     */
    private void encolher(final PDPage pagina) throws IOException {
        final float corte = this.y - this.margem;
        if (corte <= 0) {
            return;
        }
        pagina.setMediaBox(new PDRectangle(this.pagina.getWidth(), this.pagina.getHeight() - corte));
        try (final PDPageContentStream antes = new PDPageContentStream(this.documento, pagina, PDPageContentStream.AppendMode.PREPEND, true, false)) {
            antes.saveGraphicsState();
            antes.transform(Matrix.getTranslateInstance(0, -corte));
        }
        try (final PDPageContentStream depois = new PDPageContentStream(this.documento, pagina, PDPageContentStream.AppendMode.APPEND, true, false)) {
            depois.restoreGraphicsState();
        }
    }

    /**
     * Escreve o rodape personalizado na base da pagina: um texto em cada ponta, cortado para nao se encontrarem.
     */
    private void desenharRodape(final PDPage pagina) throws IOException {
        final float metade = (larguraUtil() - 4) / 2;
        final String esquerda = cortar(limpar(this.creditos.getEsquerda()), TAMANHO_RODAPE, metade);
        final String direita = cortar(limpar(this.creditos.getDireita()), TAMANHO_RODAPE, metade);
        try (final PDPageContentStream fluxo = new PDPageContentStream(this.documento, pagina, PDPageContentStream.AppendMode.APPEND, true, true)) {
            fluxo.setNonStrokingColor(COR_RODAPE);
            escreverRodape(fluxo, this.margemEsquerda + 2, esquerda);
            escreverRodape(fluxo, this.pagina.getWidth() - this.margemDireita - 2 - larguraNaFonte(this.fonte, direita, TAMANHO_RODAPE), direita);
        }
    }

    private void escreverRodape(final PDPageContentStream fluxo, final float x, final String texto) throws IOException {
        if (texto.isEmpty()) {
            return;
        }
        fluxo.beginText();
        fluxo.setFont(this.fonte, TAMANHO_RODAPE);
        fluxo.newLineAtOffset(x, this.margem + 1);
        fluxo.showText(texto);
        fluxo.endText();
    }

    /**
     * Desenha a marca d'agua em diagonal, com transparencia, por cima do conteudo da pagina. As linhas ficam empilhadas
     * na perpendicular da diagonal, com o bloco centralizado na pagina.
     */
    private void desenharMarcaDagua(final PDPage pagina) throws IOException {
        final float tamanho = 56f;
        final double angulo = Math.toRadians(45);
        final float cosseno = (float) Math.cos(angulo);
        final float seno = (float) Math.sin(angulo);
        final PDExtendedGraphicsState transparencia = new PDExtendedGraphicsState();
        transparencia.setNonStrokingAlphaConstant(0.15f);
        try (final PDPageContentStream fluxo = new PDPageContentStream(this.documento, pagina, PDPageContentStream.AppendMode.APPEND, true, true)) {
            fluxo.setGraphicsStateParameters(transparencia);
            fluxo.setNonStrokingColor(Color.GRAY);
            for (int i = 0; i < this.marcasDagua.size(); i++) {
                final String texto = limpar(this.marcasDagua.get(i));
                final float largura = larguraNaFonte(this.negrito, texto, tamanho);
                final float deslocamento = ((this.marcasDagua.size() - 1) / 2f - i) * ESPACO_LINHA * tamanho;
                fluxo.beginText();
                fluxo.setFont(this.negrito, tamanho);
                fluxo.setTextMatrix(Matrix.getRotateInstance(angulo,
                        this.pagina.getWidth() / 2 - largura / 2 * cosseno - deslocamento * seno,
                        this.pagina.getHeight() / 2 - largura / 2 * seno + deslocamento * cosseno));
                fluxo.showText(texto);
                fluxo.endText();
            }
        }
    }
}
