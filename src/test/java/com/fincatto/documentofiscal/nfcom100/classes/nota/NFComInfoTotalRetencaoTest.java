package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoTotalRetencaoTest {

    @Test
    public void naoDevePermitirValorRetidoPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalRetencao().setValorRetidoPIS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorRetidoPISNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalRetencao();
            objeto.setValorRetidoPIS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalRetencao().setValorRetidoCOFINS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorRetidoCOFINSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalRetencao();
            objeto.setValorRetidoCOFINS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoCSLLComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalRetencao().setValorRetidoCSLL(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorRetidoCSLLNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalRetencao();
            objeto.setValorRetidoCSLL(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoIRRFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotalRetencao().setValorRetidoIRRF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorRetidoIRRFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotalRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotalRetencao();
            objeto.setValorRetidoIRRF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<vRetTribTot xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vRetPIS>100.00</vRetPIS><vRetCofins>100.00</vRetCofins><vRetCSLL>100.00</vRetCSLL><vIRRF>100.00</vIRRF></vRetTribTot>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoTotalRetencao().toString());
    }
}
