package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComCBSSimplesNacionalTest {

    @Test
    public void naoDevePermitirAliquotaCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBSSimplesNacional().setAliquotaCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBSSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComCBSSimplesNacional();
            objeto.setAliquotaCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBSSimplesNacional().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBSSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComCBSSimplesNacional();
            objeto.setValorCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gCBSSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pCBSSN>17.50</pCBSSN><vCBSSN>100.00</vCBSSN></gCBSSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComCBSSimplesNacional().toString());
    }
}
