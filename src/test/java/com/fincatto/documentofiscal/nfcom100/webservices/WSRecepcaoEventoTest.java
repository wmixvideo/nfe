package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.utils.DFSoapFaultException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.net.ssl.SSLContext;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Pina o envelope SOAP 1.2 e o SOAP action enviados por {@link WSRecepcaoEvento} e a leitura do
 * {@code retEventoNFCom} devolvido dentro do {@code nfcomResultMsg}, contra um servidor HTTP local
 * (mesmo padrao do {@code WSTransporteEventoTest} do mdfe3).
 */
public class WSRecepcaoEventoTest {

    private HttpServer servidor;
    private DFHttpClient httpClient;

    @AfterEach
    public void encerraClienteEServidor() throws IOException {
        if (this.httpClient != null) {
            this.httpClient.close();
        }
        if (this.servidor != null) {
            this.servidor.stop(0);
        }
    }

    @Test
    public void deveEnviarOEventoNoNfcomDadosMsgELerORetornoDoNfcomResultMsg() throws Exception {
        final String xmlAssinado = FabricaDeObjetosFakeNFCom.getNFComEvento().toString();
        final String retornoEsperado = FabricaDeObjetosFakeNFCom.getNFComEventoRetorno().toString();
        final StringBuilder corpoRecebido = new StringBuilder();
        final StringBuilder contentTypeRecebido = new StringBuilder();

        final String endpoint = this.iniciarServidor(exchange -> {
            contentTypeRecebido.append(exchange.getRequestHeaders().getFirst("Content-Type"));
            corpoRecebido.append(WSRecepcaoEventoTest.lerCorpo(exchange));
            WSRecepcaoEventoTest.responder(exchange, 200, WSRecepcaoEventoTest.envelopeComResultado(retornoEsperado));
        });
        this.httpClient = new DFHttpClient(SSLContext.getDefault(), new NFComConfigFake());

        final String xmlResultado = WSRecepcaoEvento.enviarEvento(this.httpClient, endpoint, xmlAssinado);

        Assertions.assertTrue(contentTypeRecebido.toString().contains("http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcaoEvento/nfcomRecepcaoEvento"));
        Assertions.assertEquals("<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcaoEvento\">" + xmlAssinado + "</nfcomDadosMsg>"
                + "</soap:Body>"
                + "</soap:Envelope>", corpoRecebido.toString());
        final NFComEventoRetorno retorno = new DFPersister().read(NFComEventoRetorno.class, xmlResultado);
        Assertions.assertEquals("135", retorno.getInfoEventoRetorno().getStatus());
        Assertions.assertEquals("3432600000012346", retorno.getInfoEventoRetorno().getNumeroProtocolo());
    }

    @Test
    public void deveLancarDFSoapFaultExceptionQuandoOAutorizadorDevolverSoapFault() throws Exception {
        final String respostaComFault = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<soap:Fault>"
                + "<soap:Code><soap:Value>soap:Receiver</soap:Value></soap:Code>"
                + "<soap:Reason><soap:Text xml:lang=\"pt\">Rejeicao: evento invalido</soap:Text></soap:Reason>"
                + "</soap:Fault>"
                + "</soap:Body>"
                + "</soap:Envelope>";
        final String endpoint = this.iniciarServidor(exchange -> WSRecepcaoEventoTest.responder(exchange, 200, respostaComFault));
        this.httpClient = new DFHttpClient(SSLContext.getDefault(), new NFComConfigFake());

        final DFSoapFaultException excecao = Assertions.assertThrows(DFSoapFaultException.class, () -> WSRecepcaoEvento.enviarEvento(this.httpClient, endpoint, "<eventoNFCom/>"));
        Assertions.assertEquals("Rejeicao: evento invalido", excecao.getMessage());
    }

    private static String envelopeComResultado(final String xmlNegocio) {
        return "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomResultMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcaoEvento\">"
                + xmlNegocio
                + "</nfcomResultMsg>"
                + "</soap:Body>"
                + "</soap:Envelope>";
    }

    private String iniciarServidor(final HttpHandler handler) throws IOException {
        this.servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        this.servidor.createContext("/", handler);
        this.servidor.start();
        return "http://localhost:" + this.servidor.getAddress().getPort() + "/";
    }

    private static void responder(final HttpExchange exchange, final int statusCode, final String corpo) throws IOException {
        final byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private static String lerCorpo(final HttpExchange exchange) {
        try (InputStream entrada = exchange.getRequestBody()) {
            final ByteArrayOutputStream saida = new ByteArrayOutputStream();
            final byte[] buffer = new byte[1024];
            int lidos;
            while ((lidos = entrada.read(buffer)) != -1) {
                saida.write(buffer, 0, lidos);
            }
            return new String(saida.toByteArray(), StandardCharsets.UTF_8);
        } catch (final IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
