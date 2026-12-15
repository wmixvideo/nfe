package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemImpostoICMSPrevistoPagamentoAntecipadoTest {

    @Test
    public void naoDevePermitirValorICMSPrevistoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado().setValorICMSPrevisto(new BigDecimal("10000000000000")));
    }

    @Test
    public void naoDevePermitirValorICMSPrevistoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSPrevistoPagamentoAntecipado();
            objeto.setValorICMSPrevisto(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gICMSPrevistoPagtoAntecip xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><vICMSPrevisto>100.00</vICMSPrevisto></gICMSPrevistoPagtoAntecip>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSPrevistoPagamentoAntecipado().toString());
    }
}
