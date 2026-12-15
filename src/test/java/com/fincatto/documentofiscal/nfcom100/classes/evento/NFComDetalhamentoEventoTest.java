package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComDetalhamentoEventoTest {

    @Test
    public void naoDevePermitirVersaoEventoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComDetalhamentoEvento().setVersaoEvento("2.00"));
    }

    @Test
    public void naoDevePermitirVersaoEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComDetalhamentoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComDetalhamentoEvento();
            objeto.setVersaoEvento(null);
            objeto.toString();
        });
    }
}
