package com.fincatto.documentofiscal.nfe400.webservices;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import javax.imageio.ImageIO;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaProcessada;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeCreditos;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeFixtures;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeOrientacao;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeNfceAnexo;
import com.fincatto.documentofiscal.nfe400.danfe.DanfeNfceFixtures;
import com.fincatto.documentofiscal.nfe400.danfe.NFGeraDanfeNfce;

/**
 * Testes da geracao do DANFE pelo {@link com.fincatto.documentofiscal.nfe400.webservices.WSFacade}.
 *
 * @author Marcos Lombardi de Andrade
 */
class WSFacadeDanfeTest {

    private static boolean ehPdf(final byte[] pdf) {
        return new String(pdf, 0, 4, StandardCharsets.US_ASCII).equals("%PDF");
    }

    @Test
    void deveGerarDanfeSemELogotipo() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final String xml = DanfeFixtures.xml();
            Assertions.assertTrue(ehPdf(facade.geraDanfe(xml)));
            final ByteArrayOutputStream logo = new ByteArrayOutputStream();
            ImageIO.write(new BufferedImage(4, 2, BufferedImage.TYPE_INT_RGB), "png", logo);
            Assertions.assertTrue(ehPdf(facade.geraDanfe(xml, logo.toByteArray())));
        }
    }

    @Test
    void deveGerarDanfeEmPaisagemQuandoInformado() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
            final String xml = nota.toString();
            final String chave = nota.getNota().getInfo().getChaveAcesso();
            final String evento = "<procEventoNFe versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfe\">"
                    + "<evento versao=\"1.00\"><infEvento Id=\"ID110111" + chave + "01\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb>"
                    + "<CNPJ>12345678901234</CNPJ><chNFe>" + chave + "</chNFe><dhEvento>2026-12-03T10:10:10-03:00</dhEvento>"
                    + "<tpEvento>110111</tpEvento><nSeqEvento>1</nSeqEvento><verEvento>1.00</verEvento>"
                    + "<detEvento versao=\"1.00\"><descEvento>Cancelamento</descEvento><nProt>123456789012345</nProt>"
                    + "<xJust>Justificativa de teste do cancelamento</xJust></detEvento></infEvento></evento>"
                    + "<retEvento versao=\"1.00\"><infEvento><tpAmb>2</tpAmb><verAplic>TESTE</verAplic><cOrgao>42</cOrgao>"
                    + "<cStat>135</cStat><xMotivo>Evento registrado</xMotivo><chNFe>" + chave + "</chNFe>"
                    + "<dhRegEvento>2026-12-03T10:11:00-03:00</dhRegEvento></infEvento></retEvento></procEventoNFe>";
            for (final byte[] pdf : new byte[][]{
                    facade.geraDanfe(xml, null, null, DanfeOrientacao.PAISAGEM),
                    facade.geraDanfe(nota, null, null, DanfeOrientacao.PAISAGEM),
                    facade.geraDanfeCancelada(xml, evento, null, null, DanfeOrientacao.PAISAGEM)}) {
                try (final org.apache.pdfbox.pdmodel.PDDocument documento = org.apache.pdfbox.Loader.loadPDF(pdf)) {
                    Assertions.assertEquals(org.apache.pdfbox.pdmodel.common.PDRectangle.A4.getHeight(), documento.getPage(0).getMediaBox().getWidth(), 0.01f);
                }
            }
        }
    }

    @Test
    void naoDeveGerarDanfeParaXmlSemProtocolo() throws Exception {
        final String xml = DanfeFixtures.xmlSemProtocolo();
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> facade.geraDanfe(xml));
        }
    }

    @Test
    void deveGerarDanfeAPartirDoObjetoNotaProcessada() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            Assertions.assertTrue(ehPdf(facade.geraDanfe(DanfeFixtures.notaProcessada())));
            final ByteArrayOutputStream logo = new ByteArrayOutputStream();
            ImageIO.write(new BufferedImage(4, 2, BufferedImage.TYPE_INT_RGB), "png", logo);
            Assertions.assertTrue(ehPdf(facade.geraDanfe(DanfeFixtures.notaProcessada(), logo.toByteArray())));
        }
    }

    @Test
    void naoDeveGerarDanfeParaObjetoSemProtocolo() throws Exception {
        final NFNotaProcessada nota = DanfeFixtures.notaProcessada();
        nota.setProtocolo(null);
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> facade.geraDanfe(nota));
        }
    }

    @Test
    void deveGerarDanfeNfceAPartirDoXmlEDoObjeto() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final String xml = DanfeNfceFixtures.xml();
            Assertions.assertTrue(ehPdf(facade.geraDanfeNfce(xml)));
            final NFNotaProcessada nota = new com.fincatto.documentofiscal.utils.DFPersister().read(NFNotaProcessada.class, xml);
            Assertions.assertTrue(ehPdf(facade.geraDanfeNfce(nota)));
        }
    }

    @Test
    void deveGerarDanfeNfceEm80MmComCreditos() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final byte[] pdf = facade.geraDanfeNfce(DanfeNfceFixtures.xml(), new DanfeCreditos("Desenvolvido por Exemplo", null));
            Assertions.assertTrue(ehPdf(pdf));
            try (final org.apache.pdfbox.pdmodel.PDDocument documento = org.apache.pdfbox.Loader.loadPDF(pdf)) {
                Assertions.assertEquals(NFGeraDanfeNfce.LARGURA_80_MM * 72f / 25.4f, documento.getPage(0).getMediaBox().getWidth(), 0.01f);
                Assertions.assertTrue(new org.apache.pdfbox.text.PDFTextStripper().getText(documento).contains("Desenvolvido por Exemplo"));
            }
        }
    }

    @Test
    void naoDeveGerarDanfeNfceParaXmlSemProtocolo() throws Exception {
        final String xml = DanfeNfceFixtures.nfce().semProtocolo().build();
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> facade.geraDanfeNfce(xml));
        }
    }

    @Test
    void deveGerarDanfeNfceComMargensLateraisPersonalizadas() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final String xml = DanfeNfceFixtures.xml();
            Assertions.assertTrue(ehPdf(facade.geraDanfeNfce(xml, null, null, 4f, 2f)));
            final NFNotaProcessada nota = new com.fincatto.documentofiscal.utils.DFPersister().read(NFNotaProcessada.class, xml);
            Assertions.assertTrue(ehPdf(facade.geraDanfeNfce(nota, null, null, 4f, 2f)));
            Assertions.assertTrue(ehPdf(facade.geraDanfeNfce(xml, null, null, -1f, 2f)));
        }
    }

    @Test
    void deveGerarDanfeNfceComAnexosAPartirDoXmlEDoObjeto() throws Exception {
        try (final WSFacade facade = new WSFacade(new NFeConfigFake())) {
            final String xml = DanfeNfceFixtures.xml();
            final java.util.List<DanfeNfceAnexo> anexos = java.util.Collections.singletonList(DanfeNfceAnexo.viaCliente("RECIBO DO CLIENTE"));
            for (final byte[] pdf : new byte[][]{facade.geraDanfeNfce(xml, null, anexos),
                    facade.geraDanfeNfce(new com.fincatto.documentofiscal.utils.DFPersister().read(NFNotaProcessada.class, xml), null, anexos)}) {
                Assertions.assertTrue(ehPdf(pdf));
                try (final org.apache.pdfbox.pdmodel.PDDocument documento = org.apache.pdfbox.Loader.loadPDF(pdf)) {
                    Assertions.assertTrue(new org.apache.pdfbox.text.PDFTextStripper().getText(documento).contains("RECIBO DO CLIENTE"));
                }
            }
        }
    }
}
