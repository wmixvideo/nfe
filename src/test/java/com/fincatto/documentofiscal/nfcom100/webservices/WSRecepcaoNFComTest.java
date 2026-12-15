package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComFinalidade;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.parsers.NFComChaveParser;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraChave;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraQRCode;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.zip.GZIPInputStream;

public class WSRecepcaoNFComTest {

    @Test
    public void deveMontarEnvelopeComANFComCompactadaEmGZipBase64() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFCom().toString();
        final String envelope = WSRecepcaoNFCom.montarEnvelope(xml);

        final String prefixo = "<soap:Envelope xmlns:soap=\"http://www.w3.org/2003/05/soap-envelope\"><soap:Body><nfcomDadosMsg xmlns=\"http://www.portalfiscal.inf.br/nfcom/wsdl/NFComRecepcao\">";
        final String sufixo = "</nfcomDadosMsg></soap:Body></soap:Envelope>";
        Assertions.assertTrue(envelope.startsWith(prefixo));
        Assertions.assertTrue(envelope.endsWith(sufixo));
        Assertions.assertFalse(envelope.contains("soap:Header"));

        final String conteudo = envelope.substring(prefixo.length(), envelope.length() - sufixo.length());
        try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(conteudo)))) {
            Assertions.assertEquals(xml, new String(gzip.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    @Test
    public void deveRecalcularChaveDesatualizadaAoAssinar() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        final String identificadorAntigo = nfcom.getInfo().getIdentificador();
        nfcom.getInfo().getIdentificacao().setNumero(124);

        final NFCom assinada = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom);

        final String chave = assinada.getInfo().getChaveAcesso();
        Assertions.assertNotEquals(identificadorAntigo, assinada.getInfo().getIdentificador());
        Assertions.assertEquals(new NFComGeraChave(assinada).getChaveAcesso(), chave);
        Assertions.assertEquals("000000124", new NFComChaveParser(chave).getNumero());
        Assertions.assertEquals(chave.substring(43), assinada.getInfo().getIdentificacao().getDigitoVerificador());
    }

    @Test
    public void deveGerarQRCodeComAChaveDoIdAoAssinar() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setNumero(124);

        final NFCom assinada = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom);

        Assertions.assertTrue(assinada.getInfoSuplementar().getQrCode().contains("chNFCom=" + assinada.getInfo().getChaveAcesso() + "&"));
    }

    @Test
    public void deveManterCodigoNumericoInformadoAoAssinar() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoNumerico("7654321");

        final NFCom assinada = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom);

        Assertions.assertEquals("7654321", assinada.getInfo().getIdentificacao().getCodigoNumerico());
        Assertions.assertEquals("7654321", new NFComChaveParser(assinada.getInfo().getChaveAcesso()).getCodigoNumerico());
    }

    @Test
    public void deveSortearCodigoNumericoQuandoNaoInformado() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoNumerico(null);

        final NFCom assinada = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom);

        Assertions.assertTrue(assinada.getInfo().getIdentificacao().getCodigoNumerico().matches("[0-9]{7}"));
    }

    @Test
    public void nfcomAssinadaDeveSerValidaNoSchemaEComAssinaturaValida() throws Exception {
        final NFCom assinada = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(FabricaDeObjetosFakeNFCom.getNFCom());
        final String xml = assinada.toString();

        Assertions.assertTrue(DFXMLValidador.validaNFCom(xml));
        Assertions.assertTrue(DFAssinaturaDigital.isValida(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))));
    }

    private static String getNFComAssinadaSC() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoUF(DFUnidadeFederativa.SC);
        return new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom).toString();
    }

    @Test
    public void deveAceitarNFComAssinadaConsistente() throws Exception {
        final String xml = WSRecepcaoNFComTest.getNFComAssinadaSC();
        Assertions.assertDoesNotThrow(() -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xml));
    }

    @Test
    public void deveRecusarNFComAssinadaComChaveDesatualizada() throws Exception {
        final String xml = WSRecepcaoNFComTest.getNFComAssinadaSC().replace("<nNF>123</nNF>", "<nNF>124</nNF>");
        Assertions.assertTrue(DFXMLValidador.validaNFCom(xml));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xml));
    }

    @Test
    public void deveRecusarNFComAssinadaComDigitoVerificadorDiferenteDaChave() throws Exception {
        final String xml = WSRecepcaoNFComTest.getNFComAssinadaSC();
        final String cDV = xml.substring(xml.indexOf("<cDV>") + 5, xml.indexOf("</cDV>"));
        final String xmlAlterado = xml.replace("<cDV>" + cDV + "</cDV>", "<cDV>" + ((Integer.parseInt(cDV) + 1) % 10) + "</cDV>");
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xmlAlterado));
    }

    @Test
    public void deveRecusarNFComAssinadaComQRCodeDeOutraChave() throws Exception {
        final String xml = WSRecepcaoNFComTest.getNFComAssinadaSC();
        final String xmlAlterado = xml.replace("chNFCom=" + new DFPersister().read(NFCom.class, xml).getInfo().getChaveAcesso(), "chNFCom=" + FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xmlAlterado));
    }

    @Test
    public void deveRecusarNFComDeUFDiferenteDaConfiguracao() throws Exception {
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(FabricaDeObjetosFakeNFCom.getNFCom()).toString();
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xml));
    }

    @Test
    public void deveRecusarNFComDeAmbienteDiferenteDaConfiguracao() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoUF(DFUnidadeFederativa.SC);
        nfcom.getInfo().getIdentificacao().setAmbiente(DFAmbiente.PRODUCAO);
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom).toString();
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xml));
    }

    @Test
    public void deveRecusarNFComAssinadaComQRCodeDeOutroAmbiente() throws Exception {
        final String xml = WSRecepcaoNFComTest.getNFComAssinadaSC();
        Assertions.assertTrue(xml.contains("&tpAmb=2"));
        final String xmlAlterado = xml.replace("&tpAmb=2", "&tpAmb=1");
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xmlAlterado));
    }

    private static NFCom getNFComEmContingenciaSC() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoUF(DFUnidadeFederativa.SC);
        nfcom.getInfo().getIdentificacao().setTipoEmissao(NFComTipoEmissao.CONTINGENCIA);
        nfcom.getInfo().getIdentificacao().setDataHoraContingencia(nfcom.getInfo().getIdentificacao().getDataHoraEmissao().minusHours(1));
        nfcom.getInfo().getIdentificacao().setJustificativaContingencia("Autorizador fora do ar");
        return nfcom;
    }

    @Test
    public void deveAceitarNFComEmContingenciaComDataEJustificativa() throws Exception {
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(WSRecepcaoNFComTest.getNFComEmContingenciaSC()).toString();
        Assertions.assertTrue(xml.contains("&sign="));
        Assertions.assertDoesNotThrow(() -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xml));
    }

    @Test
    public void naoDeveAssinarNFComEmContingenciaSemDataEJustificativa() throws Exception {
        final NFCom nfcom = WSRecepcaoNFComTest.getNFComEmContingenciaSC();
        nfcom.getInfo().getIdentificacao().setDataHoraContingencia(null);
        nfcom.getInfo().getIdentificacao().setJustificativaContingencia(null);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom));
    }

    @Test
    public void deveRecusarNFComAssinadaEmContingenciaSemDataEJustificativa() throws Exception {
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(WSRecepcaoNFComTest.getNFComEmContingenciaSC()).toString();
        final String xmlAlterado = xml.replaceAll("<dhCont>[^<]*</dhCont><xJust>[^<]*</xJust>", "");
        Assertions.assertNotEquals(xml, xmlAlterado);
        Assertions.assertTrue(DFXMLValidador.validaNFCom(xmlAlterado));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xmlAlterado));
    }

    @Test
    public void naoDeveAssinarNFComEmContingenciaComDataPosteriorAEmissao() throws Exception {
        final NFCom nfcom = WSRecepcaoNFComTest.getNFComEmContingenciaSC();
        nfcom.getInfo().getIdentificacao().setDataHoraContingencia(nfcom.getInfo().getIdentificacao().getDataHoraEmissao().plusMinutes(1));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom));
    }

    @Test
    public void naoDeveAssinarNFComNormalComDadosDeContingencia() throws Exception {
        final NFCom nfcom = WSRecepcaoNFComTest.getNFComEmContingenciaSC();
        nfcom.getInfo().getIdentificacao().setTipoEmissao(NFComTipoEmissao.NORMAL);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom));
    }

    @Test
    public void naoDeveAssinarNFComDeAjusteEmContingencia() throws Exception {
        final NFCom nfcom = WSRecepcaoNFComTest.getNFComEmContingenciaSC();
        nfcom.getInfo().getIdentificacao().setFinalidade(NFComFinalidade.AJUSTE);
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(nfcom));
    }

    @Test
    public void deveRecusarNFComAssinadaDeAjusteEmContingencia() throws Exception {
        final NFComConfigFake config = new NFComConfigFake();
        final NFCom nfcom = WSRecepcaoNFComTest.getNFComEmContingenciaSC();
        nfcom.getInfo().getIdentificacao().setFinalidade(NFComFinalidade.AJUSTE);
        final NFComGeraChave geraChave = new NFComGeraChave(nfcom);
        nfcom.getInfo().getIdentificacao().setDigitoVerificador(String.valueOf(geraChave.getDV()));
        nfcom.getInfo().setIdentificador(geraChave.getChaveAcesso());
        nfcom.getInfoSuplementar().setQrCode(new NFComGeraQRCode(nfcom, config).getQRCode());
        final String xml = new DFAssinaturaDigital(config).assinarDocumento(nfcom.toString(), "infNFCom");

        Assertions.assertTrue(DFXMLValidador.validaNFCom(xml));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(config, null).validaNFComAssinada(xml));
    }

    @Test
    public void deveRecusarNFComEmContingenciaComSignQueNaoEAssinaturaDaChave() throws Exception {
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(WSRecepcaoNFComTest.getNFComEmContingenciaSC()).toString();
        final String xmlAlterado = xml.replaceAll("&sign=[^\\]]*", "&sign=YWJj");
        Assertions.assertTrue(xmlAlterado.contains("&sign=YWJj]]>"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(new NFComConfigFake(), null).validaNFComAssinada(xmlAlterado));
    }

    @Test
    public void deveRecusarNFComEmContingenciaComSignDeOutraChave() throws Exception {
        final NFComConfigFake config = new NFComConfigFake();
        final String xml = new WSRecepcaoNFCom(config, null).getNFComAssinada(WSRecepcaoNFComTest.getNFComEmContingenciaSC()).toString();
        final String signDeOutraChave = new DFAssinaturaDigital(config).assinarString(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        final String xmlAlterado = xml.replaceAll("&sign=[^\\]]*", Matcher.quoteReplacement("&sign=" + signDeOutraChave));
        Assertions.assertTrue(xmlAlterado.contains(signDeOutraChave));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new WSRecepcaoNFCom(config, null).validaNFComAssinada(xmlAlterado));
    }

    @Test
    public void deveConferirOSignSemUsarOCertificadoDaConfiguracao() throws Exception {
        final String xml = new WSRecepcaoNFCom(new NFComConfigFake(), null).getNFComAssinada(WSRecepcaoNFComTest.getNFComEmContingenciaSC()).toString();
        // a nota pode ser transmitida depois da troca do certificado que a assinou
        final NFComConfigFake configSemCertificado = new NFComConfigFake() {
            @Override
            public KeyStore getCertificadoKeyStore() {
                throw new IllegalStateException("O certificado da configuracao nao deve ser usado");
            }
        };
        Assertions.assertDoesNotThrow(() -> new WSRecepcaoNFCom(configSemCertificado, null).validaNFComAssinada(xml));
    }
}
