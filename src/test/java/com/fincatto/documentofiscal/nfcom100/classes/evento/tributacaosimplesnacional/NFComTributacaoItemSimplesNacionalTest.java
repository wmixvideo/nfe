package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTributacaoItemSimplesNacionalTest {

    @Test
    public void naoDevePermitirNumeroItemComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComTributacaoItemSimplesNacional().setNumeroItem("1234"));
    }

    @Test
    public void naoDevePermitirNumeroItemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoItemSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional();
            objeto.setNumeroItem(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorReceitaBrutaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setValorReceitaBruta(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorReceitaBrutaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoItemSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional();
            objeto.setValorReceitaBruta(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoReceitaBrutaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComTributacaoItemSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional();
            objeto.setTipoReceitaBruta(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setAliquotaIBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorIBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setValorIBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirAliquotaCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setAliquotaCBS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorCBSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setValorCBS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorIBSPendenteSuspensoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setValorIBSPendenteSuspenso(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCBSPendenteSuspensoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComTributacaoItemSimplesNacional().setValorCBSPendenteSuspenso(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTribItemSN nItem=\"1\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vRBSNItem>1000.00</vRBSNItem><tpRBSN>1</tpRBSN><pIBSSN>0.10</pIBSSN><vIBSSN>1.00</vIBSSN><pCBSSN>0.90</pCBSSN><vCBSSN>9.00</vCBSSN><vIBSPendSusp>0.50</vIBSPendSusp><vCBSPendSusp>4.50</vCBSPendSusp></gTribItemSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional().toString());
    }
}
