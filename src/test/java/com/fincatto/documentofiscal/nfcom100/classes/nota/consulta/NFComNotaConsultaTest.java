package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComNotaConsultaTest {

    @Test
    public void naoDevePermitirVersaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComNotaConsulta().setVersao("2.00"));
    }

    @Test
    public void naoDevePermitirVersaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsulta objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsulta();
            objeto.setVersao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsulta objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsulta();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirServicoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComNotaConsulta().setServico("STATUS"));
    }

    @Test
    public void naoDevePermitirServicoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsulta objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsulta();
            objeto.setServico(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirChaveComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComNotaConsulta().setChave("123"));
    }

    @Test
    public void naoDevePermitirChaveNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsulta objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsulta();
            objeto.setChave(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<consSitNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><xServ>CONSULTAR</xServ><chNFCom>42260512345678000195620010000001231000000016</chNFCom></consSitNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComNotaConsulta().toString());
    }
}
