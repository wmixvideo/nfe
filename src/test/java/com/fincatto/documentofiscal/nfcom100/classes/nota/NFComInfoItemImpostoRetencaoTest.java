package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoRetencaoTest {

    @Test
    public void naoDevePermitirValorRetidoPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoRetencao().setValorRetidoPIS(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorRetidoPISNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao();
            objeto.setValorRetidoPIS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoRetencao().setValorRetidoCOFINS(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorRetidoCOFINSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao();
            objeto.setValorRetidoCOFINS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoCSLLComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoRetencao().setValorRetidoCSLL(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorRetidoCSLLNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao();
            objeto.setValorRetidoCSLL(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoIRRFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoRetencao().setValorBaseCalculoIRRF(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoIRRFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao();
            objeto.setValorBaseCalculoIRRF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorRetidoIRRFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoRetencao().setValorRetidoIRRF(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorRetidoIRRFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoRetencao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao();
            objeto.setValorRetidoIRRF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<retTrib xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vRetPIS>1.2345</vRetPIS><vRetCofins>1.2345</vRetCofins><vRetCSLL>1.2345</vRetCSLL><vBCIRRF>1.2345</vBCIRRF><vIRRF>1.2345</vIRRF></retTrib>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao().toString());
    }
}
