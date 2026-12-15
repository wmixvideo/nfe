package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComProcessadoTest {

    @Test
    public void deveGerarXmlValidoNoSchemaOficial() throws Exception {
        Assertions.assertTrue(DFXMLValidador.validaNFComProcessado(FabricaDeObjetosFakeNFCom.getNFComProcessado().toString()));
    }

    @Test
    public void deveLerXmlProcessadoDeVolta() throws Exception {
        final NFComProcessado original = FabricaDeObjetosFakeNFCom.getNFComProcessado();
        final NFComProcessado lido = new DFPersister().read(NFComProcessado.class, original.toString());
        Assertions.assertEquals(original.getNfcom().getInfo().getChaveAcesso(), lido.getProtocolo().getProtocoloInfo().getChave());
        Assertions.assertEquals("100", lido.getProtocolo().getProtocoloInfo().getStatus());
        Assertions.assertTrue(DFXMLValidador.validaNFComProcessado(lido.toString()));
    }

    @Test
    public void naoDevePermitirProtocoloNulo() throws Exception {
        final NFComProcessado processado = FabricaDeObjetosFakeNFCom.getNFComProcessado();
        processado.setProtocolo(null);
        Assertions.assertThrows(IllegalStateException.class, processado::toString);
    }
}
