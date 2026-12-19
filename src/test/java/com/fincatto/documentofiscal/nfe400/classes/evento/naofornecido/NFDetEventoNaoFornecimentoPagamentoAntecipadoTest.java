package com.fincatto.documentofiscal.nfe400.classes.evento.naofornecido;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoNaoFornecimentoPagamentoAntecipadoTest {

    @Test
    public void naoDevePermitirValoresForaDoPadrao() {
        final NFDetGrupoItemNaoFornecido grupo = new NFDetGrupoItemNaoFornecido();
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorIbs(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorCbs(new BigDecimal("1.001")));
        final NFDetGrupoControleEstoqueNaoFornecimento controle = new NFDetGrupoControleEstoqueNaoFornecimento();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeNaoFornecida(new BigDecimal("1.00001")));
        Assertions.assertThrows(IllegalStateException.class, () -> controle.setUnidadeMedidaNaoFornecimento("1234567"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoqueNaoFornecimento controle = new NFDetGrupoControleEstoqueNaoFornecimento();
        controle.setQuantidadeNaoFornecida(new BigDecimal("1"));
        controle.setUnidadeMedidaNaoFornecimento("UN");
        final NFDetGrupoItemNaoFornecido grupo = new NFDetGrupoItemNaoFornecido();
        grupo.setNumeroItem(1);
        grupo.setValorIbs(new BigDecimal("1"));
        grupo.setValorCbs(new BigDecimal("2"));
        grupo.setControleEstoque(controle);

        final NFDetEventoNaoFornecimentoPagamentoAntecipado detEvento = new NFDetEventoNaoFornecimentoPagamentoAntecipado();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Fornecimento n\u00e3o realizado com pagamento antecipado");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_EMITENTE);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposItemNaoInformado(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Fornecimento n\u00e3o realizado com pagamento antecipado</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>1</tpAutor><verAplic>app-1.0</verAplic><gItemNaoFornecido nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qNaoFornecida>1.0000</qNaoFornecida><uNaoFornecida>UN</uNaoFornecida></gControleEstoque></gItemNaoFornecido></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("112140", detEvento.toString());
    }
}
