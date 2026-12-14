package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.classes.NFTipoIdentificacaoProduto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFNotaInfoItemProdutoIdentificacaoTest {

    @Test
    public void naoDevePermitirCodigoForaDoTamanho() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigo("1"));
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigo("123456789012345678901234567890123456789012345678901"));
        identificacao.setCodigo("12");
        identificacao.setCodigo("12345678901234567890123456789012345678901234567890");
    }

    @Test
    public void naoDevePermitirIndicadorAutomotorInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemProdutoIdentificacao().setIndicadorAutomotor("2"));
    }

    @Test
    public void naoDeveGerarCamposOpcionaisNulos() {
        Assertions.assertEquals("<NFNotaInfoItemProdutoIdentificacao/>", new NFNotaInfoItemProdutoIdentificacao().toString());
    }

    @Test
    public void deveGerarXMLNaOrdemDoXSD() {
        Assertions.assertEquals("<NFNotaInfoItemProdutoIdentificacao><tpIdentProd>01</tpIdentProd><cIdentProd>ABC1234567</cIdentProd><indAutomotor>1</indAutomotor></NFNotaInfoItemProdutoIdentificacao>", getIdentificacao().toString());
    }

    static NFNotaInfoItemProdutoIdentificacao getIdentificacao() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        identificacao.setTipo(NFTipoIdentificacaoProduto.RENAVAM);
        identificacao.setCodigo("ABC1234567");
        identificacao.setIndicadorAutomotor("1");
        return identificacao;
    }
}
