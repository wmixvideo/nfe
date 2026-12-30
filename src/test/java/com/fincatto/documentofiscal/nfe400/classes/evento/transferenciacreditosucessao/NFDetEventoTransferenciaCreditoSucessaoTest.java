package com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFDetEventoTransferenciaCreditoSucessaoTest {

    @Test
    public void deveAceitarApenasIndicadorDeAceitacaoZeroOuUm() {
        final NFDetEventoTransferenciaCreditoSucessao detEvento = new NFDetEventoTransferenciaCreditoSucessao();
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndAceitacao(2));
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndAceitacao(-1));
        detEvento.setIndAceitacao(1);
        Assertions.assertEquals(1, detEvento.getIndAceitacao());
    }

    @Test
    public void deveGerarXmlDoEventoDeIBSValidoNoXSD() throws Exception {
        final String descricao = "Manifesta\u00e7\u00e3o sobre Pedido de Transfer\u00eancia de Cr\u00e9dito de IBS em Opera\u00e7\u00f5es de Sucess\u00e3o";
        final NFDetEventoTransferenciaCreditoSucessao detEvento = this.criaDetEvento(descricao, 0);
        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>" + descricao + "</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>8</tpAutor><verAplic>app-1.0</verAplic><indAceitacao>0</indAceitacao></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("212110", detEvento.toString());
    }

    @Test
    public void deveGerarXmlDoEventoDeCBSValidoNoXSD() throws Exception {
        final String descricao = "Manifesta\u00e7\u00e3o sobre Pedido de Transfer\u00eancia de Cr\u00e9dito de CBS em Opera\u00e7\u00f5es de Sucess\u00e3o";
        final NFDetEventoTransferenciaCreditoSucessao detEvento = this.criaDetEvento(descricao, 1);
        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>" + descricao + "</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>8</tpAutor><verAplic>app-1.0</verAplic><indAceitacao>1</indAceitacao></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("212120", detEvento.toString());
    }

    private NFDetEventoTransferenciaCreditoSucessao criaDetEvento(final String descricao, final int indAceitacao) {
        final NFDetEventoTransferenciaCreditoSucessao detEvento = new NFDetEventoTransferenciaCreditoSucessao();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento(descricao);
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_SUCESSORA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setIndAceitacao(indAceitacao);
        return detEvento;
    }
}
