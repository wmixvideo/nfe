package com.fincatto.documentofiscal.nfe400.danfe;

import org.apache.pdfbox.pdmodel.common.PDRectangle;

/**
 * Medidas do DANFE que dependem da orientacao da pagina, em pontos, dos modelos da NT 2026.010. As medidas iguais nas duas
 * orientacoes ficam nas classes que desenham cada bloco.
 *
 * @author Marcos Lombardi de Andrade
 */
final class DanfeLeiaute {

    /** Largura da faixa do canhoto, em pe na lateral direita da paisagem. */
    static final float LARGURA_CANHOTO = 55.5f;
    /** Espaco entre o corpo do DANFE e o canhoto, na paisagem. */
    static final float ESPACO_CANHOTO = 6.5f;

    static final DanfeLeiaute RETRATO = new DanfeLeiaute(false);
    static final DanfeLeiaute PAISAGEM = new DanfeLeiaute(true);

    final boolean paisagem;
    final PDRectangle pagina;
    final float margemDireita;
    final float espacoEntreBlocos;
    /** Altura dos quadros de destinatario, totais e transporte. */
    final float alturaQuadro;
    /** Altura dos quadros de natureza, inscricoes e regime. */
    final float alturaQuadroCabecalho;
    final float alturaCabecalho;
    final float alturaCodigoBarras;
    final float alturaChave;
    final float larguraEmitente;
    final float larguraDanfe;
    final float larguraInscricaoSt;
    final float larguraCrt;
    /** Posicoes dentro do quadro "DANFE", a partir do topo dele. */
    final float topoTipoOperacao;
    final float alturaTipoOperacao;
    final float topoTextoOperacao;
    final float topoNumero;
    final float topoFolha;
    /** Posicao da chave de acesso a partir do topo do quadro dela. */
    final float topoChave;
    final float alturaCabecalhoItens;
    /** Parte da largura util ocupada pelos dados adicionais quando ha QR Code. */
    final float parteDadosComQrCode;
    /** Privado para o array nao ser alterado de fora; veja {@link #colunasItens()}. */
    private final float[] colunasItens;

    private DanfeLeiaute(final boolean paisagem) {
        this.paisagem = paisagem;
        this.pagina = paisagem ? new PDRectangle(PDRectangle.A4.getHeight(), PDRectangle.A4.getWidth()) : PDRectangle.A4;
        this.margemDireita = paisagem ? DanfeCanvas.MARGEM + LARGURA_CANHOTO + ESPACO_CANHOTO : DanfeCanvas.MARGEM;
        this.espacoEntreBlocos = paisagem ? 0f : 5f;
        this.alturaQuadro = paisagem ? 14.3f : 17.5f;
        this.alturaQuadroCabecalho = paisagem ? 14.3f : 22f;
        this.alturaCabecalho = paisagem ? 58f : 66f;
        this.alturaCodigoBarras = paisagem ? 21f : 25f;
        this.alturaChave = paisagem ? 20f : 24f;
        this.larguraEmitente = paisagem ? 250f : 172f;
        this.larguraDanfe = paisagem ? 147f : 125f;
        this.larguraInscricaoSt = paisagem ? 242f : 198f;
        this.larguraCrt = paisagem ? 358f : 268f;
        this.topoTipoOperacao = paisagem ? 19f : 22.5f;
        this.alturaTipoOperacao = paisagem ? 13f : 16f;
        this.topoTextoOperacao = paisagem ? 39f : 44f;
        this.topoNumero = paisagem ? 44f : 50.5f;
        this.topoFolha = paisagem ? 50.5f : 58f;
        this.topoChave = paisagem ? 10.5f : 13.3f;
        this.alturaCabecalhoItens = paisagem ? 11f : 14f;
        this.parteDadosComQrCode = paisagem ? 0.851f : 0.783f;
        this.colunasItens = paisagem ? new float[]{237.4f, 48.8f, 55.7f, 56f, 49.2f, 77f, 90.6f} : new float[]{116.6f, 33.9f, 42f, 47.8f, 47.8f, 76.4f, 75.5f};
    }

    /**
     * @return copia das larguras das colunas dos itens, menos a ultima, que ocupa o que sobra
     */
    float[] colunasItens() {
        return this.colunasItens.clone();
    }

    /**
     * @param orientacao orientacao da pagina
     * @return medidas da orientacao
     */
    static DanfeLeiaute de(final DanfeOrientacao orientacao) {
        return orientacao == DanfeOrientacao.PAISAGEM ? PAISAGEM : RETRATO;
    }
}
