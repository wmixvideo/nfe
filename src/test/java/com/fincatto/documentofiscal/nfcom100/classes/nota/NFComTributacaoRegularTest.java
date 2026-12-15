package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTributacaoRegularTest {


    @Test
    public void naoDevePermitirSituacaoTributariaRegularNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setSituacaoTributariaRegular(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirClassificacaoTributariaRegularComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTributacaoRegular().setClassificacaoTributariaRegular("1234567"));
    }

    @Test
    public void naoDevePermitirClassificacaoTributariaRegularNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setClassificacaoTributariaRegular(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setAliquotaEfetivaRegularIBSUF(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setAliquotaEfetivaRegularIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoRegularIBSUFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setValorTributoRegularIBSUF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoRegularIBSUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setValorTributoRegularIBSUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setAliquotaEfetivaRegularIBSMunicipio(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setAliquotaEfetivaRegularIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoRegularIBSMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setValorTributoRegularIBSMunicipio(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoRegularIBSMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setValorTributoRegularIBSMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setAliquotaEfetivaRegularCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setAliquotaEfetivaRegularCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoRegularCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoRegular().setValorTributoRegularCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoRegularCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoRegular objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular();
            objeto.setValorTributoRegularCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTribRegular xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CSTReg>000</CSTReg><cClassTribReg>123456</cClassTribReg><pAliqEfetRegIBSUF>17.50</pAliqEfetRegIBSUF><vTribRegIBSUF>100.00</vTribRegIBSUF><pAliqEfetRegIBSMun>17.50</pAliqEfetRegIBSMun><vTribRegIBSMun>100.00</vTribRegIBSMun><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gTribRegular>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular().toString());
    }
}
