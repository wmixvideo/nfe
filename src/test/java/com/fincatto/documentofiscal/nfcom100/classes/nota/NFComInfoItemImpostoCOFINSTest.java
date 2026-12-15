package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoCOFINSTest {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoCOFINS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoCOFINS().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoCOFINS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoCOFINS().setAliquotaCOFINS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaCOFINSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoCOFINS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS();
            objeto.setAliquotaCOFINS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorCOFINSComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoCOFINS().setValorCOFINS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorCOFINSNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoCOFINS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS();
            objeto.setValorCOFINS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<COFINS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>01</CST><vBC>100.00</vBC><pCOFINS>17.50</pCOFINS><vCOFINS>100.00</vCOFINS></COFINS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS().toString());
    }
}
