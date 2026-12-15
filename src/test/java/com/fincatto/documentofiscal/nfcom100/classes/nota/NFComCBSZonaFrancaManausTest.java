package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComCBSZonaFrancaManausTest {

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBSZonaFrancaManaus().setAliquotaEfetivaRegularCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaRegularCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBSZonaFrancaManaus objeto = FabricaDeObjetosFakeNFCom.getNFComCBSZonaFrancaManaus();
            objeto.setAliquotaEfetivaRegularCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTributoRegularCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCBSZonaFrancaManaus().setValorTributoRegularCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTributoRegularCBSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCBSZonaFrancaManaus objeto = FabricaDeObjetosFakeNFCom.getNFComCBSZonaFrancaManaus();
            objeto.setValorTributoRegularCBS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gALCZFMCBS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pAliqEfetRegCBS>17.50</pAliqEfetRegCBS><vTribRegCBS>100.00</vTribRegCBS></gALCZFMCBS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComCBSZonaFrancaManaus().toString());
    }
}
