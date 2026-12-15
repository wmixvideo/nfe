package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoFaturamentoCentralizadoTest {

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFaturamentoCentralizado().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCnpjNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFaturamentoCentralizado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFaturamentoCentralizado();
            objeto.setCnpj(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFaturamentoCentralizado objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFaturamentoCentralizado();
            objeto.setCodigoUF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gFatCentral xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CNPJ>12345678000195</CNPJ><cUF>43</cUF></gFatCentral>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoFaturamentoCentralizado().toString());
    }
}
