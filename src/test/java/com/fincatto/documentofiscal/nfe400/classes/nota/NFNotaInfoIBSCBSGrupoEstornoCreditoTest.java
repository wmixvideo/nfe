package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * NT 2025.002 v1.60 - dPerda (UB118a) no gEstornoCred do item.
 */
public class NFNotaInfoIBSCBSGrupoEstornoCreditoTest {

    private static NFNotaInfoIBSCBSGrupoEstornoCredito estorno() {
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = new NFNotaInfoIBSCBSGrupoEstornoCredito();
        estorno.setValorIbsEstornado(new BigDecimal("1.50"));
        estorno.setValorCbsEstornado(new BigDecimal("2.50"));
        return estorno;
    }

    @Test
    public void deveGerarDPerdaAposValores() {
        final NFNotaInfoIBSCBSGrupoEstornoCredito estorno = estorno();
        estorno.setDataPerda(LocalDate.of(2026, 11, 30));
        Assertions.assertEquals("<NFNotaInfoIBSCBSGrupoEstornoCredito><vIBSEstCred>1.50</vIBSEstCred><vCBSEstCred>2.50</vCBSEstCred><dPerda>2026-11-30</dPerda></NFNotaInfoIBSCBSGrupoEstornoCredito>", estorno.toString());
    }

    @Test
    public void naoDeveGerarDPerdaQuandoNulo() {
        Assertions.assertEquals("<NFNotaInfoIBSCBSGrupoEstornoCredito><vIBSEstCred>1.50</vIBSEstCred><vCBSEstCred>2.50</vCBSEstCred></NFNotaInfoIBSCBSGrupoEstornoCredito>", estorno().toString());
    }

    @Test
    public void deveLerDPerda() throws Exception {
        final NFNotaInfoIBSCBSGrupoEstornoCredito lido = new DFPersister().read(NFNotaInfoIBSCBSGrupoEstornoCredito.class, "<gEstornoCred><vIBSEstCred>1.50</vIBSEstCred><vCBSEstCred>2.50</vCBSEstCred><dPerda>2026-11-30</dPerda></gEstornoCred>");
        Assertions.assertEquals(LocalDate.of(2026, 11, 30), lido.getDataPerda());
    }
}
