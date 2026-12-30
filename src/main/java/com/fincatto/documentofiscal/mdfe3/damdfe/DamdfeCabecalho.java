package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.mdfe3.classes.MDFProtocoloInfo;
import com.fincatto.documentofiscal.mdfe3.classes.def.MDFUnidadeMedidaPesoBrutoCarga;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfo;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoEmitente;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoEmitenteEndereco;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoIdentificacao;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioANTT;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoTotal;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas.Alinhamento;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeFormatador;

import java.awt.Color;

/**
 * Topo do DAMDFE, repetido em todas as folhas: emitente, QR Code, identificacao, totais, codigo de barras, chave e protocolo.
 * As posicoes sao em pontos, a partir do topo da folha.
 */
final class DamdfeCabecalho {

    /** Largura da coluna da esquerda. */
    static final float LARGURA_ESQUERDA = 250f;
    /** Inicio da coluna da direita, que vai ate a margem. */
    static final float INICIO_DIREITA = 270f;

    private static final float ALTURA = 252f;
    private static final float ALTURA_QUADRO = 29f;
    private static final float ALTURA_ENDERECO = 22f;
    private static final float LARGURA_LOGOTIPO = 72f;
    private static final float INICIO_EMITENTE = 80f;
    private static final float TAMANHO_MINIMO = 5f;
    private static final Color COR_QUADRO = new Color(235, 235, 235);

    /** Conteudo de 22 mm; com a margem segura de 3 mm da os 25 mm minimos do manual (item 2.6.2). */
    private static final float TAMANHO_QR_CODE = 22 * DanfeCanvas.MM;
    private static final float MARGEM_QR_CODE = 1.5f * DanfeCanvas.MM;
    /** Area de 9 cm com 297 modulos, sendo 10 de margem clara de cada lado; barras com 1,5 cm, o minimo do manual (item 2.2). */
    private static final float MODULO_BARRAS = 90 * DanfeCanvas.MM / 297;
    private static final float ALTURA_BARRAS = 15 * DanfeCanvas.MM;

    private static final String URL_CONSULTA = "https://dfe-portal.svrs.rs.gov.br/MDFe/consulta";
    private static final String AVISO_HOMOLOGACAO = "EMITIDO EM AMBIENTE DE HOMOLOGAÇÃO – SEM VALOR FISCAL";

    private DamdfeCabecalho() {
    }

    /**
     * Desenha o topo a partir do cursor e deixa o cursor logo abaixo dele.
     *
     * @param canvas folha
     * @param mdfe MDF-e ja validado
     * @param logo imagem do logotipo, ou null
     * @param totalDeFolhas total de folhas do documento
     */
    static void desenhar(final DanfeCanvas canvas, final MDFProcessado mdfe, final byte[] logo, final int totalDeFolhas) {
        final float topo = canvas.y();
        final MDFInfo info = mdfe.getMdfe().getInfo();
        if (info.getIdentificacao().getAmbiente() == DFAmbiente.HOMOLOGACAO) {
            // primeiro desenho da folha, para ficar atras do conteudo; complementa o aviso obrigatorio da area do protocolo
            canvas.textoDiagonal("SEM VALOR FISCAL", 46);
        }
        emitente(canvas, topo, info, logo);
        if (mdfe.getMdfe().getMdfInfoSuplementar() != null) {
            posicionar(canvas, topo, MARGEM_QR_CODE);
            canvas.qrCode(canvas.larguraUtil() - MARGEM_QR_CODE - TAMANHO_QR_CODE, TAMANHO_QR_CODE, mdfe.getMdfe().getMdfInfoSuplementar().getQrCodMDFe());
        }
        identificacao(canvas, topo, info.getIdentificacao(), totalDeFolhas);
        totais(canvas, topo, info.getInfoTotal());
        chave(canvas, topo, info.getChaveAcesso());
        protocolo(canvas, topo, mdfe.getProtocolo().getProtocoloInfo(), info.getIdentificacao().getAmbiente());
        posicionar(canvas, topo, ALTURA);
    }

