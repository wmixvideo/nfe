package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSConsultaTest {

    @Test
    public void deveMontarEnvelopeSemSoapHeader() {
        final String envelope = WSConsulta.montarEnvelope("<consSitNFCom/>");

        Assertions.assertEquals("<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComConsulta\"><consSitNFCom/></nfcomDadosMsg>"
                + "</soap:Body>"
                + "</soap:Envelope>", envelope);
    }

    @Test
    public void deveGerarDadosDaConsultaDaNota() {
        final WSConsulta wsConsulta = new WSConsulta(new NFComConfigFake(), null);
        Assertions.assertEquals("<consSitNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><xServ>CONSULTAR</xServ><chNFCom>" + FabricaDeObjetosFakeNFCom.CHAVE_ACESSO + "</chNFCom></consSitNFCom>",
                wsConsulta.gerarDadosConsulta(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO).toString());
    }

    @Test
    public void naoDeveConsultarChaveDeOutroModelo() {
        final WSConsulta wsConsulta = new WSConsulta(new NFComConfigFake(), null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsConsulta.consultaNota("42260512345678000195550010000001231000000016"));
    }

    @Test
    public void naoDeveConsultarChaveComLetraForaDoCnpj() {
        final WSConsulta wsConsulta = new WSConsulta(new NFComConfigFake(), null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsConsulta.consultaNota("4226051234567800019562001000000123100000001A"));
    }

    @Test
    public void naoDeveConsultarChaveComDigitoVerificadorErrado() {
        final WSConsulta wsConsulta = new WSConsulta(new NFComConfigFake(), null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> wsConsulta.consultaNota(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO.substring(0, 43) + "7"));
    }
}
