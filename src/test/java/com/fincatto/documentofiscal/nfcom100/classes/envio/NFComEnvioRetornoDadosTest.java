package com.fincatto.documentofiscal.nfcom100.classes.envio;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnvioRetornoDadosTest {

    @Test
    public void deveGuardarORetornoEANFComAssinada() throws Exception {
        final NFComEnvioRetorno retorno = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        final NFComEnvioRetornoDados dados = new NFComEnvioRetornoDados(retorno, nfcom);
        Assertions.assertSame(retorno, dados.getRetorno());
        Assertions.assertSame(nfcom, dados.getNfcomAssinada());
    }

    @Test
    public void deveGerarXMLComORetornoEANFComAssinada() throws Exception {
        final String xml = new NFComEnvioRetornoDados(FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno(), FabricaDeObjetosFakeNFCom.getNFCom()).toString();
        Assertions.assertTrue(xml.startsWith("<NFComEnvioRetornoDados><retorno "), xml);
        Assertions.assertTrue(xml.contains("<nfcomAssinada "), xml);
        Assertions.assertTrue(xml.endsWith("</nfcomAssinada></NFComEnvioRetornoDados>"), xml);
    }
}
