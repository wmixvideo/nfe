package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalIBSTest {

    @Test
    public void naoDevePermitirIbsUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBS();
            objeto.setIbsUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIbsMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBS();
            objeto.setIbsMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBS().setValorIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBS();
            objeto.setValorIBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><gIBSUF><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSUF>100.00</vIBSUF></gIBSUF><gIBSMun><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSMun>100.00</vIBSMun></gIBSMun><vIBS>100.00</vIBS></gIBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalIBS().toString());
    }
}
