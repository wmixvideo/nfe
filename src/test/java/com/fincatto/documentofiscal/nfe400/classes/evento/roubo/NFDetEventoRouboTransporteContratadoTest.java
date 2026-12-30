package com.fincatto.documentofiscal.nfe400.classes.evento.roubo;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoRouboTransporteContratadoTest {

    @Test
    public void naoDevePermitirQuantidadeOuUnidadeForaDoPadrao() {
        final NFDetGrupoControleEstoquePerecimento controle = new NFDetGrupoControleEstoquePerecimento();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadePerecimento(new BigDecimal("100000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadePerecimento(new BigDecimal("1.00001")));
        Assertions.assertThrows(IllegalStateException.class, () -> controle.setUnidadePerecimento("1234567"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoquePerecimento controle = new NFDetGrupoControleEstoquePerecimento();
        controle.setQuantidadePerecimento(new BigDecimal("1"));
        controle.setUnidadePerecimento("UN");
        final NFDetGrupoPerecimento grupo = new NFDetGrupoPerecimento();
        grupo.setNumeroItem(1);
        grupo.setValorIBS(new BigDecimal("1"));
        grupo.setValorCBS(new BigDecimal("2"));
        grupo.setGrupoControleEstoquePerecimento(controle);

        final NFDetEventoRouboTransporteContratado detEvento = new NFDetEventoRouboTransporteContratado();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Perecimento, perda, roubo ou furto durante o transporte contratado pelo adquirente");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposPerecimento(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Perecimento, perda, roubo ou furto durante o transporte contratado pelo adquirente</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><gPerecimento nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qPerecimento>1.0000</qPerecimento><uPerecimento>UN</uPerecimento></gControleEstoque></gPerecimento></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211124", detEvento.toString());
    }
}
