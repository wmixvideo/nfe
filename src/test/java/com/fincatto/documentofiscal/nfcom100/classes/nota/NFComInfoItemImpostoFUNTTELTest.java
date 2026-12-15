package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoFUNTTELTest {

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUNTTEL().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUNTTEL objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUNTTEL();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaFUNTTELComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUNTTEL().setAliquotaFUNTTEL(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaFUNTTELNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUNTTEL objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUNTTEL();
            objeto.setAliquotaFUNTTEL(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorFUNTTELComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoFUNTTEL().setValorFUNTTEL(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorFUNTTELNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoFUNTTEL objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUNTTEL();
            objeto.setValorFUNTTEL(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<FUNTTEL xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vBC>100.00</vBC><pFUNTTEL>17.50</pFUNTTEL><vFUNTTEL>100.00</vFUNTTEL></FUNTTEL>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUNTTEL().toString());
    }
}
