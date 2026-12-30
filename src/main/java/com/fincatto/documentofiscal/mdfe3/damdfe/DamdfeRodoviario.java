package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfo;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoEmitente;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoInformacoesAdicionais;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviario;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioANTT;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioPedagioDisp;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioVeiculoCondutor;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioVeiculoProp;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioVeiculoReboque;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas.Alinhamento;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeFormatador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Corpo do DAMDFE do modal rodoviario: veiculos e vale-pedagio na coluna da esquerda, condutores na da direita e, embaixo, as observacoes.
 */
final class DamdfeRodoviario {

    private static final float ALTURA_TITULO = 18f;
    private static final float ALTURA_ROTULOS = 15f;
    private static final float ESPACO_ENTRE_LINHAS = 6f;
    private static final float ESPACO_ENTRE_BLOCOS = 12f;

    private DamdfeRodoviario() {
    }

    /**
     * Desenha o corpo a partir do cursor, continuando em novas folhas quando preciso.
     *
     * @param canvas folha
     * @param info dados do MDF-e ja validado
     */
    static void desenhar(final DanfeCanvas canvas, final MDFInfo info) {
        final MDFInfoModalRodoviario rodoviario = info.getMdfInfoModal().getRodoviario();
        final float topo = canvas.y();
        final int folha = canvas.paginas();

        // no maximo 10 condutores e 4 veiculos (XSD): os dois blocos sempre cabem na primeira folha
        condutores(canvas).desenhar(linhasDosCondutores(rodoviario));
        final float fimDosCondutores = canvas.y();
        canvas.avancar(canvas.y() - topo);
        veiculos(canvas).desenhar(linhasDosVeiculos(rodoviario));
        canvas.avancar(ESPACO_ENTRE_BLOCOS);
        valePedagio(canvas).desenhar(linhasDoValePedagio(rodoviario.getMdfInfoModalRodoviarioANTT(), info.getEmitente()));

        // as observacoes ocupam a largura toda: comecam abaixo da coluna mais comprida
        if (canvas.paginas() == folha && fimDosCondutores < canvas.y()) {
            canvas.avancar(canvas.y() - fimDosCondutores);
        }
        canvas.avancar(ESPACO_ENTRE_BLOCOS);
        observacoes(canvas, info.getInformacoesAdicionais());
    }

    private static Tabela veiculos(final DanfeCanvas canvas) {
        return new Tabela(canvas, "Veículo", new String[]{"Placa", "RNTRC"}, new float[]{0, 100, DamdfeCabecalho.LARGURA_ESQUERDA}, 10, true);
    }

    private static Tabela condutores(final DanfeCanvas canvas) {
        final float inicio = DamdfeCabecalho.INICIO_DIREITA;
        return new Tabela(canvas, "Condutor", new String[]{"CPF", "Nome"}, new float[]{inicio, inicio + 90, canvas.larguraUtil()}, 10, true);
    }

    private static Tabela valePedagio(final DanfeCanvas canvas) {
        return new Tabela(canvas, "Vale Pedágio", new String[]{"Responsável CNPJ", "Fornecedor CNPJ", "N° Comprovante"},
                new float[]{0, 84, 166, DamdfeCabecalho.LARGURA_ESQUERDA}, 8, false);
    }

    private static List<String[]> linhasDosVeiculos(final MDFInfoModalRodoviario rodoviario) {
        final MDFInfoModalRodoviarioANTT antt = rodoviario.getMdfInfoModalRodoviarioANTT();
        final String rntrcDoEmitente = antt == null ? null : antt.getRntrc();
        final List<String[]> linhas = new ArrayList<>();
        if (rodoviario.getVeiculoTracao() != null) {
            linhas.add(new String[]{rodoviario.getVeiculoTracao().getPlaca(), rntrc(rodoviario.getVeiculoTracao().getProprietario(), rntrcDoEmitente)});
        }
        for (final MDFInfoModalRodoviarioVeiculoReboque reboque : lista(rodoviario.getVeiculoReboques())) {
            linhas.add(new String[]{reboque.getPlaca(), rntrc(reboque.getProprietario(), rntrcDoEmitente)});
        }
        return linhas;
    }

    /** O XML so traz o proprietario quando ele nao e o emitente do MDF-e. */
    private static String rntrc(final MDFInfoModalRodoviarioVeiculoProp proprietario, final String rntrcDoEmitente) {
        return proprietario == null ? rntrcDoEmitente : proprietario.getRegistroNacionalTransportes();
    }

    private static List<String[]> linhasDosCondutores(final MDFInfoModalRodoviario rodoviario) {
        final List<String[]> linhas = new ArrayList<>();
        if (rodoviario.getVeiculoTracao() != null) {
            for (final MDFInfoModalRodoviarioVeiculoCondutor condutor : lista(rodoviario.getVeiculoTracao().getCondutor())) {
                linhas.add(new String[]{DanfeFormatador.cnpjOuCpf(condutor.getCpf()), condutor.getNomeCondutor()});
            }
        }
        return linhas;
    }

