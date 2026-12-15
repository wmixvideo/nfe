package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComIBSSimplesNacionalTest {

    @Test
    public void naoDevePermitirAliquotaIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSSimplesNacional().setAliquotaIBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaIBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComIBSSimplesNacional();
            objeto.setAliquotaIBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSSimplesNacional().setValorIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComIBSSimplesNacional();
            objeto.setValorIBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pIBSSN>17.50</pIBSSN><vIBSSN>100.00</vIBSSN></gIBSSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComIBSSimplesNacional().toString());
    }
}
