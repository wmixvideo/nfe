package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalIBSMunicipioTest {

    @Test
    public void naoDevePermitirValorDiferimentoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSMunicipio().setValorDiferimento(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDiferimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSMunicipio objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSMunicipio();
            objeto.setValorDiferimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSMunicipio().setValorDevolucaoTributo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorDevolucaoTributoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSMunicipio objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSMunicipio();
            objeto.setValorDevolucaoTributo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalIBSMunicipio().setValorIBSMunicipio(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalIBSMunicipio objeto = FabricaDeObjetosFakeNFCom.getNFComTotalIBSMunicipio();
            objeto.setValorIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSMun xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vDif>100.00</vDif><vDevTrib>100.00</vDevTrib><vIBSMun>100.00</vIBSMun></gIBSMun>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalIBSMunicipio().toString());
    }
}
