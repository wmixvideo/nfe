package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComProtocoloEventoTest {

    @Test
    public void naoDevePermitirVersaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComProtocoloEvento().setVersao("2.00"));
    }

    @Test
    public void naoDevePermitirVersaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloEvento objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloEvento();
            objeto.setVersao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPortaConexaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComProtocoloEvento().setPortaConexao("123456"));
    }

    @Test
    public void naoDevePermitirEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloEvento objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloEvento();
            objeto.setEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirEventoRetornoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloEvento objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloEvento();
            objeto.setEventoRetorno(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<procEventoNFCom versao=\"1.00\" ipTransmissor=\"200.198.1.1\" nPortaCon=\"443\" dhConexao=\"2026-05-10T10:30:05-03:00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><eventoNFCom versao=\"1.00\"><infEvento Id=\"ID11011142260512345678000195620010000001231000000016001\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhEvento>2026-05-10T10:30:05-03:00</dhEvento><tpEvento>110111</tpEvento><nSeqEvento>1</nSeqEvento><detEvento versaoEvento=\"1.00\"><evCancNFCom><descEvento>Cancelamento</descEvento><nProt>3432600000012345</nProt><xJust>Erro na emissao da fatura</xJust></evCancNFCom></detEvento></infEvento></eventoNFCom><retEventoNFCom versao=\"1.00\"><infEvento Id=\"ID3432600000012346\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cOrgao>42</cOrgao><cStat>135</cStat><xMotivo>Evento registrado e vinculado a NFCom</xMotivo><chNFCom>42260512345678000195620010000001231000000016</chNFCom><tpEvento>110111</tpEvento><xEvento>Cancelamento</xEvento><nSeqEvento>1</nSeqEvento><dhRegEvento>2026-05-10T10:30:05-03:00</dhRegEvento><nProt>3432600000012346</nProt></infEvento></retEventoNFCom></procEventoNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComProtocoloEvento().toString());
    }
}
