package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemPagamentoAntecipadoTest {

    @Test
    public void naoDevePermitirChaveDFePagamentoAntecipadoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemPagamentoAntecipado().setChaveDFePagamentoAntecipado("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDE"));
    }

    @Test
    public void naoDevePermitirChaveDFePagamentoAntecipadoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemPagamentoAntecipado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemPagamentoAntecipado();
            objeto.setChaveDFePagamentoAntecipado(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroItemPagamentoAntecipadoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemPagamentoAntecipado().setNumeroItemPagamentoAntecipado("ABCD"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gPagAntecipado xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><chDFePagAnt>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chDFePagAnt><nItemPagAnt>ABC</nItemPagAnt></gPagAntecipado>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemPagamentoAntecipado().toString());
    }
}
