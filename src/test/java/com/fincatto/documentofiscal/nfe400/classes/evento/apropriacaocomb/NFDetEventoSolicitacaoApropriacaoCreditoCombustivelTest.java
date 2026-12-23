package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocomb;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoSolicitacaoApropriacaoCreditoCombustivelTest {

    @Test
    public void naoDevePermitirQuantidadeOuUnidadeForaDoPadrao() {
        final NFDetGrupoControleEstoque controle = new NFDetGrupoControleEstoque();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeCombustivel(new BigDecimal("100000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeCombustivel(new BigDecimal("1.00001")));
        Assertions.assertThrows(IllegalStateException.class, () -> controle.setUnidadeCombustivel("1234567"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoque controle = new NFDetGrupoControleEstoque();
        controle.setQuantidadeCombustivel(new BigDecimal("1"));
        controle.setUnidadeCombustivel("L");
        final NFDetGrupoConsumoCombustivel grupo = new NFDetGrupoConsumoCombustivel();
        grupo.setNumeroItem(1);
        grupo.setValorIBS(new BigDecimal("1"));
        grupo.setValorCBS(new BigDecimal("2"));
        grupo.setGrupoControleEstoque(controle);

        final NFDetEventoSolicitacaoApropriacaoCreditoCombustivel detEvento = new NFDetEventoSolicitacaoApropriacaoCreditoCombustivel();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito de Combust\u00edvel");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposConsumoCombustivel(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito de Combust\u00edvel</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><gConsumoComb nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qComb>1.0000</qComb><uComb>L</uComb></gControleEstoque></gConsumoComb></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211140", detEvento.toString());
    }
}
