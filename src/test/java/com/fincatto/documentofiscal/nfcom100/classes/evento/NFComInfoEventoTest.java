package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoEventoTest {

    @Test
    public void naoDevePermitirIdentificadorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEvento().setIdentificador("ID123"));
    }

    @Test
    public void naoDevePermitirIdentificadorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setIdentificador(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirOrgaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setOrgao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCnpjComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEvento().setCnpj("123"));
    }

    @Test
    public void naoDevePermitirCnpjNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setCnpj(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirChaveComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEvento().setChave("123"));
    }

    @Test
    public void naoDevePermitirChaveNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setChave(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataHoraEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setDataHoraEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoEventoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoEvento().setCodigoEvento("1234567"));
    }

    @Test
    public void naoDevePermitirCodigoEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setCodigoEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroSequencialEventoComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoEvento().setNumeroSequencialEvento(1000));
    }

    @Test
    public void naoDevePermitirDetalheEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEvento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEvento();
            objeto.setDetalheEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<infEvento Id=\"ID11011142260512345678000195620010000001231000000016001\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhEvento>2026-05-10T10:30:05-03:00</dhEvento><tpEvento>110111</tpEvento><nSeqEvento>1</nSeqEvento><detEvento versaoEvento=\"1.00\"><evCancNFCom><descEvento>Cancelamento</descEvento><nProt>3432600000012345</nProt><xJust>Erro na emissao da fatura</xJust></evCancNFCom></detEvento></infEvento>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoEvento().toString());
    }
}
