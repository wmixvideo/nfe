package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemProcessoReferenciadoIBSCBSTest {

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciadoIBSCBS().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciadoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciadoIBSCBS().setValorIBSUF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciadoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS();
            objeto.setValorIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciadoIBSCBS().setValorIBSMunicipio(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciadoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS();
            objeto.setValorIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciadoIBSCBS().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciadoIBSCBS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS();
            objeto.setValorCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gIBSCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBC>100.00</vBC><vIBSUF>100.00</vIBSUF><vIBSMun>100.00</vIBSMun><vCBS>100.00</vCBS></gIBSCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS().toString());
    }
}
