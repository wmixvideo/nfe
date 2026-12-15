package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoFUSTTest {

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUST().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUST objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUST();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaFUSTComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUST().setAliquotaFUST(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaFUSTNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUST objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUST();
            objeto.setAliquotaFUST(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorFUSTComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUST().setValorFUST(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorFUSTNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUST objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUST();
            objeto.setValorFUST(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<FUST xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBC>100.00</vBC><pFUST>17.50</pFUST><vFUST>100.00</vFUST></FUST>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUST().toString());
    }
}
