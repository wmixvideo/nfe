package com.fincatto.documentofiscal.nfe400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFIndicadorTributoEstornoPerdaTest {

    @Test
    public void deveRepresentarOCodigoCorretamente() {
        Assertions.assertEquals("1", NFIndicadorTributoEstornoPerda.IBS_CBS.getCodigo());
        Assertions.assertEquals("2", NFIndicadorTributoEstornoPerda.ICMS.getCodigo());
        Assertions.assertEquals("3", NFIndicadorTributoEstornoPerda.IBS_CBS_ICMS.getCodigo());
    }

    @Test
    public void deveObterPeloCodigoCorretamente() {
        for (final NFIndicadorTributoEstornoPerda tipo : NFIndicadorTributoEstornoPerda.values()) {
            Assertions.assertEquals(tipo, NFIndicadorTributoEstornoPerda.valueOfCodigo(tipo.getCodigo()));
        }
    }

    @Test
    public void deveObterNuloCasoNaoExistaCodigo() {
        Assertions.assertNull(NFIndicadorTributoEstornoPerda.valueOfCodigo("4"));
    }

    @Test
    public void deveRetornarStringficadoCorretamente() {
        Assertions.assertEquals("1 - IBS/CBS", NFIndicadorTributoEstornoPerda.IBS_CBS.toString());
    }
}
