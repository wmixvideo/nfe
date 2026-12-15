package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoDestinatarioTest {

    @Test
    public void naoDevePermitirRazaoSocialComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setRazaoSocial("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirRazaoSocialNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComInfoDestinatario();
            objeto.setRazaoSocial(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCpfComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setCpf("123"));
    }

    @Test
    public void naoDevePermitirIdentificacaoOutrosComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setIdentificacaoOutros("ABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirIndicadorIEDestinatarioNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComInfoDestinatario();
            objeto.setIndicadorIEDestinatario(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInscricaoEstadualComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setInscricaoEstadual("ABCDEFGHIJABCDE"));
    }

    @Test
    public void naoDevePermitirInscricaoMunicipalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoDestinatario().setInscricaoMunicipal("ABCDEFGHIJABCDEF"));
    }

    @Test
    public void naoDevePermitirEnderecoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoDestinatario objeto = FabricaDeObjetosFakeNFCom.getNFComInfoDestinatario();
            objeto.setEndereco(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<dest xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><xNome>NF-E EMITIDA EM AMBIENTE DE HOMOLOGACAO - SEM VALOR FISCAL</xNome><CPF>12345678909</CPF><indIEDest>9</indIEDest><enderDest><xLgr>Avenida Ipiranga</xLgr><nro>6681</nro><xBairro>Partenon</xBairro><cMun>4314902</cMun><xMun>Porto Alegre</xMun><CEP>90619900</CEP><UF>RS</UF></enderDest></dest>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoDestinatario().toString());
    }
}
