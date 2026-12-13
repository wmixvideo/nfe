package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnderecoDestinatarioTest {

    @Test
    public void naoDevePermitirLogradouroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setLogradouro("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirLogradouroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setLogradouro(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setNumero("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setNumero(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirComplementoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setComplemento("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirBairroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setBairro("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirBairroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setBairro(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setCodigoMunicipio("12345678"));
    }

    @Test
    public void naoDevePermitirCodigoMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setCodigoMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDescricaoMunicipioComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setDescricaoMunicipio("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirDescricaoMunicipioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setDescricaoMunicipio(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCepComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setCep("123456789"));
    }

    @Test
    public void naoDevePermitirCepNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setCep(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirUfComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setUf("ABC"));
    }

    @Test
    public void naoDevePermitirUfNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnderecoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario();
            objeto.setUf(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoPaisComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setCodigoPais("12345"));
    }

    @Test
    public void naoDevePermitirDescricaoPaisComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setDescricaoPais("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirTelefoneComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setTelefone("123"));
    }

    @Test
    public void naoDevePermitirEmailComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnderecoDestinatario().setEmail("invalido"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<enderDest xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><xLgr>ABCDEFGH</xLgr><nro>ABCDEFGH</nro><xCpl>ABCDEFGH</xCpl><xBairro>ABCDEFGH</xBairro><cMun>1234567</cMun><xMun>ABCDEFGH</xMun><CEP>12345678</CEP><UF>AB</UF><cPais>1234</cPais><xPais>ABCDEFGH</xPais><fone>5132101000</fone><email>fiscal@empresa.com.br</email></enderDest>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEnderecoDestinatario().toString());
    }
}
