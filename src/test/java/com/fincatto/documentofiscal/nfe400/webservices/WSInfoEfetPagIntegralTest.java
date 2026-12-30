package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.infoefetivopagamento.NFInfoEventoInfoEfetPagIntegral;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSInfoEfetPagIntegralTest {

    private static final String CHAVE = "42250199999999000191550010000001231000000010";

    @Test
    public void deveManterEmitenteComoAutorQuandoNaoInformado() {
        final WSInfoEfetPagIntegral ws = new WSInfoEfetPagIntegral(new NFeConfigFake(), null);
        final NFInfoEventoInfoEfetPagIntegral infoEvento = ws.adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, 1)
                .gerarDadosXml().getEvento().get(0).getInfoEvento();
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_EMITENTE, infoEvento.getDetalhesEvento().getTipoAutor());
        Assertions.assertEquals("99999999000191", infoEvento.getCnpj());
    }

    @Test
    public void devePermitirDestinatarioComoAutor() {
        final WSInfoEfetPagIntegral ws = new WSInfoEfetPagIntegral(new NFeConfigFake(), null);
        final NFInfoEventoInfoEfetPagIntegral infoEvento = ws
                .adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, 1, "12345678000195", NFEventoTipoAutor.EMPRESA_DESTINADA)
                .gerarDadosXml().getEvento().get(0).getInfoEvento();
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_DESTINADA, infoEvento.getDetalhesEvento().getTipoAutor());
        Assertions.assertEquals("12345678000195", infoEvento.getCnpj());
        Assertions.assertNull(infoEvento.getCpf());
    }

    @Test
    public void naoDevePermitirAutorDiferenteDeEmitenteOuDestinatario() {
        final WSInfoEfetPagIntegral ws = new WSInfoEfetPagIntegral(new NFeConfigFake(), null);
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> ws.adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, 1, "12345678000195", NFEventoTipoAutor.FISCO));
    }
}
