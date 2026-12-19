package com.fincatto.documentofiscal.nfe400.classes.evento.imobilizacao;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoImobilizacaoItemTest {

    @Test
    public void naoDevePermitirQuantidadeOuUnidadeForaDoPadrao() {
        final NFDetGrupoControleEstoqueImobilizacao controle = new NFDetGrupoControleEstoqueImobilizacao();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeImobilizada(new BigDecimal("100000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeImobilizada(new BigDecimal("1.00001")));
        Assertions.assertThrows(IllegalStateException.class, () -> controle.setUnidadeImobilizada("1234567"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoqueImobilizacao controle = new NFDetGrupoControleEstoqueImobilizacao();
        controle.setQuantidadeImobilizada(new BigDecimal("1"));
        controle.setUnidadeImobilizada("UN");
        final NFDetGrupoImobilizacao grupo = new NFDetGrupoImobilizacao();
        grupo.setNumeroItem(1);
        grupo.setValorIBS(new BigDecimal("1"));
        grupo.setValorCBS(new BigDecimal("2"));
        grupo.setGrupoControleEstoque(controle);

        final NFDetEventoImobilizacaoItem detEvento = new NFDetEventoImobilizacaoItem();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Imobiliza\u00e7\u00e3o de Item");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposImobilizacao(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Imobiliza\u00e7\u00e3o de Item</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><gImobilizacao nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qImobilizado>1.0000</qImobilizado><uImobilizado>UN</uImobilizado></gControleEstoque></gImobilizacao></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211130", detEvento.toString());
    }
}
