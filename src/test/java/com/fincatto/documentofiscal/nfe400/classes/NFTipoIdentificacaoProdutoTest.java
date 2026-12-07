package com.fincatto.documentofiscal.nfe400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFTipoIdentificacaoProdutoTest {

    @Test
    public void deveRepresentarOCodigoCorretamente() {
        Assertions.assertEquals("01", NFTipoIdentificacaoProduto.RENAVAM.getCodigo());
        Assertions.assertEquals("02", NFTipoIdentificacaoProduto.TIE_PRPM.getCodigo());
        Assertions.assertEquals("03", NFTipoIdentificacaoProduto.RAB.getCodigo());
        Assertions.assertEquals("04", NFTipoIdentificacaoProduto.IMEI.getCodigo());
        Assertions.assertEquals("05", NFTipoIdentificacaoProduto.NUMERO_SERIE.getCodigo());
        Assertions.assertEquals("90", NFTipoIdentificacaoProduto.RASTREAMENTO_FABRICANTE_ORGAO.getCodigo());
        Assertions.assertEquals("91", NFTipoIdentificacaoProduto.OUTRA_FORMA_COMPROVACAO.getCodigo());
        Assertions.assertEquals("99", NFTipoIdentificacaoProduto.SEM_CONTROLE_IDENTIFICACAO.getCodigo());
    }

    @Test
    public void deveObterPeloCodigoCorretamente() {
        for (final NFTipoIdentificacaoProduto tipo : NFTipoIdentificacaoProduto.values()) {
            Assertions.assertEquals(tipo, NFTipoIdentificacaoProduto.valueOfCodigo(tipo.getCodigo()));
        }
    }

    @Test
    public void deveObterNuloCasoNaoExistaCodigo() {
        Assertions.assertNull(NFTipoIdentificacaoProduto.valueOfCodigo("06"));
    }

    @Test
    public void deveRetornarStringficadoCorretamente() {
        Assertions.assertEquals("01 - RENAVAM", NFTipoIdentificacaoProduto.RENAVAM.toString());
    }
}
