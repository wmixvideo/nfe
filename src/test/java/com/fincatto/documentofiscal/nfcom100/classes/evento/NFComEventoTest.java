package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEventoTest {

    @Test
    public void naoDevePermitirVersaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEvento().setVersao("2.00"));
    }

    @Test
    public void naoDevePermitirVersaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEvento objeto = FabricaDeObjetosFakeNFCom.getNFComEvento();
            objeto.setVersao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirInfoEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEvento objeto = FabricaDeObjetosFakeNFCom.getNFComEvento();
            objeto.setInfoEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<eventoNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><infEvento Id=\"ID11011142260512345678000195620010000001231000000016001\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhEvento>2026-05-10T10:30:05-03:00</dhEvento><tpEvento>110111</tpEvento><nSeqEvento>1</nSeqEvento><detEvento versaoEvento=\"1.00\"><evCancNFCom><descEvento>Cancelamento</descEvento><nProt>3432600000012345</nProt><xJust>Erro na emissao da fatura</xJust></evCancNFCom></detEvento></infEvento></eventoNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEvento().toString());
    }
}
