package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe310.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.cadastro.NFRetornoConsultaCadastro;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.net.ssl.SSLContext;

/**
 * O Mato Grosso (MT) e a unica UF cujo WSDL de consulta de cadastro tem um nivel extra de
 * aninhamento no corpo SOAP (envolvia {@code <nfeDadosMsg>} dentro de um {@code <consultaCadastro>};
 * todas as outras UFs usam {@code <nfeDadosMsg>} direto no corpo, como o restante do nfe400). Este teste garante que
 * {@link WSConsultaCadastro#construirEnvelope} reproduz as duas formas corretamente.
 *
 * @author Marcos Lombardi de Andrade
 */
public class WSConsultaCadastroTest {

    private static final String XML_CONSULTA = "<consCad xmlns=\"http://www.portalfiscal.inf.br/nfe\" versao=\"2.00\"><infCons><cnpj>12345678000199</cnpj></infCons></consCad>";

    @Test
    public void paraMtDeveEnvolverNfeDadosMsgDentroDeConsultaCadastro() {
        final String envelope = WSConsultaCadastro.construirEnvelope(DFUnidadeFederativa.MT, XML_CONSULTA);

        Assertions.assertTrue(envelope.contains("<consultaCadastro xmlns=\"http://www.portalfiscal.inf.br/nfe/wsdl/CadConsultaCadastro4\">"));
        Assertions.assertTrue(envelope.contains("<nfeDadosMsg>" + XML_CONSULTA + "</nfeDadosMsg>"));
        Assertions.assertTrue(envelope.contains("</consultaCadastro>"));
    }

    @Test
    public void paraOutrasUfsDeveUsarNfeDadosMsgDiretoNoCorpo() {
        final String envelope = WSConsultaCadastro.construirEnvelope(DFUnidadeFederativa.SC, XML_CONSULTA);

        Assertions.assertTrue(envelope.contains("<nfeDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfe/wsdl/CadConsultaCadastro4\">" + XML_CONSULTA + "</nfeDadosMsg>"));
        Assertions.assertFalse(envelope.contains("<consultaCadastro"));
    }

    @Test
    public void deveUsarActionConsultaCadastroSemNumero() {
        Assertions.assertEquals("http://www.portalfiscal.inf.br/nfe/wsdl/CadConsultaCadastro4/consultaCadastro", WSConsultaCadastro.SOAP_ACTION);
    }

    @Test
    public void retornoNuloDaSefazDeveDevolverNull() throws Exception {
        // resposta real da SEFAZ-MG quando nao ha dados do contribuinte
        final String retorno = "<retConsCad xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:nil=\"true\" xmlns=\"http://www.portalfiscal.inf.br/nfe/wsdl/CadConsultaCadastro4\"/>";

        Assertions.assertNull(consultaComRetorno(retorno));
    }

    @Test
    public void retornoComDadosDeveSerLido() throws Exception {
        final String retorno = "<retConsCad versao=\"2.00\" xmlns=\"http://www.portalfiscal.inf.br/nfe\"><infCons><verAplic>1</verAplic><cStat>259</cStat><xMotivo>CNPJ nao cadastrado</xMotivo><UF>MG</UF><CNPJ>12345678000199</CNPJ><dhCons>2026-12-07T22:09:54-03:00</dhCons><cUF>31</cUF></infCons></retConsCad>";

        Assertions.assertEquals("259", consultaComRetorno(retorno).getDados().getStatusResposta());
    }

    private static NFRetornoConsultaCadastro consultaComRetorno(final String retorno) throws Exception {
        final String resposta = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\"><soap:Body><nfeResultMsg xmlns=\"http://www.portalfiscal.inf.br/nfe/wsdl/CadConsultaCadastro4\">" + retorno + "</nfeResultMsg></soap:Body></soap:Envelope>";
        final NFeConfigFake config = new NFeConfigFake();
        try (DFHttpClient httpClient = new DFHttpClient(SSLContext.getDefault(), config) {
            @Override
            public String postSoap(final String endpoint, final String soapAction, final String envelopeXml) {
                return resposta;
            }
        }) {
            return new WSConsultaCadastro(config, httpClient).consultaCadastro("12345678000199", DFUnidadeFederativa.MG);
        }
    }
}
