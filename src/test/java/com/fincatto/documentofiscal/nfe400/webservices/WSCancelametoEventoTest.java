package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.NFAutorizador400;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSCancelametoEventoTest {

    private static final String CHAVE = "42250199999999000191550010000001231000000010";

    @Test
    public void deveCancelarNoAmbienteNacionalOEvento211122() {
        final NFeConfigFake config = new NFeConfigFake();
        final WSCancelametoEvento ws = new WSCancelametoEvento(config, null);
        Assertions.assertEquals(NFAutorizador400.AN.getRecepcaoEventoAN(config.getAmbiente()), ws.getUrlRecepcaoEvento(CHAVE, "211122"));
    }

    @Test
    public void deveCancelarNaSVRSOsDemaisEventos() {
        final NFeConfigFake config = new NFeConfigFake();
        final WSCancelametoEvento ws = new WSCancelametoEvento(config, null);
        final String urlSVRS = NFAutorizador400.SVRS.getRecepcaoEvento(config.getAmbiente());
        Assertions.assertEquals(urlSVRS, ws.getUrlRecepcaoEvento(CHAVE, "211124"));
        Assertions.assertEquals(urlSVRS, ws.getUrlRecepcaoEvento(CHAVE, "112120"));
    }
}
