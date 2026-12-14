package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfo;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoLocal;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;

/**
 * Testes dos blocos de destinatario, totais, ISSQN e transporte do DANFE.
 *
 * @author Marcos Lombardi de Andrade
 */
class DanfeTotaisTest {

    /** Desenha so os totais e devolve o texto (espacos e quebras normalizados). */
    private static String desenhar(final NFNotaInfo info) throws Exception {
        try (final PDDocument documento = new PDDocument(); final ByteArrayOutputStream saida = new ByteArrayOutputStream()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            DanfeTotais.desenhar(canvas, info);
            canvas.fechar();
            documento.save(saida);
            try (final PDDocument lido = Loader.loadPDF(saida.toByteArray())) {
                return new PDFTextStripper().getText(lido).replaceAll("\\s+", " ");
            }
        }
    }

    @Test
    void deveDesenharBlocoIbsCbsIsDepoisDoIcmsIpiEComValoresDoXml() throws Exception {
        final String texto = desenhar(DanfeFixtures.infoComIbsCbs(false));
        final int icms = texto.indexOf("TOTAL DO ICMS / IPI");
        final int ibs = texto.indexOf("TOTAL DO IBS / CBS / IS");
        Assertions.assertTrue(icms >= 0 && ibs > icms, "bloco IBS/CBS/IS deve vir depois do ICMS/IPI");
        for (final String rotulo : new String[]{"VALOR DA CBS", "VALOR DO IBS UF", "VALOR DO IBS MUNIC\u00cdPIO", "VALOR DO IMPOSTO SELETIVO"}) {
            Assertions.assertTrue(texto.indexOf(rotulo, ibs) > ibs, rotulo);
        }
        final String bloco = texto.substring(ibs);
        Assertions.assertTrue(bloco.contains("444,44"), "vCBS");
        Assertions.assertTrue(bloco.contains("111,11"), "vIBSUF");
        Assertions.assertTrue(bloco.contains("222,22"), "vIBSMun");
        Assertions.assertTrue(bloco.contains("999,99"), "vIS");
    }

    @Test
    void deveDesenharCamposMonofasicosSomenteComGrupoGMono() throws Exception {
        final String sem = desenhar(DanfeFixtures.infoComIbsCbs(false));
        Assertions.assertFalse(sem.contains("IBS MONOF\u00c1SICO"));
        Assertions.assertFalse(sem.contains("CBS MONOF\u00c1SICA"));
        final String com = desenhar(DanfeFixtures.infoComIbsCbs(true));
        Assertions.assertTrue(com.contains("VALOR DO IBS MONOF\u00c1SICO") && com.contains("555,55"));
        Assertions.assertTrue(com.contains("VALOR DA CBS MONOF\u00c1SICA") && com.contains("666,66"));
        Assertions.assertTrue(com.contains("VALOR DO IBS MONOF\u00c1SICO POR RETEN\u00c7\u00c3O") && com.contains("777,77"));
        Assertions.assertTrue(com.contains("VALOR DA CBS MONOF\u00c1SICA POR RETEN\u00c7\u00c3O") && com.contains("888,88"));
    }

    @Test
    void deveManterOBlocoIbsCbsIsMesmoSemOsGruposNoXml() throws Exception {
        final String texto = desenhar(DanfeFixtures.notaProcessada().getNota().getInfo());
        Assertions.assertTrue(texto.contains("TOTAL DO IBS / CBS / IS"));
        Assertions.assertFalse(texto.contains("IBS MONOF\u00c1SICO"));
    }

    @Test
    void deveImprimirVNFTotComoTotalDaNotaQuandoInformadoECaiParaVNFSemEle() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.getTotal().getIcmsTotal().setValorTotalNFe(new java.math.BigDecimal("111.11"));
        final String semVNFTot = desenhar(info);
        Assertions.assertTrue(semVNFTot.contains("111,11"));

