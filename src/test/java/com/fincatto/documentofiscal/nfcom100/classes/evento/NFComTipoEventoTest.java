package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTipoEventoTest {

    @Test
    public void naoDevePermitirDescricaoEventoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTipoEvento().setDescricaoEvento("Canc"));
    }
}
