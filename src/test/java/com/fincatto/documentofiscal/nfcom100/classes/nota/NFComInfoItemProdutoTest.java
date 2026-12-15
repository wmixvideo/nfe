package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemProdutoTest {

    @Test
    public void naoDevePermitirCodigoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCodigo("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirCodigoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setCodigo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDescricaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setDescricao("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirDescricaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setDescricao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoClassificacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCodigoClassificacao("12345678"));
    }

    @Test
    public void naoDevePermitirCodigoClassificacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setCodigoClassificacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCfopComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCfop("12345"));
    }

    @Test
    public void naoDevePermitirCnpjLongaDistanciaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCnpjLongaDistancia("123"));
    }

    @Test
    public void naoDevePermitirUnidadeMedidaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setUnidadeMedida(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirQuantidadeFaturadaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setQuantidadeFaturada(new BigDecimal("999999999999")));
    }

    @Test
    public void naoDevePermitirQuantidadeFaturadaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setQuantidadeFaturada(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorItemComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorItem(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorItemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setValorItem(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDescontoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorDesconto(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorOutrosComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorOutros(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorProdutoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorProduto(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorProdutoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProduto objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto();
            objeto.setValorProduto(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorItemLiquidoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorItemLiquido(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorProdutoLiquidoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProduto().setValorProdutoLiquido(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirIndicadorDevolucaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setIndicadorDevolucao("AB"));
    }

    @Test
    public void naoDevePermitirCnpjCobrancaTerceiroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCnpjCobrancaTerceiro("123"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<prod xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><cProd>ABCDEFGH</cProd><xProd>ABCDEFGH</xProd><cClass>1234567</cClass><CFOP>1234</CFOP><CNPJLD>12345678000195</CNPJLD><uMed>1</uMed><qFaturada>1.2345</qFaturada><vItem>1.2345</vItem><vDesc>100.00</vDesc><vOutro>100.00</vOutro><vProd>1.2345</vProd><vItemLiq>1.2345</vItemLiq><vProdLiq>1.2345</vProdLiq><dExpiracao>2026-01-15</dExpiracao><indDevolucao>1</indDevolucao><CNPJCobrTerc>12345678000195</CNPJCobrTerc><gPagAntecipado><chDFePagAnt>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chDFePagAnt><nItemPagAnt>ABC</nItemPagAnt></gPagAntecipado></prod>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemProduto().toString());
    }

    @Test
    public void naoDevePermitirCfopForaDoPadrao() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setCfop("0000"));
        new NFComInfoItemProduto().setCfop("5301");
    }

    @Test
    public void naoDevePermitirIndicadorDevolucaoDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProduto().setIndicadorDevolucao("0"));
    }
}
