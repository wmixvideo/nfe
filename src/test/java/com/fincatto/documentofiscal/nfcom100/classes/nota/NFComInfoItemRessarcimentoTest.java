package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoItemRessarcimentoTest {

    @Test
    public void naoDevePermitirTipoRessarcimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemRessarcimento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemRessarcimento();
            objeto.setTipoRessarcimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataReferenciaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoItemRessarcimento objeto = FabricaDeObjetosFakeNFCom.getNFComInfoItemRessarcimento();
            objeto.setDataReferencia(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroProcessoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemRessarcimento().setNumeroProcesso("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroProtocoloReclamacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemRessarcimento().setNumeroProtocoloReclamacao("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirObservacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoItemRessarcimento().setObservacao("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gRessarc xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpRessarc>1</tpRessarc><dRef>2026-01-15</dRef><nProcesso>ABCDEFGH</nProcesso><nProtReclama>ABCDEFGH</nProtReclama><xObs>ABCDEFGHIJABCDE</xObs></gRessarc>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoItemRessarcimento().toString());
    }
}
