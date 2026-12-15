package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemTest {

    @Test
    public void naoDevePermitirProdutoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItem objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItem();
            objeto.setProduto(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirImpostoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItem objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItem();
            objeto.setImposto(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInformacoesAdicionaisComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setInformacoesAdicionais("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroItemComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setNumeroItem("12345"));
    }

    @Test
    public void naoDevePermitirNumeroItemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItem objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItem();
            objeto.setNumeroItem(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirChaveNFComAnteriorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setChaveNFComAnterior("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDE"));
    }

    @Test
    public void naoDevePermitirNumeroItemAnteriorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setNumeroItemAnterior("12345"));
    }

    @Test
    public void naoDevePermitirIndicadorNFComAnteriorFaturamentoCentralizadoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setIndicadorNFComAnteriorFaturamentoCentralizado("AB"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<det nItem=\"1\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><prod><cProd>PLANO100</cProd><xProd>Plano de internet 100 Mbps</xProd><cClass>0400401</cClass><CFOP>5307</CFOP><uMed>4</uMed><qFaturada>1.00</qFaturada><vItem>100.00</vItem><vProd>100.00</vProd></prod><imposto><ICMS00><CST>00</CST><vBC>100.00</vBC><pICMS>17.00</pICMS><vICMS>17.00</vICMS></ICMS00><PIS><CST>01</CST><vBC>100.00</vBC><pPIS>0.65</pPIS><vPIS>0.65</vPIS></PIS><COFINS><CST>01</CST><vBC>100.00</vBC><pCOFINS>3.00</pCOFINS><vCOFINS>3.00</vCOFINS></COFINS></imposto></det>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItem().toString());
    }

    @Test
    public void naoDevePermitirNumeroItemZeroOuIndicadorDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setNumeroItem("0"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setNumeroItemAnterior("0"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItem().setIndicadorNFComAnteriorFaturamentoCentralizado("2"));
    }
}
