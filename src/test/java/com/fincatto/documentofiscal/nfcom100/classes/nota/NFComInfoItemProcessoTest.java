package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemProcessoTest {

    @Test
    public void naoDevePermitirTipoProcessoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcesso objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcesso();
            objeto.setTipoProcesso(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroProcessoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemProcesso().setNumeroProcesso("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroProcessoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemProcesso objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemProcesso();
            objeto.setNumeroProcesso(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gProc xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpProc>0</tpProc><nProcesso>ABCDEFGH</nProcesso></gProc>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemProcesso().toString());
    }
}
