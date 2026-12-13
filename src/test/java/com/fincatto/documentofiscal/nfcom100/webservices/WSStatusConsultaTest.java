package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSStatusConsultaTest {

    @Test
    public void deveMontarEnvelopeSemSoapHeader() {
        final String envelope = WSStatusConsulta.montarEnvelope("<consStatServNFCom/>");

        Assertions.assertEquals("<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComStatusServico\"><consStatServNFCom/></nfcomDadosMsg>"
                + "</soap:Body>"
                + "</soap:Envelope>", envelope);
        Assertions.assertFalse(envelope.contains("soap:Header"));
    }

    @Test
    public void deveGerarDadosDaConsultaDeStatus() {
        Assertions.assertEquals("<consStatServNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><xServ>STATUS</xServ></consStatServNFCom>",
                WSStatusConsulta.gerarDadosConsulta(new NFComConfigFake()).toString());
    }
}