    /**
     * Escreve o texto a partir do cursor, diminuindo a fonte ate caber em uma linha; no tamanho minimo, quebra em mais linhas.
     *
     * @return altura ocupada, em pontos
     */
    static float ajustado(final DanfeCanvas canvas, final float x, final float largura, final String texto, final float tamanhoMaximo, final boolean negrito) {
        float tamanho = tamanhoMaximo;
        while (tamanho > TAMANHO_MINIMO && canvas.quebrar(texto, largura, tamanho, negrito).size() > 1) {
            tamanho -= 0.5f;
        }
        return canvas.texto(x, largura, texto, tamanho, Alinhamento.ESQUERDA, negrito);
    }

    private static void emitente(final DanfeCanvas canvas, final float topo, final MDFInfo info, final byte[] logo) {
        final MDFInfoEmitente emitente = info.getEmitente();
        final float largura = canvas.larguraUtil() - INICIO_EMITENTE - 25 * DanfeCanvas.MM - 4;
        posicionar(canvas, topo, 0);
        canvas.imagem(0, LARGURA_LOGOTIPO, 46, logo);
        ajustado(canvas, INICIO_EMITENTE, largura, emitente.getRazaoSocial(), 11, true);

        final String endereco = endereco(emitente.getEndereco());
        float tamanho = 8;
        while (tamanho > TAMANHO_MINIMO && canvas.quebrar(endereco, largura, tamanho, false).size() * canvas.alturaLinha(tamanho) > ALTURA_ENDERECO) {
            tamanho -= 0.5f;
        }
        posicionar(canvas, topo, 14);
        canvas.texto(INICIO_EMITENTE, largura, endereco, tamanho, Alinhamento.ESQUERDA, false);

        final MDFInfoModalRodoviarioANTT antt = info.getMdfInfoModal().getRodoviario().getMdfInfoModalRodoviarioANTT();
        final StringBuilder documentos = new StringBuilder(emitente.getCnpj() != null
                ? "CNPJ: " + DanfeFormatador.cnpjOuCpf(emitente.getCnpj()) : "CPF: " + DanfeFormatador.cnpjOuCpf(emitente.getCpf()));
        if (emitente.getInscricaoEstadual() != null) {
            documentos.append("   IE: ").append(emitente.getInscricaoEstadual());
        }
        if (antt != null && antt.getRntrc() != null) {
            documentos.append("   RNTRC: ").append(antt.getRntrc());
        }
        posicionar(canvas, topo, 37);
        ajustado(canvas, INICIO_EMITENTE, largura, documentos.toString(), 8, true);
    }

    private static String endereco(final MDFInfoEmitenteEndereco endereco) {
        if (endereco == null) {
            return "";
        }
        final StringBuilder texto = new StringBuilder(endereco.getLogradouro()).append(", ").append(endereco.getNumero());
        if (endereco.getComplemento() != null) {
            texto.append(", ").append(endereco.getComplemento());
        }
        texto.append(" - ").append(endereco.getBairro()).append('\n').append(endereco.getDescricaoMunicipio()).append(" - ").append(endereco.getSiglaUF());
        if (endereco.getCep() != null) {
            texto.append("   CEP ").append(DanfeFormatador.cep(endereco.getCep()));
        }
        return texto.toString();
    }

    private static void identificacao(final DanfeCanvas canvas, final float topo, final MDFInfoIdentificacao identificacao, final int totalDeFolhas) {
        posicionar(canvas, topo, 58);
        canvas.texto(0, 450, "DAMDFE - Documento Auxiliar de Manifesto Eletrônico de Documentos Fiscais", 10, Alinhamento.ESQUERDA, true);
        posicionar(canvas, topo, 76);
        quadro(canvas, 0, 48, "Modelo", MDFInfoIdentificacao.MOD.getCodigo());
        quadro(canvas, 51, 40, "Série", String.valueOf(identificacao.getSerie()));
        quadro(canvas, 94, 62, "Número", String.valueOf(identificacao.getNumero()));
        quadro(canvas, 159, 44, "FL", canvas.paginas() + "/" + totalDeFolhas);
        quadro(canvas, 206, 118, "Data e hora de Emissão", DanfeFormatador.dataHora(identificacao.getDataEmissao()));
        quadro(canvas, 327, 58, "UF Carreg.", identificacao.getUnidadeFederativaInicio());
        quadro(canvas, 388, 60, "UF Descarreg.", identificacao.getUnidadeFederativaFim());
    }

