package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.mdfe3.classes.def.MDFTipoEmissao;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Testes da leitura e da validacao do MDF-e antes de gerar o DAMDFE.
 */
class MDFGeraDamdfeTest {

    private static final String SEM_PROTOCOLO = "MDF-e sem protocolo de autorização: não é possível gerar o DAMDFE";
    private static final String CONTINGENCIA = "DAMDFE em contingência não é suportado";

    private final MDFGeraDamdfe gerador = new MDFGeraDamdfe();

    private static void recusa(final String mensagem, final Executable geracao) {
        Assertions.assertEquals(mensagem, Assertions.assertThrows(IllegalArgumentException.class, geracao).getMessage());
    }

    private static String xml() {
        return DamdfeTexto.manifesto().toString();
    }

    private static String xmlSemProtocolo() {
        return xml().replaceAll("<protMDFe.*</protMDFe>", "");
    }

    @Test
    void deveGerarPdfEmA4Retrato() throws Exception {
        try (final PDDocument documento = Loader.loadPDF(this.gerador.gerar(xml(), null))) {
            Assertions.assertEquals(1, documento.getNumberOfPages());
            Assertions.assertEquals(PDRectangle.A4.getWidth(), documento.getPage(0).getMediaBox().getWidth(), 0.01f);
            Assertions.assertEquals(PDRectangle.A4.getHeight(), documento.getPage(0).getMediaBox().getHeight(), 0.01f);
        }
    }

    @Test
    void deveGerarOMesmoTextoPeloXmlEPeloObjeto() throws Exception {
        Assertions.assertEquals(DamdfeTexto.folhas(DamdfeTexto.manifesto()), DamdfeTexto.folhas(this.gerador.gerar(xml(), null)));
    }

    @Test
    void deveIgnorarLogotipoInvalido() {
        Assertions.assertTrue(this.gerador.gerar(xml(), new byte[]{1, 2, 3}).length > 0);
    }

    @Test
    void deveLerTagsQueOModeloNaoMapeia() {
        final String xml = xml().replace("</chCTe>", "</chCTe><tagNova>1</tagNova>");
        Assertions.assertTrue(this.gerador.gerar(xml, null).length > 0);
    }

    /** Campos opcionais no XSD: o MDF-e autorizado sem eles e valido e tem de gerar o DAMDFE. */
    @ParameterizedTest
    @ValueSource(strings = {"(?<=</CNPJ>)<IE>9999999999</IE>", "<CIOT>.*?</CIOT>", "<nAver>.*?</nAver>", "<lacUnidCarga>.*?</lacUnidCarga>", "<qtdRat>.*?</qtdRat>"})
    void deveGerarSemCampoOpcional(final String campo) throws Exception {
        final String xml = xml().replace("schemaLocation=\"\" ", "").replaceAll(campo, "");
        Assertions.assertTrue(xml.length() < xml().length() - "schemaLocation=\"\" ".length());
        Assertions.assertTrue(DFXMLValidador.validaMDFeProcessado(xml));
        Assertions.assertTrue(this.gerador.gerar(xml, null).length > 0);
    }

    @Test
    void deveGerarComCargaGranelPressurizada() throws Exception {
        final String xml = xml().replace("schemaLocation=\"\" ", "").replace("<tpCarga>05<", "<tpCarga>12<");
        Assertions.assertTrue(DFXMLValidador.validaMDFeProcessado(xml));
        Assertions.assertTrue(this.gerador.gerar(xml, null).length > 0);
    }

    @Test
    void deveRecusarXmlNuloOuVazio() {
        recusa("XML do MDF-e não informado", () -> this.gerador.gerar((String) null, null));
        recusa("XML do MDF-e não informado", () -> this.gerador.gerar(" ", null));
    }

    @Test
    void deveRecusarXmlInvalido() {
        recusa("XML do MDF-e inválido", () -> this.gerador.gerar("<a/>", null));
        recusa("XML do MDF-e inválido", () -> this.gerador.gerar("nao e xml", null));
    }

    @Test
    void deveRecusarManifestoNuloOuSemDados() {
        recusa("MDF-e não informado", () -> this.gerador.gerar((MDFProcessado) null, null));
        recusa("MDF-e sem os dados do manifesto (identificação e emitente)", () -> this.gerador.gerar(new MDFProcessado(), null));
    }

    @Test
    void deveRecusarOutroModal() {
        final String aereo = xml().replace("<modal>1</modal>", "<modal>2</modal>").replaceAll("<rodo>.*</rodo>", "<aereo/>");
        recusa("DAMDFE disponível só para o modal rodoviário", () -> this.gerador.gerar(aereo, null));
    }

    @Test
    void deveRecusarSemProtocolo() {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.setProtocolo(null);
        recusa(SEM_PROTOCOLO, () -> this.gerador.gerar(manifesto, null));
        recusa(SEM_PROTOCOLO, () -> this.gerador.gerar(xmlSemProtocolo(), null));
    }

    @Test
    void deveRecusarContingenciaSemProtocolo() {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().getIdentificacao().setTipoEmissao(MDFTipoEmissao.CONTINGENCIA);
        manifesto.setProtocolo(null);
        recusa(CONTINGENCIA, () -> this.gerador.gerar(manifesto, null));
        // em contingencia o arquivo costuma ser so o MDFe, sem o mdfeProc
        final String soMdfe = manifesto.getMdfe().toString();
        recusa(CONTINGENCIA, () -> this.gerador.gerar(soMdfe, null));
    }

    @Test
    void deveAceitarContingenciaJaAutorizada() {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().getIdentificacao().setTipoEmissao(MDFTipoEmissao.CONTINGENCIA);
        Assertions.assertTrue(this.gerador.gerar(manifesto, null).length > 0);
    }

    @Test
    void deveRecusarNaoAutorizado() {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getProtocolo().getProtocoloInfo().setStatus("204");
        recusa("MDF-e não autorizado (cStat diferente de 100): não é possível gerar o DAMDFE", () -> this.gerador.gerar(manifesto, null));
    }

    @Test
    void deveGerarEmProducao() {
        final MDFProcessado manifesto = DamdfeTexto.manifesto();
        manifesto.getMdfe().getInfo().getIdentificacao().setAmbiente(DFAmbiente.PRODUCAO);
        Assertions.assertTrue(this.gerador.gerar(manifesto, null).length > 0);
    }
}
