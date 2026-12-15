package com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnviaEventoCancelamentoVinculacaoPagamentoTest {

    @Test
    public void naoDevePermitirProtocoloAutorizacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoCancelamentoVinculacaoPagamento().setProtocoloAutorizacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoCancelamentoVinculacaoPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamentoVinculacaoPagamento();
            objeto.setProtocoloAutorizacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirProtocoloVinculacaoPagamentoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoCancelamentoVinculacaoPagamento().setProtocoloVinculacaoPagamento("123"));
    }

    @Test
    public void naoDevePermitirProtocoloVinculacaoPagamentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoCancelamentoVinculacaoPagamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamentoVinculacaoPagamento();
            objeto.setProtocoloVinculacaoPagamento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<evCancVincPgto xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><descEvento>Cancelamento da vinculação do pagamento</descEvento><nProt>3432600000012345</nProt><nProtVincPgto>3432600000012347</nProtVincPgto></evCancVincPgto>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamentoVinculacaoPagamento().toString());
    }

    @Test
    public void deveGerarXMLValidoNoXSD() throws Exception {
        Assertions.assertTrue(DFXMLValidador.validaEventoCancelamentoVinculacaoPagamentoNFCom(FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamentoVinculacaoPagamento().toString()));
    }
}
