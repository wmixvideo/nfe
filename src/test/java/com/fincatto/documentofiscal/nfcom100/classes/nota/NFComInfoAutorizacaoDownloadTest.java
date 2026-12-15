package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoAutorizacaoDownloadTest {

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAutorizacaoDownload().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCpfComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAutorizacaoDownload().setCpf("123"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<autXML xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CNPJ>12345678000195</CNPJ><CPF>12345678909</CPF></autXML>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoAutorizacaoDownload().toString());
    }
}
