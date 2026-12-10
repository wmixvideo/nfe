package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.YearMonth;

/**
 * NT 2025.002 v1.60 - competApur (UB106a) no gTransfCred.
 */
public class NFNotaInfoItemImpostoIBSCBSTransfCredTest {

    private static NFNotaInfoItemImpostoIBSCBSTransfCred transfCred() {
        final NFNotaInfoItemImpostoIBSCBSTransfCred transfCred = new NFNotaInfoItemImpostoIBSCBSTransfCred();
        transfCred.setVIBS(new BigDecimal("10.00"));
        transfCred.setVCBS(new BigDecimal("5.00"));
        return transfCred;
    }

    @Test
    public void deveGerarCompetApurAntesDosValores() {
        final NFNotaInfoItemImpostoIBSCBSTransfCred transfCred = transfCred();
        transfCred.setCompetenciaApuracao(YearMonth.of(2026, 12));
        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBSTransfCred><competApur>2026-12</competApur><vIBS>10.00</vIBS><vCBS>5.00</vCBS></NFNotaInfoItemImpostoIBSCBSTransfCred>", transfCred.toString());
    }

    @Test
    public void deveLerCompetApur() throws Exception {
        final NFNotaInfoItemImpostoIBSCBSTransfCred lido = new DFPersister().read(NFNotaInfoItemImpostoIBSCBSTransfCred.class, "<gTransfCred><competApur>2026-12</competApur><vIBS>10.00</vIBS><vCBS>5.00</vCBS></gTransfCred>");
        Assertions.assertEquals(YearMonth.of(2026, 12), lido.getCompetenciaApuracao());
        Assertions.assertEquals("10.00", lido.getVIBS());
    }

    @Test
    public void deveLerTransfCredSemCompetApurDoLeiauteAnterior() throws Exception {
        final NFNotaInfoItemImpostoIBSCBSTransfCred lido = new DFPersister().read(NFNotaInfoItemImpostoIBSCBSTransfCred.class, "<gTransfCred><vIBS>10.00</vIBS><vCBS>5.00</vCBS></gTransfCred>");
        Assertions.assertNull(lido.getCompetenciaApuracao());
        Assertions.assertEquals("5.00", lido.getVCBS());
    }
}
