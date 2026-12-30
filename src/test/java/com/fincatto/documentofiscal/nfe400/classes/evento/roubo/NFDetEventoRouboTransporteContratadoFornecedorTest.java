package com.fincatto.documentofiscal.nfe400.classes.evento.roubo;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoRouboTransporteContratadoFornecedorTest {

    @Test
    public void naoDevePermitirValoresDoControleDeEstoqueForaDoPadrao() {
        final NFDetGrupoControleEstoquePerecimentoFornecedor controle = new NFDetGrupoControleEstoquePerecimentoFornecedor();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setValorIBS(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setValorCBS(new BigDecimal("1.001")));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoquePerecimentoFornecedor controle = new NFDetGrupoControleEstoquePerecimentoFornecedor();
        controle.setQuantidadePerecimento(new BigDecimal("1"));
        controle.setUnidadePerecimento("UN");
        controle.setValorIBS(new BigDecimal("1"));
        controle.setValorCBS(new BigDecimal("2"));
        final NFDetGrupoPerecimentoFornecedor grupo = new NFDetGrupoPerecimentoFornecedor();
        grupo.setNumeroItem(1);
        grupo.setValorIBS(new BigDecimal("1"));
        grupo.setValorCBS(new BigDecimal("2"));
        grupo.setGrupoControleEstoquePerecimento(controle);

        final NFDetEventoRouboTransporteContratadoFornecedor detEvento = new NFDetEventoRouboTransporteContratadoFornecedor();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Perecimento, perda, roubo ou furto durante o transporte contratado pelo fornecedor");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_EMITENTE);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposPerecimento(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Perecimento, perda, roubo ou furto durante o transporte contratado pelo fornecedor</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>1</tpAutor><verAplic>app-1.0</verAplic><gPerecimento nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qPerecimento>1.0000</qPerecimento><uPerecimento>UN</uPerecimento><vIBS>1.00</vIBS><vCBS>2.00</vCBS></gControleEstoque></gPerecimento></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("112130", detEvento.toString());
    }
}
