package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.nfe400.classes.NFProtocoloInfo;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoImpressao;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaProcessada;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.apache.pdfbox.pdmodel.PDDocument;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Gera o DANFE (NF-e modelo 55, A4 retrato ou paisagem) em PDF a partir do XML do nfeProc.
 * Os leiautes seguem os modelos vertical e horizontal da NT 2026.010 (DANFE Reforma Tributaria). A orientacao vem do tpImp
 * do XML (2 e paisagem; os demais, retrato), a menos que seja informada no construtor.
 *
 * @author Marcos Lombardi de Andrade
 */
public class NFGeraDanfe {

    private static final String MENSAGEM_SEM_PROTOCOLO = "XML sem protocolo de autoriza\u00e7\u00e3o: n\u00e3o \u00e9 poss\u00edvel gerar o DANFE";
    private static final String MENSAGEM_NAO_AUTORIZADA = "NF-e sem protocolo de autorização válido (cStat diferente de 100, 120 ou 150): não é possível gerar o DANFE";
    /** cStat que indicam NF-e autorizada: 100 (autorizado o uso), 120 e 150 (autorizado fora do prazo). */
    static final Set<String> STATUS_AUTORIZADOS = new HashSet<>(Arrays.asList("100", "120", "150"));
    private static final String MENSAGEM_NAO_E_NFE = "O XML n\u00e3o \u00e9 de uma NF-e (modelo 55): para NFC-e use NFGeraDanfeNfce";
    private static final String MENSAGEM_NOTA_NAO_INFORMADA = "Nota processada n\u00e3o informada";
    private static final String MENSAGEM_NOTA_SEM_DADOS = "Nota processada sem os dados da NF-e (identifica\u00e7\u00e3o e emitente)";
    private static final String MENSAGEM_ERRO_GERAR_PDF = "Erro ao gerar o PDF do DANFE";
    private static final String MENSAGEM_XML_NAO_INFORMADO = "XML da NF-e n\u00e3o informado";
    private static final String MENSAGEM_XML_INVALIDO = "XML da NF-e inv\u00e1lido";

    private final DanfeOrientacao orientacao;

    /**
     * Gera o DANFE na orientacao indicada no tpImp de cada XML.
     */
    public NFGeraDanfe() {
        this(null);
    }

    /**
     * @param orientacao orientacao de todos os DANFE gerados, qualquer que seja o tpImp; se nula, segue o tpImp de cada XML
     */
    public NFGeraDanfe(final DanfeOrientacao orientacao) {
        this.orientacao = orientacao;
    }

    /**
     * Gera o DANFE em PDF a partir do XML do nfeProc.
     *
     * @param xmlNfe XML do nfeProc (NF-e com o protocolo de autorizacao)
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @return bytes do PDF
     * @throws IllegalArgumentException se o XML for invalido ou nao tiver o protocolo de autorizacao
     */
    public byte[] gerar(final String xmlNfe, final byte[] logoImage) {
        return this.gerar(ler(xmlNfe), logoImage, null);
    }

    /**
     * Gera o DANFE em PDF a partir do XML do nfeProc, com rodape personalizado em todas as paginas.
     *
     * @param xmlNfe XML do nfeProc (NF-e com o protocolo de autorizacao)
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @param creditos creditos (textos do rodape); se nulo, o DANFE sai sem rodape personalizado
     * @return bytes do PDF
     * @throws IllegalArgumentException se o XML for invalido ou nao tiver o protocolo de autorizacao
     */
    public byte[] gerar(final String xmlNfe, final byte[] logoImage, final DanfeCreditos creditos) {
        return this.gerar(ler(xmlNfe), logoImage, creditos);
    }

    /**
     * Gera o DANFE em PDF a partir da nota processada (NF-e com o protocolo de autorizacao).
     *
     * @param nota nota processada
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @return bytes do PDF
     * @throws IllegalArgumentException se a nota for nula, estiver sem os dados da NF-e ou sem o protocolo de autorizacao
     */
    public byte[] gerar(final NFNotaProcessada nota, final byte[] logoImage) {
        return this.gerar(nota, logoImage, null);
    }

    /**
     * Gera o DANFE em PDF a partir da nota processada, com rodape personalizado em todas as paginas.
     *
     * @param nota nota processada
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @param creditos creditos (textos do rodape); se nulo, o DANFE sai sem rodape personalizado
     * @return bytes do PDF
     * @throws IllegalArgumentException se a nota for nula, estiver sem os dados da NF-e ou sem o protocolo de autorizacao
     */
    public byte[] gerar(final NFNotaProcessada nota, final byte[] logoImage, final DanfeCreditos creditos) {
        validar(nota);
        final byte[] logo = logoValido(logoImage);
        return renderizar(nota, logo, creditos, false);
    }

    /**
     * Gera o DANFE de uma NF-e cancelada, com a marca d'agua "CANCELADA" em todas as paginas.
     *
     * @param xmlNfe XML do nfeProc (NF-e com o protocolo de autorizacao)
     * @param xmlEventoCancelamento XML do procEventoNFe do cancelamento dessa NF-e
     * @param logoImage imagem do logotipo do emitente; se nula ou invalida o espaco do logotipo fica em branco
     * @param creditos creditos (textos do rodape); se nulo, o DANFE sai sem rodape personalizado
     * @return bytes do PDF
     * @throws IllegalArgumentException se o XML da NF-e for recusado como em {@link #gerar(String, byte[])} ou o evento nao
     * comprovar o cancelamento dessa NF-e
     */
    public byte[] gerarCancelada(final String xmlNfe, final String xmlEventoCancelamento, final byte[] logoImage, final DanfeCreditos creditos) {
        final NFNotaProcessada nota = ler(xmlNfe);
        validar(nota);
        DanfeCancelamento.validar(xmlEventoCancelamento, nota.getNota().getInfo().getChaveAcesso(), DanfeCancelamento.CANCELAMENTO);
        return renderizar(nota, logoValido(logoImage), creditos, true);
    }

