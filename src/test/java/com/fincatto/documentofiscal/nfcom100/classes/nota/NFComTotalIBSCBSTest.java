package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalIBSCBSTest {

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSCBS().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSCBS();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIbsNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSCBS();
            objeto.setIbs(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCbsNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSCBS();
            objeto.setCbs(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<IBSCBSTot xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBCIBSCBS>100.00</vBCIBSCBS><gIBS><gIBSUF><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSUF>100.00</vIBSUF></gIBSUF><gIBSMun><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSMun>100.00</vIBSMun></gIBSMun><vIBS>100.00</vIBS></gIBS><gCBS><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vCBS>100.00</vCBS></gCBS><gTribSN><vIBSSN>100.00</vIBSSN><vCBSSN>100.00</vCBSSN></gTribSN><gEstornoCred><vIBSEstCred>100.00</vIBSEstCred><vCBSEstCred>100.00</vCBSEstCred></gEstornoCred></IBSCBSTot>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalIBSCBS().toString());
    }
}
