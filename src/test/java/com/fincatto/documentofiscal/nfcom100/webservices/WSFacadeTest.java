package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocolo;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComProcessado;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.net.ssl.SSLContext;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;

/**
 * Emissao da NFCom de ponta a ponta: configuracao, chave e QR Code, assinatura, validacao antes do envio,
 * endereco do autorizador, envelope GZip/Base64 com o SOAP action, e leitura do retorno, com um servidor HTTP
 * local no lugar do autorizador (mesmo padrao do {@code WSRecepcaoEventoTest}).
 */
public class WSFacadeTest {

    private static final String PREFIXO_DADOS = "<nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcao\">";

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

    private static NFCom getNFComDaUFDaConfiguracao() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoUF(DFUnidadeFederativa.SC);
        return nfcom;
    }

    @Test
    public void deveAssinarNFComPeloFacadeComACertificacaoDaConfiguracao() throws Exception {
        try (WSFacade facade = new WSFacade(new NFComConfigFake())) {
            final String xml = facade.getNFComAssinada(WSFacadeTest.getNFComDaUFDaConfiguracao()).toString();

            Assertions.assertTrue(DFXMLValidador.validaNFCom(xml));
            Assertions.assertTrue(DFAssinaturaDigital.isValida(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))));
        }
    }

    @Test
    public void deveResolverOEnderecoDaRecepcaoPelaUFEAmbienteDaConfiguracao() {
        Assertions.assertEquals("https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComRecepcao/NFComRecepcao.asmx", new WSRecepcaoNFCom(new NFComConfigFake(), null).getEndpointRecepcao());
    }

    @Test
    public void deveEmitirNFComEReceberOProtocoloDeAutorizacao() throws Exception {
        final NFComConfigFake config = new NFComConfigFake();
        this.httpClient = new DFHttpClient(SSLContext.getDefault(), config);
        final WSRecepcaoNFCom wsRecepcao = new WSRecepcaoNFCom(config, this.httpClient);
        final NFCom assinada = wsRecepcao.getNFComAssinada(WSFacadeTest.getNFComDaUFDaConfiguracao());
        final String chave = assinada.getInfo().getChaveAcesso();

        final NFComEnvioRetorno autorizacao = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
        autorizacao.getProtocolo().getProtocoloInfo().setChave(chave);
        autorizacao.getProtocolo().getProtocoloInfo().setValidador(assinada.getAssinatura().getSignedInfo().getReference().getDigestValue());
        final StringBuilder nfcomRecebida = new StringBuilder();
        final StringBuilder contentTypeRecebido = new StringBuilder();
        final String endpoint = this.iniciarServidor(exchange -> {
            contentTypeRecebido.append(exchange.getRequestHeaders().getFirst("Content-Type"));
            nfcomRecebida.append(WSFacadeTest.descompactarNFCom(WSFacadeTest.lerCorpo(exchange)));
            WSFacadeTest.responder(exchange, WSFacadeTest.envelopeComResultado(autorizacao.toString()));
        });

        final NFComEnvioRetorno retorno = wsRecepcao.comunica(assinada.toString(), endpoint);

        Assertions.assertTrue(contentTypeRecebido.toString().contains("http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcao/nfcomRecepcao"));
        Assertions.assertEquals(assinada.toString(), nfcomRecebida.toString());
        Assertions.assertEquals("100", retorno.getStatus());
        final NFComProtocolo protocolo = retorno.getProtocolo();
        Assertions.assertEquals(chave, protocolo.getProtocoloInfo().getChave());
        Assertions.assertEquals("3432600000012345", protocolo.getProtocoloInfo().getNumeroProtocolo());

        final NFComProcessado processado = new NFComProcessado();
        processado.setVersao(NFComConfig.VERSAO);
        processado.setNfcom(assinada);
        processado.setProtocolo(protocolo);
        Assertions.assertTrue(DFXMLValidador.validaNFComProcessado(processado.toString()));
    }

    @Test
    public void deveDevolverRejeicaoSemProtocolo() throws Exception {
        final NFComConfigFake config = new NFComConfigFake();
        this.httpClient = new DFHttpClient(SSLContext.getDefault(), config);
        final WSRecepcaoNFCom wsRecepcao = new WSRecepcaoNFCom(config, this.httpClient);
        final NFCom assinada = wsRecepcao.getNFComAssinada(WSFacadeTest.getNFComDaUFDaConfiguracao());

        final NFComEnvioRetorno rejeicao = FabricaDeObjetosFakeNFCom.getNFComEnvioRetorno();
        rejeicao.setStatus("225");
        rejeicao.setMotivo("Rejeicao: Falha no Schema XML da NFCom");
        rejeicao.setProtocolo(null);
        final String endpoint = this.iniciarServidor(exchange -> {
            WSFacadeTest.lerCorpo(exchange);
            WSFacadeTest.responder(exchange, WSFacadeTest.envelopeComResultado(rejeicao.toString()));
        });

        final NFComEnvioRetorno retorno = wsRecepcao.comunica(assinada.toString(), endpoint);

        Assertions.assertEquals("225", retorno.getStatus());
        Assertions.assertEquals("Rejeicao: Falha no Schema XML da NFCom", retorno.getMotivo());
        Assertions.assertNull(retorno.getProtocolo());
    }

    @Test
    public void naoDeveTransmitirNFComInconsistente() throws Exception {
        final NFComConfigFake config = new NFComConfigFake();
        this.httpClient = new DFHttpClient(SSLContext.getDefault(), config);
        final WSRecepcaoNFCom wsRecepcao = new WSRecepcaoNFCom(config, this.httpClient);
        final String xmlAlterado = wsRecepcao.getNFComAssinada(WSFacadeTest.getNFComDaUFDaConfiguracao()).toString().replace("<nNF>123</nNF>", "<nNF>124</nNF>");
        final StringBuilder chamadas = new StringBuilder();
        final String endpoint = this.iniciarServidor(exchange -> {
            chamadas.append('x');
            WSFacadeTest.responder(exchange, "");
        });

        Assertions.assertThrows(IllegalArgumentException.class, () -> wsRecepcao.comunica(xmlAlterado, endpoint));
        Assertions.assertEquals("", chamadas.toString());
    }

    private static String descompactarNFCom(final String envelope) {
        final int inicio = envelope.indexOf(WSFacadeTest.PREFIXO_DADOS) + WSFacadeTest.PREFIXO_DADOS.length();
        final String conteudo = envelope.substring(inicio, envelope.indexOf("</nfcomDadosMsg>"));
        try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(conteudo)))) {
            return new String(gzip.readAllBytes(), StandardCharsets.UTF_8);
        } catch (final IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String envelopeComResultado(final String xmlNegocio) {
        return "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\">"
                + "<soap:Body>"
                + "<nfcomResultMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcao\">"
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

    private static void responder(final HttpExchange exchange, final String corpo) throws IOException {
        final byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(200, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private static String lerCorpo(final HttpExchange exchange) {
        try (InputStream entrada = exchange.getRequestBody()) {
            return new String(entrada.readAllBytes(), StandardCharsets.UTF_8);
        } catch (final IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