    /**
     * Exige os dados minimos para desenhar o DANFE.
     *
     * @param nota nota processada
     * @throws IllegalArgumentException se a nota for nula, estiver sem os dados da NF-e ou sem o protocolo de autorizacao
     */
    private static void validar(final NFNotaProcessada nota) {
        if (nota == null) {
            throw new IllegalArgumentException(MENSAGEM_NOTA_NAO_INFORMADA);
        }
        if (nota.getProtocolo() == null) {
            throw new IllegalArgumentException(MENSAGEM_SEM_PROTOCOLO);
        }
        final NFProtocoloInfo protocoloInfo = nota.getProtocolo().getProtocoloInfo();
        if (protocoloInfo == null || !STATUS_AUTORIZADOS.contains(protocoloInfo.getStatus())) {
            throw new IllegalArgumentException(MENSAGEM_NAO_AUTORIZADA);
        }
        if (nota.getNota() == null || nota.getNota().getInfo() == null || nota.getNota().getInfo().getIdentificacao() == null
                || nota.getNota().getInfo().getEmitente() == null) {
            throw new IllegalArgumentException(MENSAGEM_NOTA_SEM_DADOS);
        }
        if (nota.getNota().getInfo().getIdentificacao().getModelo() != DFModelo.NFE) {
            throw new IllegalArgumentException(MENSAGEM_NAO_E_NFE);
        }
    }

    /**
     * Desenha o documento completo.
     *
     * @param nota nota processada
     * @param logo logotipo ja validado, ou null
     * @param creditos rodape personalizado, ou null
     * @param cancelada true para aplicar a marca d'agua "CANCELADA"
     * @return bytes do PDF
     */
    private byte[] renderizar(final NFNotaProcessada nota, final byte[] logo, final DanfeCreditos creditos, final boolean cancelada) {
        try (final PDDocument documento = new PDDocument(); final ByteArrayOutputStream saida = new ByteArrayOutputStream()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento, leiaute(nota), creditos);
            DanfeCabecalho.desenhar(canvas, nota, logo);
            canvas.cabecalhoDasFolhasSeguintes(() -> DanfeCabecalho.identificacao(canvas, nota, logo));
            DanfeTotais.desenhar(canvas, nota.getNota().getInfo());
            DanfeItens.desenhar(canvas, nota.getNota().getInfo().getItens());
            DanfeRodape.desenhar(canvas, nota.getNota());
            if (cancelada) {
                canvas.marcaDagua("CANCELADA");
            }
            if (nota.getNota().getInfo().getIdentificacao().getAmbiente() == DFAmbiente.HOMOLOGACAO) {
                canvas.marcaDagua("SEM VALOR FISCAL");
            }
            canvas.fechar();
            documento.save(saida);
            return saida.toByteArray();
        } catch (final IOException e) {
            throw new IllegalStateException(MENSAGEM_ERRO_GERAR_PDF, e);
        }
    }

    /**
     * @return medidas da orientacao informada no construtor ou, sem ela, da indicada no tpImp da nota
     */
    private DanfeLeiaute leiaute(final NFNotaProcessada nota) {
        if (this.orientacao != null) {
            return DanfeLeiaute.de(this.orientacao);
        }
        final boolean paisagem = nota.getNota().getInfo().getIdentificacao().getTipoImpressao() == NFTipoImpressao.DANFE_NORMAL_PAISAGEM;
        return paisagem ? DanfeLeiaute.PAISAGEM : DanfeLeiaute.RETRATO;
    }

    /**
     * Le o XML do nfeProc e exige o protocolo de autorizacao.
     *
     * @param xmlNfe XML do nfeProc
     * @return nota processada
     * @throws IllegalArgumentException se o XML for nulo, vazio, invalido ou sem protocolo
     */
    NFNotaProcessada ler(final String xmlNfe) {
        if (xmlNfe == null || xmlNfe.trim().isEmpty()) {
            throw new IllegalArgumentException(MENSAGEM_XML_NAO_INFORMADO);
        }
        if (!xmlNfe.contains("protNFe")) {
            throw new IllegalArgumentException(MENSAGEM_SEM_PROTOCOLO);
        }
        final NFNotaProcessada nota;
        try {
            nota = new DFPersister().read(NFNotaProcessada.class, xmlNfe);
        } catch (final Exception e) {
            throw new IllegalArgumentException(MENSAGEM_XML_INVALIDO, e);
        }
        return nota;
    }

    /**
     * Devolve o logotipo se for uma imagem legivel; caso contrario null, e o espaco fica em branco.
     *
     * @param logoImage bytes da imagem, ou null
     * @return o proprio logotipo ou null
     */
    private static byte[] logoValido(final byte[] logoImage) {
        if (logoImage == null) {
            return null;
        }
        try {
            return ImageIO.read(new ByteArrayInputStream(logoImage)) == null ? null : logoImage;
        } catch (final IOException e) {
            return null;
        }
    }
}
