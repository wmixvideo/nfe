package com.fincatto.documentofiscal.cte400.utils;

import com.fincatto.documentofiscal.cte400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.cte400.classes.nota.CTeNota;
import com.fincatto.documentofiscal.cte400.classes.nota.CTeNotaInfo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CTeGeraChaveTest {

    @Test
    void deveGerarChaveComCPFDoEmitente() {
        final CTeNotaInfo info = FabricaDeObjetosFake.getCTeNotaInfo();
        info.getIdentificacao().setSerie(920);
        info.getEmitente().setCnpj(null);
        info.getEmitente().setCpf("52998224725");
        final CTeNota nota = new CTeNota();
        nota.setCteNotaInfo(info);
        Assertions.assertEquals("42180100052998224725579200000001231678901236", new CTeGeraChave(nota).getChaveAcesso());
    }

    @Test
    void naoDeveGerarChaveSemCNPJeSemCPFDoEmitente() {
        final CTeNotaInfo info = FabricaDeObjetosFake.getCTeNotaInfo();
        info.getEmitente().setCnpj(null);
        final CTeNota nota = new CTeNota();
        nota.setCteNotaInfo(info);
        final CTeGeraChave geraChave = new CTeGeraChave(nota);
        Assertions.assertThrows(IllegalStateException.class, geraChave::getChaveAcesso);
    }
}
