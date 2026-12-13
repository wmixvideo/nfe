package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComReducaoAliquotaTest {

    @Test
    public void naoDevePermitirPercentualReducaoAliquotaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComReducaoAliquota().setPercentualReducaoAliquota(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirPercentualReducaoAliquotaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComReducaoAliquota objeto = FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota();
            objeto.setPercentualReducaoAliquota(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComReducaoAliquota().setAliquotaEfetiva(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaEfetivaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComReducaoAliquota objeto = FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota();
            objeto.setAliquotaEfetiva(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gRed xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><pRedAliq>17.50</pRedAliq><pAliqEfet>17.50</pAliqEfet></gRed>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota().toString());
    }
}