    private static List<String[]> linhasDoValePedagio(final MDFInfoModalRodoviarioANTT antt, final MDFInfoEmitente emitente) {
        // o XSD so pede o responsavel quando ele nao e o emitente do MDF-e
        final String documentoDoEmitente = emitente.getCnpj() != null ? emitente.getCnpj() : emitente.getCpf();
        final List<String[]> linhas = new ArrayList<>();
        if (antt != null && antt.getValePedagio() != null) {
            for (final MDFInfoModalRodoviarioPedagioDisp comprovante : lista(antt.getValePedagio().getDispositivos())) {
                final String responsavel = comprovante.getCnpjPagadora() != null ? comprovante.getCnpjPagadora() : comprovante.getCpfPagadora();
                linhas.add(new String[]{DanfeFormatador.cnpjOuCpf(responsavel != null ? responsavel : documentoDoEmitente), DanfeFormatador.cnpjOuCpf(comprovante.getCnpjFornecedora()),
                        comprovante.getNumeroComprovante()});
            }
        }
        return linhas;
    }

    private static void observacoes(final DanfeCanvas canvas, final MDFInfoInformacoesAdicionais adicionais) {
        canvas.garantir(16 + canvas.alturaLinha(8));
        canvas.texto(0, canvas.larguraUtil(), "Observações", 8, Alinhamento.ESQUERDA, true);
        canvas.avancar(11);
        canvas.linhaHorizontal(0, canvas.larguraUtil(), 0.8f, false);
        canvas.avancar(5);
        if (adicionais != null) {
            final String texto = Stream.of(adicionais.getInformacoesAdicionaisInteresseFisco(), adicionais.getInformacoesComplementaresInteresseContribuinte())
                    .filter(Objects::nonNull).collect(Collectors.joining("\n"));
            canvas.textoPaginado(0, canvas.larguraUtil(), texto, 8, Alinhamento.ESQUERDA, false);
        }
    }

    private static <T> List<T> lista(final List<T> itens) {
        return itens == null ? Collections.<T>emptyList() : itens;
    }

    /**
     * Bloco com titulo, rotulos das colunas e linhas separadas por tracejado; ao mudar de folha, repete o titulo e os rotulos.
     */
    private static final class Tabela {
        private final DanfeCanvas canvas;
        private final String titulo;
        private final String[] rotulos;
        /** Inicio de cada coluna e, por ultimo, o fim da tabela. */
        private final float[] colunas;
        private final float tamanhoFonte;
        private final boolean negrito;

        private Tabela(final DanfeCanvas canvas, final String titulo, final String[] rotulos, final float[] colunas, final float tamanhoFonte, final boolean negrito) {
            this.canvas = canvas;
            this.titulo = titulo;
            this.rotulos = rotulos;
            this.colunas = colunas;
            this.tamanhoFonte = tamanhoFonte;
            this.negrito = negrito;
        }

        private void desenhar(final List<String[]> linhas) {
            final float alturaLinha = 2 * this.canvas.alturaLinha(this.tamanhoFonte);
            this.canvas.garantir(ALTURA_TITULO + ALTURA_ROTULOS + alturaLinha);
            topo();
            for (int i = 0; i < linhas.size(); i++) {
                if (this.canvas.restante() < alturaLinha) {
                    this.canvas.novaPagina();
                    topo();
                } else if (i > 0) {
                    this.canvas.linhaHorizontal(this.colunas[0], this.colunas[this.colunas.length - 1] - this.colunas[0], 0.4f, true);
                    this.canvas.avancar(ESPACO_ENTRE_LINHAS / 2);
                }
                linha(linhas.get(i));
            }
        }

        private void topo() {
            final float largura = this.colunas[this.colunas.length - 1] - this.colunas[0];
            this.canvas.texto(this.colunas[0], largura, this.titulo, 12, Alinhamento.ESQUERDA, true);
            this.canvas.avancar(ALTURA_TITULO);
            for (int i = 0; i < this.rotulos.length; i++) {
                this.canvas.texto(this.colunas[i], this.colunas[i + 1] - this.colunas[i], this.rotulos[i], 8, Alinhamento.ESQUERDA, !this.negrito);
            }
            this.canvas.avancar(ALTURA_ROTULOS - 4);
            this.canvas.linhaHorizontal(this.colunas[0], largura, 0.8f, false);
            this.canvas.avancar(4);
        }

        private void linha(final String[] valores) {
            float altura = 0;
            for (int i = 0; i < valores.length; i++) {
                final String valor = valores[i] == null ? "" : valores[i];
                altura = Math.max(altura, DamdfeCabecalho.ajustado(this.canvas, this.colunas[i], this.colunas[i + 1] - this.colunas[i] - 2, valor, this.tamanhoFonte, this.negrito));
            }
            this.canvas.avancar(altura + ESPACO_ENTRE_LINHAS / 2);
        }
    }
}
