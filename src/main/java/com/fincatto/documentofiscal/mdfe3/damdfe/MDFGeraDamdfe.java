package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.mdfe3.classes.MDFProtocoloInfo;
import com.fincatto.documentofiscal.mdfe3.classes.def.MDFModalidadeTransporte;
import com.fincatto.documentofiscal.mdfe3.classes.def.MDFTipoEmissao;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfo;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.regex.Pattern;

/**
 * Gera o DAMDFE (MDF-e modelo 58, modal rodoviario, A4 retrato) em PDF a partir do XML do mdfeProc, sem acessar a SEFAZ.
 * O leiaute segue o modelo de emissao normal do MOC MDF-e 3.00B, Anexo II, item 2.7.1.
 */
public class MDFGeraDamdfe {

    private static final String MENSAGEM_XML_NAO_INFORMADO = "XML do MDF-e não informado";
    private static final String MENSAGEM_XML_INVALIDO = "XML do MDF-e inválido";
    private static final String MENSAGEM_NAO_INFORMADO = "MDF-e não informado";
    private static final String MENSAGEM_SEM_DADOS = "MDF-e sem os dados do manifesto (identificação e emitente)";
    private static final String MENSAGEM_OUTRO_MODAL = "DAMDFE disponível só para o modal rodoviário";
    private static final String MENSAGEM_CONTINGENCIA = "DAMDFE em contingência não é suportado";
    private static final String MENSAGEM_SEM_PROTOCOLO = "MDF-e sem protocolo de autorização: não é possível gerar o DAMDFE";
    private static final String MENSAGEM_NAO_AUTORIZADO = "MDF-e não autorizado (cStat diferente de 100): não é possível gerar o DAMDFE";
    private static final String MENSAGEM_ERRO_GERAR_PDF = "Erro ao gerar o PDF do DAMDFE";

    private static final String STATUS_AUTORIZADO = "100";
    private static final Pattern TAG_EMISSAO_CONTINGENCIA = Pattern.compile("<(?:\\w+:)?tpEmis>\\s*2\\s*<");

    /**
     * Gera o DAMDFE em PDF a partir do XML do mdfeProc.
     *
     * @param xmlMdfe XML do mdfeProc (MDF-e com o protocolo de autorizacao)
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @return bytes do PDF
     * @throws IllegalArgumentException se o XML for invalido, de outro modal ou nao tiver o protocolo de autorizacao
     */
    public byte[] gerar(final String xmlMdfe, final byte[] logoImage) {
        return this.gerar(ler(xmlMdfe), logoImage);
    }

    /**
     * Gera o DAMDFE em PDF a partir do MDF-e processado (com o protocolo de autorizacao).
     *
     * @param mdfe MDF-e processado
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @return bytes do PDF
     * @throws IllegalArgumentException se o MDF-e for nulo, incompleto, de outro modal ou nao tiver o protocolo de autorizacao
     */
    public byte[] gerar(final MDFProcessado mdfe, final byte[] logoImage) {
        validar(mdfe);
        try {
            // o total de folhas so e conhecido depois de desenhar: se passar de uma, desenha de novo com o total certo
            final Pdf pdf = renderizar(mdfe, logoImage, 1);
            return pdf.folhas == 1 ? pdf.bytes : renderizar(mdfe, logoImage, pdf.folhas).bytes;
        } catch (final IOException e) {
            throw new IllegalStateException(MENSAGEM_ERRO_GERAR_PDF, e);
        }
    }

    private static Pdf renderizar(final MDFProcessado mdfe, final byte[] logo, final int totalDeFolhas) throws IOException {
        try (final PDDocument documento = new PDDocument(); final ByteArrayOutputStream saida = new ByteArrayOutputStream()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            DamdfeCabecalho.desenhar(canvas, mdfe, logo, totalDeFolhas);
            canvas.cabecalhoDasFolhasSeguintes(() -> DamdfeCabecalho.desenhar(canvas, mdfe, logo, totalDeFolhas));
            DamdfeRodoviario.desenhar(canvas, mdfe.getMdfe().getInfo());
            canvas.fechar();
            documento.save(saida);
            return new Pdf(saida.toByteArray(), canvas.paginas());
        }
    }

    /**
     * PDF gerado e o numero de folhas.
     */
    private static final class Pdf {
        private final byte[] bytes;
        private final int folhas;

        private Pdf(final byte[] bytes, final int folhas) {
            this.bytes = bytes;
            this.folhas = folhas;
        }
    }

    private static MDFProcessado ler(final String xmlMdfe) {
        if (xmlMdfe == null || xmlMdfe.trim().isEmpty()) {
            throw new IllegalArgumentException(MENSAGEM_XML_NAO_INFORMADO);
        }
        try {
            // modo nao estrito: outro modal e tags que o modelo nao mapeia nao podem virar "XML invalido"
            return new DFPersister(false).read(MDFProcessado.class, xmlMdfe);
        } catch (final Exception e) {
            if (xmlMdfe.contains("infMDFe") && !xmlMdfe.contains("protMDFe")) {
                throw new IllegalArgumentException(TAG_EMISSAO_CONTINGENCIA.matcher(xmlMdfe).find() ? MENSAGEM_CONTINGENCIA : MENSAGEM_SEM_PROTOCOLO, e);
            }
            throw new IllegalArgumentException(MENSAGEM_XML_INVALIDO, e);
        }
    }

    private static void validar(final MDFProcessado mdfe) {
        if (mdfe == null) {
            throw new IllegalArgumentException(MENSAGEM_NAO_INFORMADO);
        }
        final MDFInfo info = mdfe.getMdfe() == null ? null : mdfe.getMdfe().getInfo();
        if (info == null || info.getIdentificacao() == null || info.getEmitente() == null) {
            throw new IllegalArgumentException(MENSAGEM_SEM_DADOS);
        }
        if (info.getIdentificacao().getModalidadeFrete() != MDFModalidadeTransporte.RODOVIARIO || info.getMdfInfoModal() == null
                || info.getMdfInfoModal().getRodoviario() == null) {
            throw new IllegalArgumentException(MENSAGEM_OUTRO_MODAL);
        }
        final MDFProtocoloInfo protocolo = mdfe.getProtocolo() == null ? null : mdfe.getProtocolo().getProtocoloInfo();
        if (protocolo == null) {
            final boolean contingencia = info.getIdentificacao().getTipoEmissao() == MDFTipoEmissao.CONTINGENCIA;
            throw new IllegalArgumentException(contingencia ? MENSAGEM_CONTINGENCIA : MENSAGEM_SEM_PROTOCOLO);
        }
        if (!STATUS_AUTORIZADO.equals(protocolo.getStatus())) {
            throw new IllegalArgumentException(MENSAGEM_NAO_AUTORIZADO);
        }
    }
}