        info.getTotal().setVNFTot(new java.math.BigDecimal("222.22"));
        final String comVNFTot = desenhar(info);
        Assertions.assertTrue(comVNFTot.contains("222,22"));
        Assertions.assertFalse(comVNFTot.contains("111,11"));
    }

    @Test
    void deveDesenharDestinatarioETotaisDaNota() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        final String texto = desenhar(info);
        Assertions.assertTrue(texto.contains("DESTINAT\u00c1RIO / REMETENTE"));
        Assertions.assertTrue(texto.contains("NOME / RAZ\u00c3O SOCIAL"));
        Assertions.assertTrue(texto.contains(info.getDestinatario().getRazaoSocial().substring(0, 15)));
        Assertions.assertTrue(texto.contains("TOTAL DOS PRODUTOS E TOTAL DA NOTA"));
        Assertions.assertTrue(texto.contains("VALOR TOTAL DOS PRODUTOS"));
        Assertions.assertTrue(texto.contains("999.999.999.999,99"));
        Assertions.assertTrue(texto.contains("BASE DE C\u00c1LCULO DO ICMS"));
        Assertions.assertTrue(texto.contains("VALOR DO IPI"));
    }

    @Test
    void deveDesenharQuadrosFacultativosSomenteQuandoExistemNoXml() throws Exception {
        final NFNotaInfo completa = DanfeFixtures.notaProcessada().getNota().getInfo();
        final String com = desenhar(completa);
        Assertions.assertTrue(com.contains("FATURA / DUPLICATAS"));
        Assertions.assertTrue(com.contains("C\u00c1LCULO DO ISSQN"));
        Assertions.assertTrue(com.contains("TRANSPORTADOR / VOLUMES TRANSPORTADOS"));
        Assertions.assertTrue(com.contains("VALOR DO FCP"));

        final NFNotaInfo enxuta = DanfeFixtures.notaProcessada().getNota().getInfo();
        enxuta.setCobranca(null);
        enxuta.getTotal().setIssqnTotal(null);
        enxuta.setTransporte(null);
        enxuta.getTotal().getIcmsTotal().setValorTotalFundoCombatePobreza(null);
        enxuta.getTotal().getIcmsTotal().setValorTotalFundoCombatePobrezaST(null);
        enxuta.getTotal().getIcmsTotal().setValorICMSPartilhaDestinatario(null);
        enxuta.getTotal().getIcmsTotal().setValorICMSFundoCombatePobreza(null);
        final String sem = desenhar(enxuta);
        Assertions.assertFalse(sem.contains("FATURA / DUPLICATAS"));
        Assertions.assertFalse(sem.contains("C\u00c1LCULO DO ISSQN"));
        Assertions.assertFalse(sem.contains("TRANSPORTADOR"));
        Assertions.assertFalse(sem.contains("VALOR DO FCP"));
        Assertions.assertFalse(sem.contains("DIFAL"));
    }

    @Test
    void naoDeveFalharComDestinatarioSomenteComCpfESemDadosOpcionais() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.getDestinatario().setEndereco(null);
        info.getDestinatario().setInscricaoEstadual(null);
        info.getTransporte().setTransportador(null);
        info.getTransporte().setVeiculo(null);
        info.getTransporte().setVolumes(null);
        Assertions.assertTrue(desenhar(info).contains("DESTINAT\u00c1RIO / REMETENTE"));
    }

    @Test
    void deveAbreviarOFreteEFormatarCepTelefoneEPesosComoNoModeloDaNt() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.getTransporte().setModalidadeFrete(com.fincatto.documentofiscal.nfe400.classes.NFModalidadeFrete.CONTRATACAO_POR_CONTA_DO_REMETENTE);
        info.getDestinatario().getEndereco().setCep("90035032");
        info.getDestinatario().getEndereco().setTelefone("5130309700");
        final String texto = desenhar(info);
        Assertions.assertTrue(texto.contains("0 - Remetente"), texto);
        Assertions.assertFalse(texto.contains("Contrata\u00e7\u00e3o do frete"), texto);
        Assertions.assertTrue(texto.contains("90035-032"), "CEP do destinat\u00e1rio");
        Assertions.assertTrue(texto.contains("(51) 3030-9700"), "telefone do destinat\u00e1rio");
        Assertions.assertTrue(texto.matches(".*PESO BRUTO.* kg.*"), "peso em kg");
    }

    @Test
    void deveImprimirOsDadosDaFaturaQuandoNaoHaDuplicatas() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoFatura fatura = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoFatura();
        fatura.setNumeroFatura("FAT-123");
        fatura.setValorOriginalFatura(new java.math.BigDecimal("300.00"));
        fatura.setValorDesconto(new java.math.BigDecimal("30.18"));
        fatura.setValorLiquidoFatura(new java.math.BigDecimal("269.82"));
        info.getCobranca().setFatura(fatura);
        info.getCobranca().setParcelas(null);
        final String texto = desenhar(info);
        Assertions.assertTrue(texto.contains("FATURA / DUPLICATAS"), texto);
        for (final String esperado : new String[]{"NÚMERO DA FATURA", "FAT-123", "VALOR ORIGINAL", "300,00", "VALOR DO DESCONTO", "30,18", "VALOR LÍQUIDO", "269,82"}) {
            Assertions.assertTrue(texto.contains(esperado), esperado);
        }
        Assertions.assertFalse(texto.contains("FATURA/DUPLICATA"), "sem duplicatas, sem as colunas das duplicatas");
    }

    @Test
    void deveContinuarEmNovaPaginaQuandoAFaturaTemMuitasParcelas() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        final java.util.List<com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoParcela> parcelas = new java.util.ArrayList<>();
        for (int i = 1; i <= 120; i++) {
            final com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoParcela parcela = new com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoParcela();
            parcela.setNumeroParcela(String.format("%03d", i));
            parcela.setDataVencimento(java.time.LocalDate.of(2026, 12, 1));
            parcela.setValorParcela(new java.math.BigDecimal("10.00"));
            parcelas.add(parcela);
        }
        info.getCobranca().setParcelas(parcelas);
        try (final PDDocument documento = new PDDocument()) {
            final DanfeCanvas canvas = new DanfeCanvas(documento);
            DanfeTotais.desenhar(canvas, info);
            Assertions.assertTrue(canvas.paginas() > 1);
        }
    }

    private static NFNotaInfoLocal local(final String nome) {
        final NFNotaInfoLocal local = new NFNotaInfoLocal();
        local.setCnpj("12345678000195");
        local.setNome(nome);
        local.setLogradouro("Rua do Local");
        local.setNumero("77");
        local.setComplemento("Galp\u00e3o 2");
        local.setBairro("Distrito Industrial");
        local.setCodigoMunicipio("4314902");
        local.setNomeMunicipio("Porto Alegre");
        local.setUf(com.fincatto.documentofiscal.DFUnidadeFederativa.RS);
        local.setCep("90010000");
        local.setTelefone("5130309700");
        local.setInscricaoEstadual("1234567890");
        return local;
    }

    @Test
    void deveDesenharQuadrosDeRetiradaEEntregaDepoisDoDestinatario() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.setRetirada(local("Expedidor Teste"));
        info.setEntrega(local("Recebedor Teste"));
        final String texto = desenhar(info);
        final int destinatario = texto.indexOf("DESTINAT\u00c1RIO / REMETENTE");
        final int retirada = texto.indexOf("INFORMA\u00c7\u00d5ES DO LOCAL DE RETIRADA");
        final int entrega = texto.indexOf("INFORMA\u00c7\u00d5ES DO LOCAL DE ENTREGA");
        Assertions.assertTrue(destinatario >= 0 && retirada > destinatario && entrega > retirada, texto);
        final String bloco = texto.substring(retirada, entrega);
        for (final String esperado : new String[]{"Expedidor Teste", "12.345.678/0001-95", "1234567890", "Rua do Local, 77, Galp\u00e3o 2",
                "Distrito Industrial", "90010-000", "Porto Alegre", "RS", "(51) 3030-9700"}) {
            Assertions.assertTrue(bloco.contains(esperado), esperado);
        }
        Assertions.assertTrue(texto.substring(entrega).contains("Recebedor Teste"));
    }

    @Test
    void deveSuprimirQuadrosDeRetiradaEEntregaSemOsGruposNoXml() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.setRetirada(null);
        info.setEntrega(null);
        final String texto = desenhar(info);
        Assertions.assertFalse(texto.contains("LOCAL DE RETIRADA"));
        Assertions.assertFalse(texto.contains("LOCAL DE ENTREGA"));
    }

    @Test
    void deveUsarOCpfQuandoOLocalTemATagCnpjVazia() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        info.setEntrega(new com.fincatto.documentofiscal.utils.DFPersister().read(NFNotaInfoLocal.class,
                "<entrega><CNPJ/><CPF>12345678909</CPF><xLgr>Rua</xLgr><nro>1</nro><xBairro>Centro</xBairro>"
                        + "<cMun>4314902</cMun><xMun>Porto Alegre</xMun><UF>RS</UF></entrega>"));
        final String texto = desenhar(info);
        Assertions.assertTrue(texto.contains("123.456.789-09"), texto);
    }

    @Test
    void deveDesenharLocalApenasComCpfESemDadosOpcionais() throws Exception {
        final NFNotaInfo info = DanfeFixtures.notaProcessada().getNota().getInfo();
        final NFNotaInfoLocal entrega = new NFNotaInfoLocal();
        entrega.setCpf("12345678909");
        entrega.setLogradouro("Rua A");
        entrega.setNumero("1");
        entrega.setBairro("Centro");
        entrega.setCodigoMunicipio("4314902");
        entrega.setNomeMunicipio("Porto Alegre");
        entrega.setUf(com.fincatto.documentofiscal.DFUnidadeFederativa.RS);
        info.setEntrega(entrega);
        final String texto = desenhar(info);
        Assertions.assertTrue(texto.contains("LOCAL DE ENTREGA"));
        Assertions.assertTrue(texto.contains("123.456.789-09"));
    }
}
