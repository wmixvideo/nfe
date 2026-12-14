package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoNotaReferenciadaTest {

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCnpjNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoNotaReferenciada objeto = FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada();
            objeto.setCnpj(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirModeloNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoNotaReferenciada objeto = FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada();
            objeto.setModelo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirSerieComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setSerie("ABCD"));
    }

    @Test
    public void naoDevePermitirSerieNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoNotaReferenciada objeto = FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada();
            objeto.setSerie(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setNumero("1234567890"));
    }

    @Test
    public void naoDevePermitirNumeroNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoNotaReferenciada objeto = FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada();
            objeto.setNumero(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCompetenciaEmissaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setCompetenciaEmissao("1234567"));
    }

    @Test
    public void naoDevePermitirCompetenciaEmissaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoNotaReferenciada objeto = FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada();
            objeto.setCompetenciaEmissao(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gNF xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CNPJ>12345678000195</CNPJ><mod>21</mod><serie>ABC</serie><nNF>12345678</nNF><CompetEmis>123456</CompetEmis><hash115>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hash115></gNF>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada().toString());
    }

    @Test
    public void naoDevePermitirNumeroZeroOuCompetenciaSemSeisDigitos() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setNumero("0"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoNotaReferenciada().setCompetenciaEmissao("20261"));
    }
}
