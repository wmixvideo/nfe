package com.fincatto.documentofiscal.nfcom100.classes.evento.cancelamento;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComEnviaEventoCancelamentoTest {

    @Test
    public void naoDevePermitirDescricaoEventoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoCancelamento().setDescricaoEvento("Canc"));
    }

    @Test
    public void naoDevePermitirDescricaoEventoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoCancelamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamento();
            objeto.setDescricaoEvento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoCancelamento().setProtocoloAutorizacao("123"));
    }

    @Test
    public void naoDevePermitirProtocoloAutorizacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoCancelamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamento();
            objeto.setProtocoloAutorizacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirJustificativaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComEnviaEventoCancelamento().setJustificativa("curta"));
    }

    @Test
    public void naoDevePermitirJustificativaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComEnviaEventoCancelamento objeto = FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamento();
            objeto.setJustificativa(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<evCancNFCom xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><descEvento>Cancelamento</descEvento><nProt>3432600000012345</nProt><xJust>Erro na emissao da fatura</xJust></evCancNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamento().toString());
    }
}
