package com.fincatto.documentofiscal.cte400.webservices;

import com.fincatto.documentofiscal.cte400.CTeConfigFake;
import com.fincatto.documentofiscal.cte400.classes.evento.cancelamento.CTeEnviaEventoCancelamento;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class WSRecepcaoEventoTest {

    @Test
    public void deveUsarCPFDaChaveComoAutorDoEvento() throws Exception {
        final String xml = gerarCancelamento("43261100052998224725579200000000011000000010");
        Assertions.assertTrue(xml.contains("<CPF>52998224725</CPF><chCTe>"), xml);
        Assertions.assertFalse(xml.contains("<CNPJ>"), xml);
    }

    @Test
    public void deveUsarCNPJDaChaveComoAutorDoEvento() throws Exception {
        final String xml = gerarCancelamento("43261112345678000195570010000000011000000010");
        Assertions.assertTrue(xml.contains("<CNPJ>12345678000195</CNPJ><chCTe>"), xml);
        Assertions.assertFalse(xml.contains("<CPF>"), xml);
    }

    private static String gerarCancelamento(final String chave) throws Exception {
        final CTeEnviaEventoCancelamento cancelamento = new CTeEnviaEventoCancelamento();
        cancelamento.setDescricaoEvento("Cancelamento");
        cancelamento.setJustificativa("Justificativa de teste");
        cancelamento.setProtocoloAutorizacao("143260000000001");
        return new WSCancelamento(new CTeConfigFake(), null).gerarEvento(chave, new BigDecimal("4.00"), cancelamento, "110111", null, 1).toString();
    }
}
