package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocredito;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFDetGrupoCreditoPresumidoTest {

    @Test
    public void deveExigirCodigoCreditoPresumidoComExatamenteDoisDigitos() {
        final NFDetGrupoCreditoPresumido grupo = new NFDetGrupoCreditoPresumido();
        Assertions.assertThrows(IllegalStateException.class, () -> grupo.setCodigoClassicacaoCreditoPresumido("1"));
        Assertions.assertThrows(IllegalStateException.class, () -> grupo.setCodigoClassicacaoCreditoPresumido("123"));
        Assertions.assertThrows(IllegalStateException.class, () -> grupo.setCodigoClassicacaoCreditoPresumido("A1"));
        grupo.setCodigoClassicacaoCreditoPresumido("01");
        Assertions.assertEquals("01", grupo.getCodigoClassicacaoCreditoPresumido());
    }

    @Test
    public void naoDevePermitirValoresForaDoPadrao() {
        final NFDetGrupoCreditoPresumido grupo = new NFDetGrupoCreditoPresumido();
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorBaseCalculo(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorBaseCalculo(new BigDecimal("1.001")));
        final NFDetGrupoImpostoCreditoPresumido imposto = new NFDetGrupoImpostoCreditoPresumido();
        Assertions.assertThrows(NumberFormatException.class, () -> imposto.setPercentual(new BigDecimal("1000")));
        Assertions.assertThrows(NumberFormatException.class, () -> imposto.setPercentual(new BigDecimal("1.00001")));
    }

    @Test
    public void naoDeveGerarGruposOpcionaisQuandoNulos() {
        final NFDetGrupoCreditoPresumido grupo = new NFDetGrupoCreditoPresumido();
        grupo.setNumeroItem(1);
        grupo.setValorBaseCalculo(new BigDecimal("100"));
        grupo.setCodigoClassicacaoCreditoPresumido("01");
        Assertions.assertEquals("<gCredPresOper nItem=\"1\"><vBCCredPres>100.00</vBCCredPres><cCredPres>01</cCredPres></gCredPresOper>", grupo.toString());
    }
}
