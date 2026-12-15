package com.fincatto.documentofiscal.nfcom100.classes.envio;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnvioRetornoTest {

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnvioRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnvioRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
            objeto.setCodigoUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoAplicacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnvioRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
            objeto.setVersaoAplicacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirStatusNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnvioRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
            objeto.setStatus(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMotivoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnvioRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
            objeto.setMotivo(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<retNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><cUF>42</cUF><verAplic>RS20260510103000</verAplic><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo><protNFCom versao=\"1.00\"><infProt><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhRecbto>2026-05-10T10:30:05-03:00</dhRecbto><nProt>3432600000012345</nProt><digVal>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</digVal><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo></infProt></protNFCom></retNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComEnvioRetorno.class, xml).toString());
    }

    @Test
    public void deveLerRetornoSemVersao() throws Exception {
        final String xml = "<retNFCom xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><cUF>42</cUF><verAplic>1.0</verAplic><cStat>999</cStat><xMotivo>Erro nao catalogado</xMotivo></retNFCom>";
        Assertions.assertEquals("999", new DFPersister().read(NFComEnvioRetorno.class, xml).getStatus());
    }
}
