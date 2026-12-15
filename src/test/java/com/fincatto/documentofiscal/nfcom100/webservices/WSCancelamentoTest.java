package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEvento;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSCancelamentoTest {

    private static final String PROTOCOLO = "3432600000012345";
    private static final String JUSTIFICATIVA = "Erro na emissao da fatura";

    @Test
    public void deveGerarEventoDeCancelamento() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final NFComEvento evento = new WSCancelamento(new NFComConfigFake(), null).gerarDadosCancelamento(chave, WSCancelamentoTest.PROTOCOLO, "  " + WSCancelamentoTest.JUSTIFICATIVA + "  ");
        final NFComInfoEvento info = evento.getInfoEvento();

        Assertions.assertEquals("ID110111" + chave + "001", info.getIdentificador());
        Assertions.assertEquals(55, info.getIdentificador().length());
        Assertions.assertEquals("110111", info.getCodigoEvento());
        Assertions.assertEquals(Integer.valueOf(1), info.getNumeroSequencialEvento());
        Assertions.assertEquals(chave.substring(6, 20), info.getCnpj());
        Assertions.assertEquals(chave, info.getChave());
        Assertions.assertEquals("Cancelamento", info.getDetalheEvento().getCancelamento().getDescricaoEvento());
        Assertions.assertEquals(WSCancelamentoTest.PROTOCOLO, info.getDetalheEvento().getCancelamento().getProtocoloAutorizacao());
        Assertions.assertEquals(WSCancelamentoTest.JUSTIFICATIVA, info.getDetalheEvento().getCancelamento().getJustificativa());
    }

    @Test
    public void deveGerarEventoDeCancelamentoAssinadoValidoNoXSD() throws Exception {
        final String chave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        final String xmlAssinado = new WSCancelamento(new NFComConfigFake(), null).getXmlAssinado(chave, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA);

        Assertions.assertTrue(xmlAssinado.contains("<Signature"));
        Assertions.assertTrue(DFXMLValidador.validaEventoNFCom(xmlAssinado));
    }

    @Test
    public void naoDevePermitirJustificativaCurta() {
        Assertions.assertThrows(IllegalStateException.class, () -> new WSCancelamento(new NFComConfigFake(), null).gerarDadosCancelamento(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, "curta"));
    }

    @Test
    public void naoDeveEnviarEventoDeChaveQueNaoSejaNFCom() {
        final String chaveNFe = FabricaDeObjetosFakeNFCom.CHAVE_ACESSO.substring(0, 20) + "55" + FabricaDeObjetosFakeNFCom.CHAVE_ACESSO.substring(22);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSCancelamento(new NFComConfigFake(), null).cancelaNotaAssinada(chaveNFe, "<eventoNFCom/>"));
    }

    @Test
    public void deveMontarEnvelopeSemSoapHeader() {
        Assertions.assertEquals("<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcaoEvento\"><eventoNFCom/></nfcomDadosMsg>"
                + "</soap:Body>"
                + "</soap:Envelope>", WSRecepcaoEvento.montarEnvelope("<eventoNFCom/>"));
    }

    @Test
    public void deveAceitarEventoAssinadoConsistente() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA);
        Assertions.assertDoesNotThrow(() -> wsCancelamento.validaEventoAssinado(xmlAssinado, FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, "110111"));
    }

    @Test
    public void deveRecusarEventoAssinadoComDetalheInvalidoNoXSDDoEvento() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA)
                .replace("<descEvento>Cancelamento</descEvento>", "<descEvento>Cancelamento da NFCom</descEvento>");
        Assertions.assertTrue(DFXMLValidador.validaEventoNFCom(xmlAssinado));
        Assertions.assertThrows(Exception.class, () -> wsCancelamento.validaEventoAssinado(xmlAssinado, FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, "110111"));
    }

    @Test
    public void deveRecusarEventoAssinadoDeOutraChave() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA);
        final String outraChave = FabricaDeObjetosFakeNFCom.getNFCom().getInfo().getChaveAcesso();
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsCancelamento.validaEventoAssinado(xmlAssinado, outraChave, "110111"));
    }

    @Test
    public void deveRecusarEventoAssinadoDeOutroTipo() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA);
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsCancelamento.validaEventoAssinado(xmlAssinado, FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, "110300"));
    }

    @Test
    public void naoDeveGerarEventoDeChaveComDigitoVerificadorErrado() {
        final String chaveComDVErrado = FabricaDeObjetosFakeNFCom.CHAVE_ACESSO.substring(0, 43) + "7";
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSCancelamento(new NFComConfigFake(), null).gerarDadosCancelamento(chaveComDVErrado, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA));
    }

    @Test
    public void deveRecusarEventoAssinadoDeAmbienteDiferenteDaConfiguracao() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA)
                .replace("<tpAmb>2</tpAmb>", "<tpAmb>1</tpAmb>");
        Assertions.assertTrue(DFXMLValidador.validaEventoNFCom(xmlAssinado));
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsCancelamento.validaEventoAssinado(xmlAssinado, FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, "110111"));
    }

    @Test
    public void deveRecusarEventoAssinadoDeVersaoSemSchema() throws Exception {
        final WSCancelamento wsCancelamento = new WSCancelamento(new NFComConfigFake(), null);
        final String xmlAssinado = wsCancelamento.getXmlAssinado(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA)
                .replace("versaoEvento=\"1.00\"", "versaoEvento=\"1.01\"");
        Assertions.assertTrue(xmlAssinado.contains("versaoEvento=\"1.01\""));
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsCancelamento.validaEventoAssinado(xmlAssinado, FabricaDeObjetosFakeNFCom.CHAVE_ACESSO, "110111"));
    }

    @Test
    public void naoDeveGerarEventoParaChaveComCnpjInvalido() {
        // DV da chave correto, DV do CNPJ (12345678000194) invalido
        final String chave = "42260512345678000194620010000001231000000014";
        final IllegalArgumentException excecao = Assertions.assertThrows(IllegalArgumentException.class, () -> new WSCancelamento(new NFComConfigFake(), null).gerarDadosCancelamento(chave, WSCancelamentoTest.PROTOCOLO, WSCancelamentoTest.JUSTIFICATIVA));
        Assertions.assertTrue(excecao.getMessage().contains("CNPJ"), excecao.getMessage());
    }
}
