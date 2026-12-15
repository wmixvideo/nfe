package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComCompraGovernamentalTest {

    @Test
    public void naoDevePermitirTipoEnteGovernamentalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComCompraGovernamental();
            objeto.setTipoEnteGovernamental(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirPercentualRedutorComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComCompraGovernamental().setPercentualRedutor(new BigDecimal("1000")));
    }

    @Test
    public void naoDevePermitirPercentualRedutorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComCompraGovernamental();
            objeto.setPercentualRedutor(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoOperacaoGovernamentalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComCompraGovernamental objeto = FabricaDeObjetosFakeNFCom.getNFComCompraGovernamental();
            objeto.setTipoOperacaoGovernamental(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirChavesDFeAnterioresComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComCompraGovernamental().setChavesDFeAnteriores(java.util.Collections.nCopies(100, "1")));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gCompraGov xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpEnteGov>1</tpEnteGov><pRedutor>17.50</pRedutor><tpOperGov>1</tpOperGov><refDFeAnt>43260512345678000195620010000001231012345673</refDFeAnt></gCompraGov>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComCompraGovernamental().toString());
    }
}
