package com.fincatto.documentofiscal.nfe400.classes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Confere os enums de CST e cClassTrib do IBS/CBS com o retrato das tabelas da Calculadora de Tributos do Consumo (RFB)
 * gravado em {@code src/test/resources/calculadora-rfb}. Para atualizar, regravar os TSV a partir da API
 * {@code /api/calculadora/dados-abertos} e ajustar os enums ate este teste passar.
 */
public class NFNotaInfoImpostoTributacaoIBSCBSCalculadoraRfbTest {

    private static List<String[]> le(final String arquivo) throws IOException {
        final List<String[]> linhas = new ArrayList<>();
        try (InputStream in = NFNotaInfoImpostoTributacaoIBSCBSCalculadoraRfbTest.class.getResourceAsStream("/calculadora-rfb/" + arquivo);
             BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(in, arquivo), StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.isEmpty() && !linha.startsWith("#")) {
                    linhas.add(linha.split("\t", -1));
                }
            }
        }
        return linhas;
    }

    private static boolean deprecated(final Enum<?> constante) throws NoSuchFieldException {
        return constante.getDeclaringClass().getField(constante.name()).isAnnotationPresent(Deprecated.class);
    }

    private static BigDecimal zeroSeNulo(final BigDecimal valor) {
        return valor == null ? BigDecimal.ZERO : valor;
    }

    @Test
    public void cstVigentesDevemSerOsDaCalculadora() throws Exception {
        final TreeSet<String> calculadora = new TreeSet<>();
        for (final String[] l : le("cst-ibscbs.tsv")) {
            calculadora.add(l[0]);
        }
        final TreeSet<String> lib = new TreeSet<>();
        for (final NFNotaInfoImpostoTributacaoIBSCBS cst : NFNotaInfoImpostoTributacaoIBSCBS.values()) {
            if (!deprecated(cst)) {
                lib.add(cst.getCodigo());
            }
        }
        Assertions.assertEquals(calculadora, lib);
    }

    @Test
    public void cstDevemTerDescricaoEDocumentosDaCalculadora() throws Exception {
        final List<String> divergencias = new ArrayList<>();
        final Map<String, String[]> calculadora = new TreeMap<>();
        for (final String[] l : le("cst-ibscbs.tsv")) {
            calculadora.put(l[0], l);
        }
        for (final NFNotaInfoImpostoTributacaoIBSCBS cst : NFNotaInfoImpostoTributacaoIBSCBS.values()) {
            final String[] l = calculadora.get(cst.getCodigo());
            final List<String> docs = l == null ? new ArrayList<>() : Arrays.asList(l[2].split(","));
            if (l != null && !l[1].equals(cst.getDescricao())) {
                divergencias.add(cst.getCodigo() + " descricao [" + cst.getDescricao() + "] != [" + l[1] + "]");
            }
            if (l != null) {
                final String[] nomes = {"indGIBSCBS", "indGIBSCBSMono", "indGRed", "indGDif", "indGTransfCred"};
                final Integer[] indicadores = {cst.getIndGIBSCBS(), cst.getIndGIBSCBSMono(), cst.getIndGRed(), cst.getIndGDif(), cst.getIndGTransfCred()};
                for (int i = 0; i < nomes.length; i++) {
                    if (!Integer.valueOf(l[3 + i]).equals(indicadores[i])) {
                        divergencias.add(cst.getCodigo() + " " + nomes[i] + " " + indicadores[i] + " != " + l[3 + i]);
                    }
                }
            }
            final boolean[] lib = {cst.isIndNFe(), cst.isIndNFCe(), cst.isIndCTe(), cst.isIndCteOS(), cst.isIndBPe(), cst.isIndBPeTM(), cst.isIndNF3e(), cst.isIndNFCom(), cst.isIndNFSe()};
            final String[] siglas = {"NFE", "NFCE", "CTE", "CTEOS", "BPE", "BPETM", "NF3E", "NFCOM", "NFSE"};
            for (int i = 0; i < siglas.length; i++) {
                if (lib[i] != docs.contains(siglas[i])) {
                    divergencias.add(cst.getCodigo() + " " + siglas[i] + " lib=" + lib[i] + " calculadora=" + docs.contains(siglas[i]));
                }
            }
        }
        Assertions.assertEquals(new ArrayList<String>(), divergencias);
    }

    @Test
    public void classTribVigentesDevemSerOsDaCalculadora() throws Exception {
        final TreeSet<String> calculadora = new TreeSet<>();
        for (final String[] l : le("cclasstrib-ibscbs.tsv")) {
            calculadora.add(l[0]);
        }
        final TreeSet<String> lib = new TreeSet<>();
        for (final NFNotaInfoImpostoTributacaoIBSCBSClassTrib classTrib : NFNotaInfoImpostoTributacaoIBSCBSClassTrib.values()) {
            if (!deprecated(classTrib)) {
                lib.add(classTrib.getCodigo());
            }
        }
        Assertions.assertEquals(calculadora, lib);
    }

    @Test
    public void classTribDevemTerOsDadosDaCalculadora() throws Exception {
        final List<String> divergencias = new ArrayList<>();
        for (final String[] l : le("cclasstrib-ibscbs.tsv")) {
            final NFNotaInfoImpostoTributacaoIBSCBSClassTrib classTrib = NFNotaInfoImpostoTributacaoIBSCBSClassTrib.valueOfCodigo(l[0]);
            if (classTrib == null) {
                divergencias.add(l[0] + " ausente");
                continue;
            }
            if (!l[0].startsWith(classTrib.getCst().getCodigo())) {
                divergencias.add(l[0] + " cst " + classTrib.getCst().getCodigo());
            }
            if (!l[1].equals(classTrib.getDescricao())) {
                divergencias.add(l[0] + " descricao [" + classTrib.getDescricao() + "] != [" + l[1] + "]");
            }
            if (!l[2].equals(classTrib.getLeiComplementar())) {
                divergencias.add(l[0] + " base legal [" + classTrib.getLeiComplementar() + "] != [" + l[2] + "]");
            }
            if (!l[3].equals(classTrib.getTipoAliquota().getTipoAliquota())) {
                divergencias.add(l[0] + " tipoAliquota [" + classTrib.getTipoAliquota().getTipoAliquota() + "] != [" + l[3] + "]");
            }
            if (zeroSeNulo(classTrib.getpRedIBS()).compareTo(new BigDecimal(l[4])) != 0) {
                divergencias.add(l[0] + " pRedIBS " + classTrib.getpRedIBS() + " != " + l[4]);
            }
            if (zeroSeNulo(classTrib.getpRedCBS()).compareTo(new BigDecimal(l[5])) != 0) {
                divergencias.add(l[0] + " pRedCBS " + classTrib.getpRedCBS() + " != " + l[5]);
            }
            if (!LocalDate.parse(l[6]).equals(classTrib.getDataAtualizacao())) {
                divergencias.add(l[0] + " dataAtualizacao " + classTrib.getDataAtualizacao() + " != " + l[6]);
            }
            final String[] nomes = {"indGTribRegular", "indCredPres", "indMono", "indMonoReten", "indMonoRet", "indMonoDif"};
            final BigDecimal[] indicadores = {classTrib.getIndGTribRegular(), classTrib.getIndCredPres(), classTrib.getIndMono(),
                classTrib.getIndMonoReten(), classTrib.getIndMonoRet(), classTrib.getIndMonoDif()};
            for (int i = 0; i < nomes.length; i++) {
                if (zeroSeNulo(indicadores[i]).compareTo(new BigDecimal(l[7 + i])) != 0) {
                    divergencias.add(l[0] + " " + nomes[i] + " " + indicadores[i] + " != " + l[7 + i]);
                }
            }
        }
        Assertions.assertEquals(new ArrayList<String>(), divergencias);
    }
}
