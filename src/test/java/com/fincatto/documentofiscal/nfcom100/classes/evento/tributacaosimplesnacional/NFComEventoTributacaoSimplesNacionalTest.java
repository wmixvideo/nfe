package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEventoTributacaoSimplesNacionalTest {

    @Test
    public void naoDevePermitirProtocoloAutorizacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEventoTributacaoSimplesNacional().setProtocoloAutorizacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional();
            objeto.setProtocoloAutorizacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTributacaoItensComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEventoTributacaoSimplesNacional().setTributacaoItens(java.util.Collections.nCopies(991, FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional())));
    }

    @Test
    public void naoDevePermitirTributacaoItensNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional();
            objeto.setTributacaoItens(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTotalNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional();
            objeto.setTotal(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<evTribSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><descEvento>Tributação do Simples Nacional</descEvento><nProt>3432600000012345</nProt><gTribItemSN nItem=\"1\"><vRBSNItem>1000.00</vRBSNItem><tpRBSN>1</tpRBSN><pIBSSN>0.10</pIBSSN><vIBSSN>1.00</vIBSSN><pCBSSN>0.90</pCBSSN><vCBSSN>9.00</vCBSSN><vIBSPendSusp>0.50</vIBSPendSusp><vCBSPendSusp>4.50</vCBSPendSusp></gTribItemSN><gTotalSN><vRBSNTot>1000.00</vRBSNTot><vIBSSNTot>1.00</vIBSSNTot><vIBSSNtotPendSusp>0.50</vIBSSNtotPendSusp><vCBSSNTot>9.00</vCBSSNTot><vCBSSNtotPendSusp>4.50</vCBSSNtotPendSusp></gTotalSN></evTribSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional().toString());
    }

    @Test
    public void deveGerarXMLValidoNoXSD() throws Exception {
        Assertions.assertTrue(DFXMLValidador.validaEventoTributacaoSimplesNacionalNFCom(FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional().toString()));
    }
}
