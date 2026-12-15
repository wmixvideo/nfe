package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoEventoRetornoTest {

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoAplicacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno();
            objeto.setVersaoAplicacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirOrgaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno();
            objeto.setOrgao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirStatusNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno();
            objeto.setStatus(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMotivoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno();
            objeto.setMotivo(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<infEvento Id=\"ID3432600000012346\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cOrgao>42</cOrgao><cStat>135</cStat><xMotivo>Evento registrado e vinculado a NFCom</xMotivo><chNFCom>42260512345678000195620010000001231000000016</chNFCom><tpEvento>110111</tpEvento><xEvento>Cancelamento</xEvento><nSeqEvento>1</nSeqEvento><dhRegEvento>2026-05-10T10:30:05-03:00</dhRegEvento><nProt>3432600000012346</nProt></infEvento>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno().toString());
    }
}
