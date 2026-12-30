package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.mdfe3.FabricaDeObjetosFakeMDFe;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviario;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioPedagioDisp;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioVeiculoCondutor;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFInfoModalRodoviarioVeiculoReboque;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Testes do corpo do DAMDFE: veiculos, condutores, vale-pedagio e observacoes.
 */
class DamdfeRodoviarioTest {

    private final MDFProcessado manifesto = DamdfeTexto.manifesto();
    private final MDFInfoModalRodoviario rodoviario = this.manifesto.getMdfe().getInfo().getMdfInfoModal().getRodoviario();

    private void contem(final String... trechos) throws Exception {
        final String texto = DamdfeTexto.texto(this.manifesto);
        for (final String trecho : trechos) {
            Assertions.assertTrue(texto.contains(trecho), () -> "Faltou \"" + trecho + "\" em: " + texto);
        }
    }

    private static MDFInfoModalRodoviarioVeiculoCondutor condutor(final String cpf, final String nome) {
        final MDFInfoModalRodoviarioVeiculoCondutor condutor = new MDFInfoModalRodoviarioVeiculoCondutor();
        condutor.setCpf(cpf);
        condutor.setNomeCondutor(nome);
        return condutor;
    }

    private static List<MDFInfoModalRodoviarioPedagioDisp> comprovantes(final int quantidade) {
        final List<MDFInfoModalRodoviarioPedagioDisp> comprovantes = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            final MDFInfoModalRodoviarioPedagioDisp comprovante = FabricaDeObjetosFakeMDFe.getMDFInfoModalRodoviarioPedagioDisp();
            comprovante.setNumeroComprovante(numero(i));
            comprovantes.add(comprovante);
        }
        return comprovantes;
    }

    private static String numero(final int i) {
        return String.valueOf(5000000000L + i);
    }

    @Test
    void deveImprimirTracaoEReboque() throws Exception {
        final MDFInfoModalRodoviarioVeiculoReboque reboque = FabricaDeObjetosFakeMDFe.getMDFInfoModalRodoviarioVeiculoReboque();
        reboque.setPlaca("ABC1D23");
        this.rodoviario.setVeiculoReboques(Collections.singletonList(reboque));
        contem("Veículo Placa RNTRC", "MTX5K56 55555555 ABC1D23 55555555");
    }

    @Test
    void deveUsarRntrcDoEmitenteSemProprietario() throws Exception {
        this.rodoviario.getVeiculoTracao().setProprietario(null);
        contem("MTX5K56 87654321");
    }

    @Test
    void deveImprimirCondutores() throws Exception {
        this.rodoviario.getVeiculoTracao().setCondutor(Arrays.asList(condutor("11111111111", "CONDUTOR UM"), condutor("22222222222", "CONDUTOR DOIS"),
                condutor("33333333333", "CONDUTOR TRES")));
        contem("Condutor CPF Nome", "111.111.111-11 CONDUTOR UM", "222.222.222-22 CONDUTOR DOIS", "333.333.333-33 CONDUTOR TRES");
    }

    @Test
    void deveImprimirValePedagioComCpfDoResponsavel() throws Exception {
        contem("Vale Pedágio Responsável CNPJ Fornecedor CNPJ N° Comprovante", "999.999.999-99 99.999.999/9999-99 999999");
    }

    @Test
    void deveImprimirValePedagioComCnpjDoResponsavel() throws Exception {
        final MDFInfoModalRodoviarioPedagioDisp comprovante = new MDFInfoModalRodoviarioPedagioDisp();
        comprovante.setCnpjFornecedora("88888888888888");
        comprovante.setCnpjPagadora("77777777777777");
        this.rodoviario.getMdfInfoModalRodoviarioANTT().getValePedagio().setDispositivos(Collections.singletonList(comprovante));
        contem("77.777.777/7777-77 88.888.888/8888-88");
    }

    @Test
    void deveUsarOEmitenteComoResponsavelDoValePedagioNaoInformado() throws Exception {
        final MDFInfoModalRodoviarioPedagioDisp comprovante = new MDFInfoModalRodoviarioPedagioDisp();
        comprovante.setCnpjFornecedora("88888888888888");
        this.rodoviario.getMdfInfoModalRodoviarioANTT().getValePedagio().setDispositivos(Collections.singletonList(comprovante));
        contem("99.999.999/9999-99 88.888.888/8888-88");
    }

    @Test
    void devePaginarSemPerderComprovantes() throws Exception {
        this.rodoviario.getMdfInfoModalRodoviarioANTT().getValePedagio().setDispositivos(comprovantes(200));
        final List<String> folhas = DamdfeTexto.folhas(this.manifesto);
        Assertions.assertTrue(folhas.size() > 1);
        for (int i = 0; i < folhas.size(); i++) {
            Assertions.assertTrue(folhas.get(i).contains("Número 123654"));
            Assertions.assertTrue(folhas.get(i).contains("FL " + (i + 1) + "/" + folhas.size()));
            Assertions.assertTrue(folhas.get(i).contains("N° Comprovante"));
        }
        final String texto = String.join(" ", folhas);
        for (int i = 0; i < 200; i++) {
            Assertions.assertEquals(1, StringUtils.countMatches(texto, numero(i)), numero(i));
        }
        Assertions.assertEquals(1, StringUtils.countMatches(texto, "Observações"));
    }

    @Test
    void deveImprimirObservacoes() throws Exception {
        contem("Observações XSSWERTYUIPPASDSDSAFHG PIUYTRDFBJKLMNHYUIKJNBVFCVG");
    }

    @Test
    void devePaginarObservacoesLongas() throws Exception {
        final StringBuilder observacoes = new StringBuilder();
        for (int i = 0; i < 700; i++) {
            observacoes.append(i % 7 == 0 ? "\n" : " ").append("x").append(10000 + i);
        }
        final String xml = this.manifesto.toString().replace("PIUYTRDFBJKLMNHYUIKJNBVFCVG", observacoes);
        final List<String> folhas = DamdfeTexto.folhas(new MDFGeraDamdfe().gerar(xml, null));
        Assertions.assertTrue(folhas.size() > 1);
        final String texto = String.join(" ", folhas);
        for (int i = 0; i < 700; i++) {
            Assertions.assertEquals(1, StringUtils.countMatches(texto, "x" + (10000 + i)));
        }
    }

    @Test
    void deveManterNomeLongoDoCondutorInteiro() throws Exception {
        final String nome = StringUtils.repeat("NOME GRANDE ", 5).trim();
        this.rodoviario.getVeiculoTracao().setCondutor(Collections.nCopies(10, condutor("11111111111", nome)));
        Assertions.assertEquals(10, StringUtils.countMatches(DamdfeTexto.texto(this.manifesto), "111.111.111-11 " + nome));
    }

    @Test
    void deveGerarSemGruposOpcionais() throws Exception {
        final String xml = this.manifesto.toString().replaceAll("<infANTT>.*</infANTT>", "").replaceAll("<veicReboque>.*</veicReboque>", "")
                .replaceAll("<prop>.*?</prop>", "").replaceAll("<infAdic>.*</infAdic>", "");
        final String texto = String.join(" ", DamdfeTexto.folhas(new MDFGeraDamdfe().gerar(xml, null)));
        Assertions.assertTrue(texto.contains("MTX5K56"));
        Assertions.assertFalse(texto.contains("null"));
    }
}
