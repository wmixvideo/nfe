package com.fincatto.documentofiscal.cte400.classes.nota;

import com.fincatto.documentofiscal.cte400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CTeNotaInfoIdeGrupoMultaJurosTest {

    private static final String CHAVE = "42180112345678000190570010000001231234567890";
    private static final String XML_ESPERADO = "<gMultaJuros><chCTeRef>" + CHAVE + "</chCTeRef></gMultaJuros>";

    @Test
    public void deveGerarXMLCorretamente() {
        final CTeNotaInfoIdeGrupoMultaJuros grupo = new CTeNotaInfoIdeGrupoMultaJuros();
        grupo.setChaveCTeReferenciado(CHAVE);
        Assertions.assertEquals(XML_ESPERADO, grupo.toString());
    }

    @Test
    public void naoDevePermitirChaveComTamanhoDiferenteDe44() {
        final CTeNotaInfoIdeGrupoMultaJuros grupo = new CTeNotaInfoIdeGrupoMultaJuros();
        Assertions.assertThrows(IllegalStateException.class, () -> grupo.setChaveCTeReferenciado("1234"));
        Assertions.assertThrows(IllegalStateException.class, () -> grupo.setChaveCTeReferenciado(CHAVE + "1"));
    }

    @Test
    public void devePermitirChaveComCNPJAlfanumerico() {
        final String chaveAlfanumerica = "421801AB345678000190570010000001231234567890";
        final CTeNotaInfoIdeGrupoMultaJuros grupo = new CTeNotaInfoIdeGrupoMultaJuros();
        grupo.setChaveCTeReferenciado(chaveAlfanumerica);
        Assertions.assertEquals("<gMultaJuros><chCTeRef>" + chaveAlfanumerica + "</chCTeRef></gMultaJuros>", grupo.toString());
    }

    @Test
    public void deveLerXMLGerado() throws Exception {
        final CTeNotaInfoIdeGrupoMultaJuros grupo = new DFPersister().read(CTeNotaInfoIdeGrupoMultaJuros.class, XML_ESPERADO);
        Assertions.assertEquals(CHAVE, grupo.getChaveCTeReferenciado());
    }

    @Test
    public void deveGerarGrupoMultaJurosNoFimDaIdentificacao() {
        final CTeNotaInfoIdentificacao identificacao = FabricaDeObjetosFake.getInfoIdentificador();
        identificacao.setGrupoCompraGovernamental(FabricaDeObjetosFake.getGrupoCompraGovernamental());
        identificacao.setTpPagAnt("1");
        final CTeNotaInfoIdeGrupoMultaJuros grupo = new CTeNotaInfoIdeGrupoMultaJuros();
        grupo.setChaveCTeReferenciado(CHAVE);
        identificacao.setGrupoMultaJuros(grupo);
        final String xml = identificacao.toString();
        Assertions.assertTrue(xml.indexOf("<tpPagAnt>") < xml.indexOf("<gMultaJuros>"));
        Assertions.assertTrue(xml.endsWith(XML_ESPERADO + "</ide>"));
    }

    @Test
    public void naoDeveGerarGrupoMultaJurosQuandoNulo() {
        final CTeNotaInfoIdentificacao identificacao = FabricaDeObjetosFake.getInfoIdentificador();
        Assertions.assertFalse(identificacao.toString().contains("gMultaJuros"));
    }
}
