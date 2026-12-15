package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTotalTributacaoSimplesNacionalTest {

    @Test
    public void naoDevePermitirValorTotalReceitaBrutaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalTributacaoSimplesNacional().setValorTotalReceitaBruta(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalReceitaBrutaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTotalTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTotalTributacaoSimplesNacional();
            objeto.setValorTotalReceitaBruta(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalTributacaoSimplesNacional().setValorTotalIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalIBSPendenteSuspensoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalTributacaoSimplesNacional().setValorTotalIBSPendenteSuspenso(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalTributacaoSimplesNacional().setValorTotalCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalCBSPendenteSuspensoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTotalTributacaoSimplesNacional().setValorTotalCBSPendenteSuspenso(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTotalSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vRBSNTot>1000.00</vRBSNTot><vIBSSNTot>1.00</vIBSSNTot><vIBSSNtotPendSusp>0.50</vIBSSNtotPendSusp><vCBSSNTot>9.00</vCBSSNTot><vCBSSNtotPendSusp>4.50</vCBSSNtotPendSusp></gTotalSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTotalTributacaoSimplesNacional().toString());
    }
}
