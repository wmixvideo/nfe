package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComProtocoloTest {

    @Test
    public void naoDevePermitirVersaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocolo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocolo();
            objeto.setVersao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirProtocoloInfoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocolo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocolo();
            objeto.setProtocoloInfo(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarInfoFiscoDepoisDoInfProt() {
        final NFComProtocolo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocolo();
        objeto.setInfoFisco(FabricaDeObjetosFakeNFCom.getNFComProtocoloInfoFisco());
        Assertions.assertTrue(objeto.toString().endsWith("</infProt><infFisco><cMsg>200</cMsg><xMsg>Mensagem do fisco para o emissor</xMsg></infFisco></protNFCom>"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<protNFCom versao=\"1.00\"><infProt><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhRecbto>2026-05-10T10:30:05-03:00</dhRecbto><nProt>3432600000012345</nProt><digVal>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</digVal><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo></infProt></protNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComProtocolo().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComProtocolo().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComProtocolo.class, xml).toString());
    }
}
