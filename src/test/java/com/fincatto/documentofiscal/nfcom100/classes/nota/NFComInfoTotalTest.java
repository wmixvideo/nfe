package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoTotalTest {

    @Test
    public void naoDevePermitirValorTotalProdutosComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalProdutos(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalProdutosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalProdutos(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalProdutosLiquidoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalProdutosLiquido(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirIcmsTotalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setIcmsTotal(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalCOFINS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalCOFINSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalCOFINS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalPIS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalPISNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalPIS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalFUNTTELComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalFUNTTEL(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalFUNTTELNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalFUNTTEL(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalFUSTComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalFUST(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalFUSTNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalFUST(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirRetencoesTributosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setRetencoesTributos(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalDescontoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalDesconto(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalDescontoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalDesconto(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalOutrosComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalOutros(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalOutrosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalOutros(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalNFComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalNF(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorTotalNFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoTotal objeto = FabricaDeObjetosFakeNFCom.getNFComInfoTotal();
            objeto.setValorTotalNF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorTotalDFeComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoTotal().setValorTotalDFe(new BigDecimal("10000000000000")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<total xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vProd>100.00</vProd><ICMSTot><vBC>100.00</vBC><vICMS>17.00</vICMS><vICMSDeson>0.00</vICMSDeson><vFCP>0.00</vFCP></ICMSTot><vCOFINS>3.00</vCOFINS><vPIS>0.65</vPIS><vFUNTTEL>0.00</vFUNTTEL><vFUST>0.00</vFUST><vRetTribTot><vRetPIS>0.00</vRetPIS><vRetCofins>0.00</vRetCofins><vRetCSLL>0.00</vRetCSLL><vIRRF>0.00</vIRRF></vRetTribTot><vDesc>0.00</vDesc><vOutro>0.00</vOutro><vNF>100.00</vNF></total>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoTotal().toString());
    }
}
