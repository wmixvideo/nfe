package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorReferenciaPerda;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * NT 2025.002 v1.60 - indRefPerda (VC04) no DFeReferenciado.
 */
public class NFNotaInfoDFeReferenciadoTest {

    static final String CHAVE = "42261212345678000195550010000000011000000010";

    static NFNotaInfoDFeReferenciado dfeReferenciado() {
        final NFNotaInfoDFeReferenciado dfeReferenciado = new NFNotaInfoDFeReferenciado();
        dfeReferenciado.setChaveAcesso(CHAVE);
        dfeReferenciado.setNItem(1);
        return dfeReferenciado;
    }

    @Test
    public void deveGerarIndRefPerdaAposNItem() {
        final NFNotaInfoDFeReferenciado dfeReferenciado = dfeReferenciado();
        dfeReferenciado.setIndicadorReferenciaPerda(NFIndicadorReferenciaPerda.IBS_CBS);
        Assertions.assertEquals("<NFNotaInfoDFeReferenciado><chaveAcesso>" + CHAVE + "</chaveAcesso><nItem>1</nItem><indRefPerda>1</indRefPerda></NFNotaInfoDFeReferenciado>", dfeReferenciado.toString());
    }

    @Test
    public void naoDeveGerarIndRefPerdaQuandoNulo() {
        Assertions.assertEquals("<NFNotaInfoDFeReferenciado><chaveAcesso>" + CHAVE + "</chaveAcesso><nItem>1</nItem></NFNotaInfoDFeReferenciado>", dfeReferenciado().toString());
    }

    @Test
    public void deveLerIndRefPerda() throws Exception {
        final NFNotaInfoDFeReferenciado lido = new DFPersister().read(NFNotaInfoDFeReferenciado.class, "<DFeReferenciado><chaveAcesso>" + CHAVE + "</chaveAcesso><indRefPerda>3</indRefPerda></DFeReferenciado>");
        Assertions.assertEquals(NFIndicadorReferenciaPerda.IBS_CBS_E_ICMS, lido.getIndicadorReferenciaPerda());
    }
}
