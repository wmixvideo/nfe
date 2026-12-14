package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoItem;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaProcessada;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Testes de {@link com.fincatto.documentofiscal.nfe400.danfe.NFGeraDanfe}: entrada, protocolo, logotipo e marca d'agua.
 *
 * @author Marcos Lombardi de Andrade
 */
class NFGeraDanfeTest {

    private final NFGeraDanfe gerador = new NFGeraDanfe();

    @Test
    void deveLancarExcecaoParaXmlNuloOuVazio() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar((String) null, null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar("", null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar("   ", null));
    }

    @Test
    void deveLancarExcecaoParaXmlMalformado() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar("<nfeProc", null));
    }

    @Test
    void deveLancarExcecaoParaNotaSemProtocolo() {
        final String xml = DanfeFixtures.xmlSemProtocolo();
        Assertions.assertFalse(xml.contains("protNFe"));
        final IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(xml, null));
        Assertions.assertTrue(e.getMessage().contains("protocolo"));
    }

    @Test
    void deveRejeitarProtocoloComStatusNaoAutorizado() {
        for (final String status : new String[]{"204", "110", "301", "OK"}) {
            final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
            nota.getProtocolo().getProtocoloInfo().setStatus(status);
            Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(nota, null), "cStat " + status);
            Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(nota.toString(), null), "cStat " + status);
        }
    }

    @Test
    void deveRejeitarProtocoloSemInfoDeProtocolo() {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getProtocolo().setProtocoloInfo(null);
        final IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(nota, null));
        Assertions.assertTrue(e.getMessage().contains("protocolo"));
    }

    @Test
    void deveRejeitarNotaQueNaoEModelo55() {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getNota().getInfo().getIdentificacao().setModelo(com.fincatto.documentofiscal.DFModelo.NFCE);
        final IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(nota, null));
        Assertions.assertTrue(e.getMessage().contains("NF-e"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(nota.toString(), null));
    }

    @Test
    void deveGerarDanfeParaStatusAutorizados() {
        for (final String status : new String[]{"100", "120", "150"}) {
            final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
            nota.getProtocolo().getProtocoloInfo().setStatus(status);
            Assertions.assertTrue(gerador.gerar(nota, null).length > 0, "cStat " + status);
        }
    }

    @Test
    void deveGerarPdfValidoParaNotaProcessada()throws Exception {
        final byte[] pdf = gerador.gerar(DanfeFixtures.xml(), null);
        Assertions.assertEquals("%PDF", new String(pdf, 0, 4, StandardCharsets.US_ASCII));
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            Assertions.assertTrue(documento.getNumberOfPages() >= 1);
        }
    }

    @Test
    void deveIgnorarLogotipoNuloOuInvalido() throws Exception {
        final String xml = DanfeFixtures.xml();
        for (final byte[] logo : new byte[][]{null, new byte[]{1, 2, 3}}) {
            try (final PDDocument documento = Loader.loadPDF(gerador.gerar(xml, logo))) {
                Assertions.assertTrue(documento.getNumberOfPages() >= 1);
            }
        }
    }

    private static String xmlComItens(final int quantidade, final DFAmbiente ambiente) {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.getNota().getInfo().getIdentificacao().setAmbiente(ambiente);
        final List<NFNotaInfoItem> itens = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            itens.add(FabricaDeObjetosFake.getNFNotaInfoItem());
        }
        nota.getNota().getInfo().setItens(itens);
        return nota.toString();
    }

    /**
     * Fluxos de conteudo da pagina: a marca d'agua e acrescentada como um fluxo a parte. O texto nao pode ser procurado no
     * conteudo (a fonte embutida guarda indices de glifos) nem extraido (o texto girado se mistura com o das demais linhas).
     */
    private static int fluxosDeConteudo(final byte[] pdf, final int pagina) throws Exception {
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            int total = 0;
            for (final java.util.Iterator<org.apache.pdfbox.pdmodel.common.PDStream> it = documento.getPage(pagina - 1).getContentStreams(); it.hasNext(); it.next()) {
                total++;
            }
            return total;
        }
    }

    @Test
    void deveAplicarMarcaDaguaEmTodasAsPaginasEmHomologacao() throws Exception {
        final byte[] pdf = gerador.gerar(xmlComItens(8, DFAmbiente.HOMOLOGACAO), null);
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            Assertions.assertTrue(documento.getNumberOfPages() > 1);
            for (int pagina = 1; pagina <= documento.getNumberOfPages(); pagina++) {
                Assertions.assertTrue(fluxosDeConteudo(pdf, pagina) > 1, "p\u00e1gina " + pagina);
            }
        }
    }

    @Test
    void naoDeveAplicarMarcaDaguaEmProducao() throws Exception {
        final byte[] pdf = gerador.gerar(xmlComItens(8, DFAmbiente.PRODUCAO), null);
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            for (int pagina = 1; pagina <= documento.getNumberOfPages(); pagina++) {
                Assertions.assertEquals(1, fluxosDeConteudo(pdf, pagina), "p\u00e1gina " + pagina);
            }
        }
    }

    @Test
    void deveGerarPdfValidoAPartirDoObjetoNotaProcessada() throws Exception {
        final byte[] pdf = gerador.gerar(DanfeFixtures.notaProcessada(), null);
        Assertions.assertEquals("%PDF", new String(pdf, 0, 4, StandardCharsets.US_ASCII));
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            Assertions.assertTrue(documento.getNumberOfPages() >= 1);
        }
    }

    @Test
    void deveGerarOMesmoDocumentoPeloObjetoEPelaString() throws Exception {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        try (final PDDocument peloObjeto = Loader.loadPDF(gerador.gerar(nota, null));
             final PDDocument peloXml = Loader.loadPDF(gerador.gerar(nota.toString(), null))) {
            Assertions.assertEquals(peloXml.getNumberOfPages(), peloObjeto.getNumberOfPages());
            Assertions.assertEquals(new PDFTextStripper().getText(peloXml), new PDFTextStripper().getText(peloObjeto));
        }
    }

    @Test
    void deveIgnorarLogotipoInvalidoAoGerarPeloObjeto() throws Exception {
        try (final PDDocument documento = Loader.loadPDF(gerador.gerar(DanfeFixtures.notaProcessada(), new byte[]{1, 2, 3}))) {
            Assertions.assertTrue(documento.getNumberOfPages() >= 1);
        }
    }

    @Test
    void deveLancarExcecaoParaObjetoNuloOuIncompleto() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar((NFNotaProcessada) null, null));

        final NFNotaProcessada semProtocolo = DanfeFixtures.notaProcessada();
        semProtocolo.setProtocolo(null);
        final IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(semProtocolo, null));
        Assertions.assertTrue(e.getMessage().contains("protocolo"));

        final NFNotaProcessada semNota = DanfeFixtures.notaProcessada();
        semNota.setNota(null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerar(semNota, null));
    }

    private static String textoDaPagina(final PDDocument documento, final int pagina) throws Exception {
        final PDFTextStripper leitor = new PDFTextStripper();
        leitor.setStartPage(pagina);
        leitor.setEndPage(pagina);
        return leitor.getText(documento);
    }

    @Test
    void deveImprimirCreditosEmTodasAsPaginas() throws Exception {
        final DanfeCreditos creditos = new DanfeCreditos("Desenvolvido por Fulano - (11) 99999-0000", "www.exemplo.com.br");
        final byte[] pdf = gerador.gerar(xmlComItens(8, DFAmbiente.PRODUCAO), null, creditos);
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            Assertions.assertTrue(documento.getNumberOfPages() > 1);
            for (int pagina = 1; pagina <= documento.getNumberOfPages(); pagina++) {
                final String texto = textoDaPagina(documento, pagina);
                Assertions.assertTrue(texto.contains("Desenvolvido por Fulano - (11) 99999-0000"), "p\u00e1gina " + pagina);
                Assertions.assertTrue(texto.contains("www.exemplo.com.br"), "p\u00e1gina " + pagina);
            }
        }
    }

    @Test
    void naoDeveImprimirRodapeQuandoNaoInformado() throws Exception {
        final String xml = DanfeFixtures.xml();
        try (final PDDocument esperado = Loader.loadPDF(gerador.gerar(xml, null));
             final PDDocument obtido = Loader.loadPDF(gerador.gerar(xml, null, null))) {
            Assertions.assertEquals(esperado.getNumberOfPages(), obtido.getNumberOfPages());
            Assertions.assertEquals(textoDaPagina(esperado, 1), textoDaPagina(obtido, 1));
        }
        try (final PDDocument esperado = Loader.loadPDF(gerador.gerar(xml, null));
             final PDDocument obtido = Loader.loadPDF(gerador.gerar(xml, null, new DanfeCreditos(null, null)))) {
            Assertions.assertEquals(textoDaPagina(esperado, 1), textoDaPagina(obtido, 1));
        }
    }

    @Test
    void deveCortarTextoDeRodapeMuitoLongoSemInvadirOutroLado() throws Exception {
        final String longo = String.join(" ", java.util.Collections.nCopies(60, "palavra"));
        final byte[] pdf = gerador.gerar(DanfeFixtures.xml(), null, new DanfeCreditos(longo, "www.exemplo.com.br"));
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            final String texto = textoDaPagina(documento, 1);
            Assertions.assertTrue(texto.contains("www.exemplo.com.br"));
            Assertions.assertFalse(texto.contains(longo));
        }
    }

    @Test
    void deveRepetirAIdentificacaoComAFolhaNoTopoDeTodasAsPaginas() throws Exception {
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        try (final PDDocument documento = Loader.loadPDF(gerador.gerar(xmlComItens(8, DFAmbiente.PRODUCAO), null))) {
            final int total = documento.getNumberOfPages();
            Assertions.assertTrue(total > 1);
            for (int pagina = 1; pagina <= total; pagina++) {
                final String texto = textoDaPagina(documento, pagina).replaceAll("\\s+", " ");
                final String naPagina = "p\u00e1gina " + pagina;
                Assertions.assertTrue(texto.contains(info.getEmitente().getRazaoSocial().substring(0, 20)), naPagina);
                Assertions.assertTrue(texto.contains("DOCUMENTO AUXILIAR DA NOTA FISCAL ELETR\u00d4NICA"), naPagina);
                Assertions.assertTrue(texto.contains("N\u00ba 999.999.999"), naPagina);
                Assertions.assertTrue(texto.contains("S\u00c9RIE 999 FOLHA " + pagina + "/" + total), naPagina);
                Assertions.assertTrue(texto.contains(DanfeFormatador.chaveAcesso(info.getChaveAcesso())), naPagina);
                Assertions.assertTrue(texto.contains("NATUREZA DA OPERA\u00c7\u00c3O"), naPagina);
                Assertions.assertTrue(texto.contains("INSCRI\u00c7\u00c3O ESTADUAL"), naPagina);
                Assertions.assertTrue(texto.contains("CNPJ / CPF"), naPagina);
                // o canhoto fica so na primeira folha
                Assertions.assertEquals(pagina == 1, texto.contains("RECEBEMOS DE"), naPagina);
            }
        }
    }

    static String xmlEvento(final String chave, final String tipo, final String status) {
        return "<procEventoNFe versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfe\">"
                + "<evento versao=\"1.00\"><infEvento Id=\"ID" + tipo + chave + "01\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb>"
                + "<CNPJ>12345678901234</CNPJ><chNFe>" + chave + "</chNFe><dhEvento>2026-12-03T10:10:10-03:00</dhEvento>"
                + "<tpEvento>" + tipo + "</tpEvento><nSeqEvento>1</nSeqEvento><verEvento>1.00</verEvento>"
                + "<detEvento versao=\"1.00\"><descEvento>Cancelamento</descEvento><nProt>123456789012345</nProt>"
                + "<xJust>Justificativa de teste do cancelamento</xJust></detEvento></infEvento></evento>"
                + "<retEvento versao=\"1.00\"><infEvento><tpAmb>2</tpAmb><verAplic>TESTE</verAplic><cOrgao>42</cOrgao>"
                + "<cStat>" + status + "</cStat><xMotivo>Evento registrado</xMotivo><chNFe>" + chave + "</chNFe>"
                + "<dhRegEvento>2026-12-03T10:11:00-03:00</dhRegEvento></infEvento></retEvento></procEventoNFe>";
    }

    private static String chave() {
        return DanfeFixtures.notaProcessada().getNota().getInfo().getChaveAcesso();
    }

    /** So o texto girado (marcas d'agua), que na extracao comum se mistura com o das demais linhas. */
    static String textoGirado(final PDDocument documento, final int pagina) throws Exception {
        final StringBuilder girado = new StringBuilder();
        final PDFTextStripper leitor = new PDFTextStripper() {
            @Override
            protected void processTextPosition(final org.apache.pdfbox.text.TextPosition texto) {
                if (Math.abs(texto.getTextMatrix().getShearY()) > 0.01f) {
                    girado.append(texto.getUnicode());
                }
            }
        };
        leitor.setStartPage(pagina);
        leitor.setEndPage(pagina);
        leitor.getText(documento);
        return girado.toString().replaceAll("\\s", "");
    }

    @Test
    void deveAplicarMarcaCanceladaEmTodasAsPaginas() throws Exception {
        for (final String status : new String[]{"135", "155"}) {
            final byte[] pdf = gerador.gerarCancelada(xmlComItens(8, DFAmbiente.PRODUCAO), xmlEvento(chave(), "110111", status), null, null);
            try (final PDDocument documento = Loader.loadPDF(pdf)) {
                Assertions.assertTrue(documento.getNumberOfPages() > 1);
                for (int pagina = 1; pagina <= documento.getNumberOfPages(); pagina++) {
                    Assertions.assertEquals("CANCELADA", textoGirado(documento, pagina), "cStat " + status + " página " + pagina);
                }
            }
        }
    }

    @Test
    void deveAplicarAsDuasMarcasEmHomologacao() throws Exception {
        final byte[] pdf = gerador.gerarCancelada(xmlComItens(1, DFAmbiente.HOMOLOGACAO), xmlEvento(chave(), "110111", "135"), null, null);
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            Assertions.assertEquals("CANCELADASEMVALORFISCAL", textoGirado(documento, 1));
        }
    }

    @Test
    void naoDeveAplicarMarcaCanceladaNoDanfeComum() throws Exception {
        try (final PDDocument documento = Loader.loadPDF(gerador.gerar(xmlComItens(1, DFAmbiente.PRODUCAO), null))) {
            Assertions.assertEquals("", textoGirado(documento, 1));
        }
    }

    @Test
    void deveRecusarEventoQueNaoComprovaOCancelamento() {
        final String xml = DanfeFixtures.xml();
        final String outraChave = new StringBuilder(chave()).reverse().toString();
        final String[] eventos = {
                null, "", "   ", "<procEventoNFe", "<retEnvEvento versao=\"1.00\"/>",
                xmlEvento(chave(), "110111", "135").replaceAll("<retEvento.*</retEvento>", ""),
                xmlEvento(chave(), "110110", "135"),
                xmlEvento(chave(), "110112", "135"),
                xmlEvento(chave(), "110111", "136"),
                xmlEvento(chave(), "110111", "573"),
                xmlEvento(outraChave, "110111", "135")
        };
        for (final String evento : eventos) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerarCancelada(xml, evento, null, null), String.valueOf(evento));
        }
    }

    @Test
    void deveRecusarRetornoDeOutraChaveOuDeOutroTipo() {
        final String xml = DanfeFixtures.xml();
        final String outraChave = new StringBuilder(chave()).reverse().toString();
        final String evento = xmlEvento(chave(), "110111", "135");
        final String retornoChave = "<chNFe>" + chave() + "</chNFe><dhRegEvento>";
        final String[] eventos = {
                evento.replace(retornoChave, "<chNFe>" + outraChave + "</chNFe><dhRegEvento>"),
                evento.replace(retornoChave, "<chNFe>" + chave() + "</chNFe><tpEvento>110110</tpEvento><dhRegEvento>")
        };
        for (final String adulterado : eventos) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> gerador.gerarCancelada(xml, adulterado, null, null), adulterado);
        }
    }

    @Test
    void deveInformarQueCartaDeCorrecaoNaoECancelamento() {
        final String cartaDeCorrecao = xmlEvento(chave(), "110110", "135")
                .replaceAll("<descEvento>.*</xJust>", "<descEvento>Carta de Correcao</descEvento><xCorrecao>Correcao de teste da carta</xCorrecao>");
        final IllegalArgumentException e = Assertions.assertThrows(IllegalArgumentException.class,
                () -> gerador.gerarCancelada(DanfeFixtures.xml(), cartaDeCorrecao, null, null));
        Assertions.assertTrue(e.getMessage().contains("n\u00e3o \u00e9 um cancelamento"), e.getMessage());
    }

    @Test
    void deveIgnorarTagDesconhecidaNoEvento() {
        final String evento = xmlEvento(chave(), "110111", "135").replace("</cStat>", "</cStat><tagNova>1</tagNova>");
        Assertions.assertTrue(gerador.gerarCancelada(DanfeFixtures.xml(), evento, null, null).length > 0);
    }

    @Test
    void deveRecusarNotaSemProtocoloMesmoComEventoValido() {
        final String evento = xmlEvento(chave(), "110111", "135");
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> gerador.gerarCancelada(DanfeFixtures.xmlSemProtocolo(), evento, null, null));
    }
}
