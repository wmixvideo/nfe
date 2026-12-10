package com.fincatto.documentofiscal.nfe400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * NT 2025.002 v1.60 - indRefPerda (VC04).
 */
public class NFIndicadorReferenciaPerdaTest {

    @Test
    public void deveRepresentarOCodigoCorretamente() {
        Assertions.assertEquals("1", NFIndicadorReferenciaPerda.IBS_CBS.getCodigo());
        Assertions.assertEquals("2", NFIndicadorReferenciaPerda.ICMS.getCodigo());
        Assertions.assertEquals("3", NFIndicadorReferenciaPerda.IBS_CBS_E_ICMS.getCodigo());
    }

    @Test
    public void deveObterTipoApartirDoSeuCodigo() {
        Assertions.assertEquals(NFIndicadorReferenciaPerda.IBS_CBS, NFIndicadorReferenciaPerda.valueOfCodigo("1"));
        Assertions.assertEquals(NFIndicadorReferenciaPerda.ICMS, NFIndicadorReferenciaPerda.valueOfCodigo("2"));
        Assertions.assertEquals(NFIndicadorReferenciaPerda.IBS_CBS_E_ICMS, NFIndicadorReferenciaPerda.valueOfCodigo("3"));
        Assertions.assertNull(NFIndicadorReferenciaPerda.valueOfCodigo("9"));
    }

    @Test
    public void deveRepresentarODescricaoNoToString() {
        Assertions.assertEquals("3 - IBS/CBS e ICMS", NFIndicadorReferenciaPerda.IBS_CBS_E_ICMS.toString());
        Assertions.assertEquals("IBS/CBS", NFIndicadorReferenciaPerda.IBS_CBS.getDescricao());
    }
}
