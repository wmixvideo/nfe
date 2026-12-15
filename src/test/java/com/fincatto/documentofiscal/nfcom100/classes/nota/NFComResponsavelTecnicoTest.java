package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComResponsavelTecnicoTest {

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComResponsavelTecnico().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCnpjNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComResponsavelTecnico objeto = FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico();
            objeto.setCnpj(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirContatoNomeComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComResponsavelTecnico().setContatoNome("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirContatoNomeNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComResponsavelTecnico objeto = FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico();
            objeto.setContatoNome(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirEmailComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComResponsavelTecnico().setEmail("invalido"));
    }

    @Test
    public void naoDevePermitirEmailNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComResponsavelTecnico objeto = FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico();
            objeto.setEmail(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTelefoneComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComResponsavelTecnico().setTelefone("123"));
    }

    @Test
    public void naoDevePermitirTelefoneNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComResponsavelTecnico objeto = FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico();
            objeto.setTelefone(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIdentificadorCSRTComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComResponsavelTecnico().setIdentificadorCSRT("1234"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gRespTec xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CNPJ>12345678000195</CNPJ><xContato>ABCDEFGH</xContato><email>fiscal@empresa.com.br</email><fone>5132101000</fone><idCSRT>123</idCSRT><hashCSRT>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hashCSRT></gRespTec>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico().toString());
    }
}
