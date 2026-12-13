package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalEstornoCreditoTest {

    @Test
    public void naoDevePermitirValorIBSEstornadoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalEstornoCredito().setValorIBSEstornado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSEstornadoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalEstornoCredito objeto = FabricaDeObjetosFakeNFCom.getNFComTotalEstornoCredito();
            objeto.setValorIBSEstornado(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSEstornadoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalEstornoCredito().setValorCBSEstornado(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSEstornadoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalEstornoCredito objeto = FabricaDeObjetosFakeNFCom.getNFComTotalEstornoCredito();
            objeto.setValorCBSEstornado(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gEstornoCred xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vIBSEstCred>100.00</vIBSEstCred><vCBSEstCred>100.00</vCBSEstCred></gEstornoCred>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalEstornoCredito().toString());
    }
}
