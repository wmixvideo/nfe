package com.fincatto.documentofiscal.nfe400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFCodigoOperacaoContranotaTest {

    @Test
    public void deveRepresentarOCodigoCorretamente() {
        Assertions.assertEquals("1", NFCodigoOperacaoContranota.CONTRANOTA_FIXACAO.getCodigo());
        Assertions.assertEquals("2", NFCodigoOperacaoContranota.CONTRANOTA_SIMPLES.getCodigo());
        Assertions.assertEquals("3", NFCodigoOperacaoContranota.ENTRADA_COMPLEMENTACAO.getCodigo());
        Assertions.assertEquals("4", NFCodigoOperacaoContranota.ENTRADA_SEM_NOTA_PRODUTOR.getCodigo());
        Assertions.assertEquals("5", NFCodigoOperacaoContranota.ENTRADA_COM_NOTA_POSTERIOR_PRODUTOR.getCodigo());
    }

    @Test
    public void deveObterPeloCodigoCorretamente() {
        for (final NFCodigoOperacaoContranota tipo : NFCodigoOperacaoContranota.values()) {
            Assertions.assertEquals(tipo, NFCodigoOperacaoContranota.valueOfCodigo(tipo.getCodigo()));
        }
    }

    @Test
    public void deveObterNuloCasoNaoExistaCodigo() {
        Assertions.assertNull(NFCodigoOperacaoContranota.valueOfCodigo("6"));
    }

    @Test
    public void deveRetornarStringficadoCorretamente() {
        Assertions.assertEquals("1 - Contranota de fixação", NFCodigoOperacaoContranota.CONTRANOTA_FIXACAO.toString());
    }
}
