package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComProtocoloInfoTest {

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoAplicacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setVersaoAplicacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirChaveNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setChave(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataRecebimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setDataRecebimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirStatusNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setStatus(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMotivoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfo objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo();
            objeto.setMotivo(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<infProt><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhRecbto>2026-05-10T10:30:05-03:00</dhRecbto><nProt>3432600000012345</nProt><digVal>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</digVal><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo></infProt>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComProtocoloInfo.class, xml).toString());
    }
}
