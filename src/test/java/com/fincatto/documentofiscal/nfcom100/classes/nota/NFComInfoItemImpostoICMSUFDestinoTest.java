package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMSUFDestinoTest {

    @Test
    public void naoDevePermitirValorBaseCalculoDestinoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setValorBaseCalculoDestino(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setValorBaseCalculoDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPercentualFundoCombatePobrezaDestinoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setPercentualFundoCombatePobrezaDestino(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirPercentualFundoCombatePobrezaDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setPercentualFundoCombatePobrezaDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaInternaDestinoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setAliquotaInternaDestino(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaInternaDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setAliquotaInternaDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaDestinoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setValorFundoCombatePobrezaDestino(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setValorFundoCombatePobrezaDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSDestinoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setValorICMSDestino(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setValorICMSDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorICMSEmitenteComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setValorICMSEmitente(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSEmitenteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setValorICMSEmitente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoBeneficioFiscalDestinoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemImpostoICMSUFDestino().setCodigoBeneficioFiscalDestino("ABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirCodigoUFDestinoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSUFDestino objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino();
            objeto.setCodigoUFDestino(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ICMSUFDest cUFDest=\"43\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBCUFDest>100.00</vBCUFDest><pFCPUFDest>10.00</pFCPUFDest><pICMSUFDest>10.00</pICMSUFDest><vFCPUFDest>100.00</vFCPUFDest><vICMSUFDest>100.00</vICMSUFDest><vICMSUFEmi>100.00</vICMSUFEmi><cBenefUFDest>ABCDEFGH</cBenefUFDest></ICMSUFDest>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino().toString());
    }
}
