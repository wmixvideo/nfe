package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoEmitente;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoIdentificacao;

import java.awt.Color;
import java.util.Locale;

import static com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas.Alinhamento.CENTRO;
import static com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas.Alinhamento.ESQUERDA;

/**
 * Canhoto de recebimento do DANFE em paisagem: em pe na lateral direita, lido de baixo para cima, como no modelo horizontal da
 * NT 2026.010. Fica so na primeira folha.
 *
 * @author Marcos Lombardi de Andrade
 */
final class DanfeCanhotoPaisagem {

    private static final float ALTURA_QUADRO_NFE = 77f;
    private static final float LARGURA_RECEBEMOS = 28f;
    /** Parte da coluna da direita ocupada pela assinatura, em cima; o resto e da data de recebimento. */
    private static final float PARTE_ASSINATURA = 0.41f;
    private static final float TAMANHO_ROTULO = 5f;

    /**
     * Classe utilitaria, nao deve ser instanciada.
     */
    private DanfeCanhotoPaisagem() {
    }

    /**
     * Desenha o canhoto do cursor ate a margem de baixo; nao move o cursor.
     *
     * @param canvas area de desenho, com o cursor no topo da pagina
     * @param identificacao identificacao da nota
     * @param emitente emitente da nota
     */
    static void desenhar(final DanfeCanvas canvas, final NFNotaInfoIdentificacao identificacao, final NFNotaInfoEmitente emitente) {
        final float x = canvas.larguraUtil() + DanfeLeiaute.ESPACO_CANHOTO;
        final float altura = canvas.y() - DanfeCanvas.MARGEM;
        final float alturaSuperior = altura - ALTURA_QUADRO_NFE;
        canvas.linhaVertical(canvas.larguraUtil() + DanfeLeiaute.ESPACO_CANHOTO / 2, altura, 0.5f, true);
        recebemos(canvas, x, alturaSuperior, emitente);

        final float xColuna = x + LARGURA_RECEBEMOS;
        final float larguraColuna = DanfeLeiaute.LARGURA_CANHOTO - LARGURA_RECEBEMOS;
        final float alturaAssinatura = alturaSuperior * PARTE_ASSINATURA;
        rotulado(canvas, xColuna, larguraColuna, 0, alturaAssinatura, "IDENTIFICAÇÃO E ASSINATURA DO RECEBEDOR");
        rotulado(canvas, xColuna, larguraColuna, alturaAssinatura, alturaSuperior - alturaAssinatura, "DATA DE RECEBIMENTO");

        numero(canvas, x, alturaSuperior, identificacao);
    }

    /**
     * Desenha a declaracao de recebimento, diminuindo a fonte para caber em uma linha ou, ao menos, na largura da coluna.
     */
    private static void recebemos(final DanfeCanvas canvas, final float x, final float altura, final NFNotaInfoEmitente emitente) {
        final String razaoSocial = emitente.getRazaoSocial() == null ? "" : emitente.getRazaoSocial();
        final String texto = "RECEBEMOS DE " + razaoSocial.toUpperCase(Locale.forLanguageTag("pt-BR"))
                + " OS PRODUTOS/SERVIÇOS CONSTANTES DA NOTA FISCAL ELETRÔNICA INDICADA AO LADO";
        float tamanho = 7f;
        int linhas = canvas.quebrar(texto, altura - 4, tamanho, true).size();
        // como no modelo, tenta primeiro uma linha so, sem diminuir demais a fonte
        while (linhas > 1 && (tamanho > 6f || tamanho > 4f && linhas * canvas.alturaLinha(tamanho) > LARGURA_RECEBEMOS - 2)) {
            tamanho -= 0.5f;
            linhas = canvas.quebrar(texto, altura - 4, tamanho, true).size();
        }
        canvas.caixa(x, LARGURA_RECEBEMOS, altura, "", "", ESQUERDA);
        canvas.avancar(2);
        canvas.textoVertical(x + (LARGURA_RECEBEMOS - linhas * canvas.alturaLinha(tamanho)) / 2, altura - 4, texto, tamanho, CENTRO, true, Color.BLACK);
        canvas.avancar(-2);
    }

    /**
     * Desenha um quadro a ser preenchido pelo recebedor, com o rotulo em pe junto a borda esquerda.
     */
    private static void rotulado(final DanfeCanvas canvas, final float x, final float largura, final float topo, final float altura, final String rotulo) {
        canvas.avancar(topo);
        canvas.caixa(x, largura, altura, "", "", ESQUERDA);
        canvas.avancar(2);
        canvas.textoVertical(x + 2, altura - 4, rotulo, TAMANHO_ROTULO, ESQUERDA, false, Color.GRAY);
        canvas.avancar(-2 - topo);
    }

    /**
     * Desenha o quadro "NF-e", com numero e serie, na base do canhoto.
     */
    private static void numero(final DanfeCanvas canvas, final float x, final float topo, final NFNotaInfoIdentificacao identificacao) {
        final float inicio = x + (DanfeLeiaute.LARGURA_CANHOTO - canvas.alturaLinha(8f) - 2 * canvas.alturaLinha(5.5f)) / 2;
        canvas.avancar(topo);
        canvas.caixa(x, DanfeLeiaute.LARGURA_CANHOTO, ALTURA_QUADRO_NFE, "", "", ESQUERDA);
        canvas.textoVertical(inicio, ALTURA_QUADRO_NFE, "NF-e", 8f, CENTRO, true, Color.BLACK);
        canvas.textoVertical(inicio + canvas.alturaLinha(8f), ALTURA_QUADRO_NFE,
                DanfeFormatador.numeroNota(identificacao.getNumeroNota()) + "\nSÉRIE " + DanfeFormatador.serie(identificacao.getSerie()),
                5.5f, CENTRO, false, Color.BLACK);
        canvas.avancar(-topo);
    }
}
