package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoPISTest {

    @Test
    public void naoDevePermitirSituacaoTributariaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoPIS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS();
            objeto.setSituacaoTributaria(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorBaseCalculoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoPIS().setValorBaseCalculo(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorBaseCalculoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoPIS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS();
            objeto.setValorBaseCalculo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAliquotaPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoPIS().setAliquotaPIS(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirAliquotaPISNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoPIS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS();
            objeto.setAliquotaPIS(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirValorPISComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoPIS().setValorPIS(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorPISNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoPIS objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS();
            objeto.setValorPIS(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<PIS xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CST>01</CST><vBC>100.00</vBC><pPIS>17.50</pPIS><vPIS>100.00</vPIS></PIS>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS().toString());
    }
}
