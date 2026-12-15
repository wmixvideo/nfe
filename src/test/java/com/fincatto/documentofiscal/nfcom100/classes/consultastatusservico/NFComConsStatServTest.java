package com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComConsStatServTest {

    @Test
    public void naoDevePermitirVersaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComConsStatServ().setVersao("2.00"));
    }

    @Test
    public void naoDevePermitirVersaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServ objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServ();
            objeto.setVersao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServ objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServ();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirServicoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComConsStatServ().setServico("CONSULTAR"));
    }

    @Test
    public void naoDevePermitirServicoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServ objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServ();
            objeto.setServico(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<consStatServNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><xServ>STATUS</xServ></consStatServNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComConsStatServ().toString());
    }
}
