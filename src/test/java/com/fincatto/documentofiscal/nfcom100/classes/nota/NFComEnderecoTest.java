package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnderecoTest {

    @Test
    public void naoDevePermitirLogradouroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setLogradouro("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirLogradouroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setLogradouro(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setNumero("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setNumero(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirComplementoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setComplemento("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirBairroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setBairro("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirBairroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setBairro(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setCodigoMunicipio("12345678"));
    }

    @Test
    public void naoDevePermitirCodigoMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setCodigoMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDescricaoMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setDescricaoMunicipio("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirDescricaoMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setDescricaoMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCepComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setCep("123456789"));
    }

    @Test
    public void naoDevePermitirCepNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setCep(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirUfComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setUf("ABC"));
    }

    @Test
    public void naoDevePermitirUfNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEndereco objeto = FabricaDeObjetosFakeNFCom.getNFComEndereco();
            objeto.setUf(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTelefoneComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setTelefone("123"));
    }

    @Test
    public void naoDevePermitirEmailComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setEmail("invalido"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<enderEmit xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><xLgr>Rua dos Andradas</xLgr><nro>1000</nro><xBairro>Centro Historico</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90020000</CEP><UF>RS</UF><fone>5132101000</fone><email>fiscal@empresa.com.br</email></enderEmit>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEndereco().toString());
    }

    @Test
    public void naoDevePermitirUfInexistente() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEndereco().setUf("XX"));
        new NFComEndereco().setUf("EX");
    }
}
