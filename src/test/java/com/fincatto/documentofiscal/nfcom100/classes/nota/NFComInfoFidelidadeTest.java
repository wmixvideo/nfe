package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoFidelidadeTest {

    @Test
    public void naoDevePermitirQuantidadeSaldoPontosComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFidelidade().setQuantidadeSaldoPontos("123456789012345678901"));
    }

    @Test
    public void naoDevePermitirQuantidadeSaldoPontosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFidelidade objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade();
            objeto.setQuantidadeSaldoPontos(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataReferenciaSaldoPontosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFidelidade objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade();
            objeto.setDataReferenciaSaldoPontos(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirQuantidadePontosResgatadosComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFidelidade().setQuantidadePontosResgatados("123456789012345678901"));
    }

    @Test
    public void naoDevePermitirQuantidadePontosResgatadosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFidelidade objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade();
            objeto.setQuantidadePontosResgatados(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataReferenciaResgatePontosNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFidelidade objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade();
            objeto.setDataReferenciaResgatePontos(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gFidelidade xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><qtdSaldoPts>12345678</qtdSaldoPts><dRefSaldoPts>2026-01-15</dRefSaldoPts><qtdPtsResg>12345678</qtdPtsResg><dRefResgPts>2026-01-15</dRefResgPts></gFidelidade>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade().toString());
    }
}
