package com.fincatto.documentofiscal.nfe400.classes.evento;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFEventoTipoAutorTest {

    @Test
    public void devePermitirEmitenteOuDestinatarioNoEventoDeEfetivoPagamentoIntegral() {
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_EMITENTE, "112110");
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_DESTINADA, "112110");
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.FISCO, "112110"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(null, "112110"));
    }

    @Test
    public void devePermitirApenasEmitenteNoEventoDeAtualizacaoDaDataDePrevisaoDeEntrega() {
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_EMITENTE, "112150");
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_DESTINADA, "112150"));
    }

    @Test
    public void deveManterAValidacaoDoEventoDeConsumoPessoal() {
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_DESTINADA, "211120");
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.RFB, "211120"));
    }

    @Test
    public void devePermitirEmitenteOuDestinatarioNoEventoDeApropriacaoDeCreditoDeCBSEmDevolucao() {
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_EMITENTE, "211122");
        NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.EMPRESA_DESTINADA, "211122");
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(NFEventoTipoAutor.FISCO, "211122"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFEventoTipoAutor.validaTipoAutorEvento(null, "211122"));
    }

    @Test
    public void deveObterTipoApartirDoSeuCodigo() {
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_SUCESSORA, NFEventoTipoAutor.valueOfCodigo("8"));
        Assertions.assertNull(NFEventoTipoAutor.valueOfCodigo("4"));
    }
}
