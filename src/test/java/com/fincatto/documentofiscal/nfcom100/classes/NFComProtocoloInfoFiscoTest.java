package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComProtocoloInfoFiscoTest {

    @Test
    public void naoDevePermitirCodigoMensagemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfoFisco objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfoFisco();
            objeto.setCodigoMensagem(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMensagemNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComProtocoloInfoFisco objeto = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfoFisco();
            objeto.setMensagem(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<infFisco><cMsg>200</cMsg><xMsg>Mensagem do fisco para o emissor</xMsg></infFisco>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComProtocoloInfoFisco().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComProtocoloInfoFisco().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComProtocoloInfoFisco.class, xml).toString());
    }
}