    private static void totais(final DanfeCanvas canvas, final float topo, final MDFInfoTotal total) {
        posicionar(canvas, topo, 122);
        canvas.texto(0, LARGURA_ESQUERDA, "Modelo Rodoviário de Carga", 12, Alinhamento.ESQUERDA, true);
        if (total == null) {
            return;
        }
        final String unidade = total.getUnidadeMedidaPesoBrutoCarga() == MDFUnidadeMedidaPesoBrutoCarga.TON ? "Ton" : "Kg";
        posicionar(canvas, topo, 142);
        quadro(canvas, 0, 70, "Qtd. CTe", total.getQtdeCTe() == null ? "0" : total.getQtdeCTe());
        quadro(canvas, 73, 70, "Qtd. NFe", total.getQtdeNFe() == null ? "0" : total.getQtdeNFe());
        quadro(canvas, 146, 104, "Peso total (" + unidade + ")", DanfeFormatador.valor(total.getPesoCarga(), 2));
    }

    private static void chave(final DanfeCanvas canvas, final float topo, final String chave) {
        final float largura = canvas.larguraUtil() - INICIO_DIREITA;
        posicionar(canvas, topo, 125);
        canvas.texto(INICIO_DIREITA, largura, "CONTROLE DO FISCO", 7, Alinhamento.ESQUERDA, false);
        posicionar(canvas, topo, 142);
        canvas.codigoBarras128(INICIO_DIREITA + 10 * MODULO_BARRAS, 277 * MODULO_BARRAS, ALTURA_BARRAS, chave);
        posicionar(canvas, topo, 191);
        canvas.texto(INICIO_DIREITA, largura, "Chave de Acesso", 8, Alinhamento.ESQUERDA, true);
        posicionar(canvas, topo, 202);
        ajustado(canvas, INICIO_DIREITA, largura, DanfeFormatador.chaveAcesso(chave), 8.5f, false);
        posicionar(canvas, topo, 215);
        canvas.texto(INICIO_DIREITA, largura, "Consulte em " + URL_CONSULTA, 8, Alinhamento.ESQUERDA, false);
    }

    private static void protocolo(final DanfeCanvas canvas, final float topo, final MDFProtocoloInfo protocolo, final DFAmbiente ambiente) {
        posicionar(canvas, topo, 191);
        canvas.texto(0, LARGURA_ESQUERDA, "Protocolo de autorização", 8, Alinhamento.ESQUERDA, true);
        posicionar(canvas, topo, 202);
        canvas.texto(0, LARGURA_ESQUERDA, protocolo.getNumeroProtocolo() + " - " + DanfeFormatador.data(protocolo.getDataRecebimento())
                + " às " + DanfeFormatador.hora(protocolo.getDataRecebimento()), 9, Alinhamento.ESQUERDA, false);
        if (ambiente == DFAmbiente.HOMOLOGACAO) {
            posicionar(canvas, topo, 217);
            canvas.texto(0, LARGURA_ESQUERDA, AVISO_HOMOLOGACAO, 8.5f, Alinhamento.CENTRO, true);
        }
    }

    /** Quadro com fundo, rotulo em cima e valor em negrito embaixo; nao move o cursor. */
    private static void quadro(final DanfeCanvas canvas, final float x, final float largura, final String rotulo, final String valor) {
        final float topo = canvas.y();
        canvas.fundo(x, largura, ALTURA_QUADRO, COR_QUADRO);
        posicionar(canvas, topo, 4);
        canvas.texto(x + 4, largura - 6, rotulo, 7, Alinhamento.ESQUERDA, false);
        posicionar(canvas, topo, 15);
        ajustado(canvas, x + 4, largura - 6, valor, 9.5f, true);
        posicionar(canvas, topo, 0);
    }

    private static void posicionar(final DanfeCanvas canvas, final float topo, final float distancia) {
        canvas.avancar(canvas.y() - topo + distancia);
    }
}
