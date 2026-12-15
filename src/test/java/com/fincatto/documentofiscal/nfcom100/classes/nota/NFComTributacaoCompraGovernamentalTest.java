package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTributacaoCompraGovernamentalTest {

    @Test
    public void naoDevePermitirAliquotaIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setAliquotaIBSUF(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setAliquotaIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setValorTributoIBSUF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setValorTributoIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setAliquotaIBSMunicipio(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setAliquotaIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setValorTributoIBSMunicipio(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setValorTributoIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setAliquotaCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setAliquotaCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoCompraGovernamental().setValorTributoCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental();
            objeto.setValorTributoCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTribCompraGov xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pAliqIBSUF>17.50</pAliqIBSUF><vTribIBSUF>100.00</vTribIBSUF><pAliqIBSMun>17.50</pAliqIBSMun><vTribIBSMun>100.00</vTribIBSMun><pAliqCBS>17.50</pAliqCBS><vTribCBS>100.00</vTribCBS></gTribCompraGov>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental().toString());
    }
}
