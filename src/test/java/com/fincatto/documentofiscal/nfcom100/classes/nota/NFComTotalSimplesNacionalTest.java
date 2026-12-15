package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalSimplesNacionalTest {

    @Test
    public void naoDevePermitirValorIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalSimplesNacional().setValorIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTotalSimplesNacional();
            objeto.setValorIBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalSimplesNacional().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTotalSimplesNacional();
            objeto.setValorCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTribSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vIBSSN>100.00</vIBSSN><vCBSSN>100.00</vCBSSN></gTribSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalSimplesNacional().toString());
    }
}
