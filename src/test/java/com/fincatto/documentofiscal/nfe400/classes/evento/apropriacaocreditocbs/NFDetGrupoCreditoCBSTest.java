package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFDetGrupoCreditoCBSTest {

    @Test
    public void naoDevePermitirNumeroItemComTamanhoInvalido() {
        final NFDetGrupoCreditoCBS grupo = new NFDetGrupoCreditoCBS();
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setNumeroItem(1000));
        grupo.setNumeroItem(990);
        Assertions.assertEquals(990, grupo.getNumeroItem());
    }

    @Test
    public void naoDevePermitirValorCreditoCBSComTamanhoOuCasasDecimaisInvalidos() {
        final NFDetGrupoCreditoCBS grupo = new NFDetGrupoCreditoCBS();
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorCreditoCBS(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorCreditoCBS(new BigDecimal("1.001")));
        grupo.setValorCreditoCBS(new BigDecimal("9999999999999.99"));
        Assertions.assertEquals("9999999999999.99", grupo.getValorCreditoCBS());
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecido() {
        final NFDetGrupoCreditoCBS grupo = new NFDetGrupoCreditoCBS();
        grupo.setNumeroItem(1);
        grupo.setValorCreditoCBS(new BigDecimal("12.5"));
        Assertions.assertEquals("<gCreditoCBS nItem=\"1\"><vCredCBS>12.50</vCredCBS></gCreditoCBS>", grupo.toString());
    }
}
