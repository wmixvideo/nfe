package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoEmitenteTest {

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCnpjNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEmitente objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEmitente();
            objeto.setCnpj(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInscricaoEstadualComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setInscricaoEstadual("123456789012345"));
    }

    @Test
    public void naoDevePermitirInscricaoEstadualNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEmitente objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEmitente();
            objeto.setInscricaoEstadual(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInscricaoEstadualUFDestinoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setInscricaoEstadualUFDestino("123456789012345"));
    }

    @Test
    public void naoDevePermitirRegimeTributarioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEmitente objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEmitente();
            objeto.setRegimeTributario(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirRazaoSocialComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setRazaoSocial("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirRazaoSocialNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEmitente objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEmitente();
            objeto.setRazaoSocial(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNomeFantasiaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setNomeFantasia("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirEnderecoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEmitente objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEmitente();
            objeto.setEndereco(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInscricaoSuframaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEmitente().setInscricaoSuframa("ABCDEFGHIJ"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<emit xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CNPJ>12345678000195</CNPJ><IE>0961234567</IE><CRT>3</CRT><xNome>TELECOM TESTE LTDA</xNome><xFant>TELECOM TESTE</xFant><enderEmit><xLgr>Rua dos Andradas</xLgr><nro>1000</nro><xBairro>Centro Historico</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90020000</CEP><UF>RS</UF><fone>5132101000</fone><email>fiscal@empresa.com.br</email></enderEmit></emit>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoEmitente().toString());
    }
}
