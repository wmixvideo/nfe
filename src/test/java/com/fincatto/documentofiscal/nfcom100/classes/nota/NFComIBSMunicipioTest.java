package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComIBSMunicipioTest {

    @Test
    public void naoDevePermitirAliquotaIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSMunicipio().setAliquotaIBSMunicipio(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSMunicipio objeto = FabricaDeObjetosFakeNFCom.getNFComIBSMunicipio();
            objeto.setAliquotaIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComIBSMunicipio().setValorIBSMunicipio(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComIBSMunicipio objeto = FabricaDeObjetosFakeNFCom.getNFComIBSMunicipio();
            objeto.setValorIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSMun xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pIBSMun>17.50</pIBSMun><gDif><pDif>17.50</pDif><vDif>100.00</vDif></gDif><gDevTrib><pDevTrib>17.50</pDevTrib><vDevTrib>100.00</vDevTrib></gDevTrib><gRed><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed><vIBSMun>100.00</vIBSMun></gIBSMun>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComIBSMunicipio().toString());
    }
}
