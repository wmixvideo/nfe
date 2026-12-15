package com.fincatto.documentofiscal.nfcom100.classes.nota;

import java.util.ArrayList;
import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemProcessoReferenciadoTest {

    @Test
    public void naoDevePermitirValorItemComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorItem(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorItemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciado();
            objeto.setValorItem(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirQuantidadeFaturadaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setQuantidadeFaturada(new BigDecimal("999999999999")));
    }

    @Test
    public void naoDevePermitirQuantidadeFaturadaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciado();
            objeto.setQuantidadeFaturada(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorProdutoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorProduto(new BigDecimal("99999999999999")));
    }

    @Test
    public void naoDevePermitirValorProdutoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciado();
            objeto.setValorProduto(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorDescontoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorDesconto(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorOutrosComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorOutros(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirIndicadorDevolucaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProcessoReferenciado().setIndicadorDevolucao("AB"));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirAliquotaICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setAliquotaICMS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirValorICMSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorICMS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorPIS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorCOFINS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorFundoCombatePobrezaComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemProcessoReferenciado().setValorFundoCombatePobreza(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirProcessosComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProcessoReferenciado().setProcessos(java.util.Collections.nCopies(11, FabricaDeObjetosFakeNFCom.getNFComInfoItemProcesso())));
    }

    @Test
    public void naoDevePermitirProcessosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcessoReferenciado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciado();
            objeto.setProcessos(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gProcRef xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vItem>1.2345</vItem><qFaturada>1.2345</qFaturada><vProd>1.2345</vProd><vDesc>100.00</vDesc><vOutro>100.00</vOutro><indDevolucao>1</indDevolucao><vBC>100.00</vBC><pICMS>10.00</pICMS><vICMS>100.00</vICMS><vPIS>100.00</vPIS><vCOFINS>100.00</vCOFINS><vFCP>100.00</vFCP><gIBSCBS><vBC>100.00</vBC><vIBSUF>100.00</vIBSUF><vIBSMun>100.00</vIBSMun><vCBS>100.00</vCBS></gIBSCBS><gProc><tpProc>0</tpProc><nProcesso>ABCDEFGH</nProcesso></gProc></gProcRef>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciado().toString());
    }

    @Test
    public void naoDevePermitirListaDeProcessosVaziaOuIndicadorDiferenteDeUm() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProcessoReferenciado().setProcessos(new ArrayList<>()));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProcessoReferenciado().setIndicadorDevolucao("0"));
    }
}
