package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEventoCancelamentoTributacaoSimplesNacionalTest {

    @Test
    public void naoDevePermitirProtocoloAutorizacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEventoCancelamentoTributacaoSimplesNacional().setProtocoloAutorizacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoCancelamentoTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional();
            objeto.setProtocoloAutorizacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirProtocoloEventoTributacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEventoCancelamentoTributacaoSimplesNacional().setProtocoloEventoTributacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloEventoTributacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEventoCancelamentoTributacaoSimplesNacional objeto = FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional();
            objeto.setProtocoloEventoTributacao(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<evCancTribSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><descEvento>Cancelamento da Tributação do Simples Nacional</descEvento><nProt>3432600000012345</nProt><nProtEvTribSN>3432600000012348</nProtEvTribSN></evCancTribSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional().toString());
    }

    @Test
    public void deveGerarXMLValidoNoXSD() throws Exception {
        Assertions.assertTrue(DFXMLValidador.validaEventoCancelamentoTributacaoSimplesNacionalNFCom(FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional().toString()));
    }
}
