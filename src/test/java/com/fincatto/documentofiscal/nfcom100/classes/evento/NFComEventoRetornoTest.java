package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEventoRetornoTest {

    @Test
    public void naoDevePermitirInfoEventoRetornoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEventoRetorno();
            objeto.setInfoEventoRetorno(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<retEventoNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><infEvento Id=\"ID3432600000012346\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cOrgao>42</cOrgao><cStat>135</cStat><xMotivo>Evento registrado e vinculado a NFCom</xMotivo><chNFCom>42260512345678000195620010000001231000000016</chNFCom><tpEvento>110111</tpEvento><xEvento>Cancelamento</xEvento><nSeqEvento>1</nSeqEvento><dhRegEvento>2026-05-10T10:30:05-03:00</dhRegEvento><nProt>3432600000012346</nProt></infEvento></retEventoNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEventoRetorno().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComEventoRetorno().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComEventoRetorno.class, xml).toString());
    }
}
