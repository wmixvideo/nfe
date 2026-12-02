package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIS;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import java.io.StringReader;
import java.math.BigDecimal;

public class NFNotaInfoItemImpostoISTest {

    // TIS nao e elemento raiz no XSD: o wrapper inclui os tipos do pacote ativo e declara a raiz
    private static final String XSD_WRAPPER = "<xs:schema xmlns:xs=\"http://www.w3.org/2001/XMLSchema\" elementFormDefault=\"qualified\">"
            + "<xs:include schemaLocation=\"DFeTiposBasicos_v1.00.xsd\"/>"
            + "<xs:element name=\"NFNotaInfoItemImpostoIS\" type=\"TIS\"/>"
            + "</xs:schema>";

    @Test
    public void naoDevePermitirAdRemISComTamanhoInvalido() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1000")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1234.56")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1.12345")));
    }

    @Test
    public void naoDevePermitirPISComTamanhoInvalido() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        Assertions.assertThrows(NumberFormatException.class, () -> is.setPIS(new BigDecimal("1234.56")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setPIS(new BigDecimal("1.12345")));
    }

    @Test
    public void setPISEspecDeveManterCompatibilidadeComAdRemIS() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setPISEspec(new BigDecimal("1.5"));
        Assertions.assertEquals("1.50", is.getAdRemIS());
        Assertions.assertEquals("1.50", is.getPISEspec());
    }

    @Test
    public void naoDeveGerarCamposOpcionaisNulos() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setCstIS(NFNotaInfoImpostoTributacaoIS.TRIBUTACAO_INTEGRAL);
        is.setCClassTribIS("000001");
        Assertions.assertEquals("<NFNotaInfoItemImpostoIS><CSTIS>000</CSTIS><cClassTribIS>000001</cClassTribIS></NFNotaInfoItemImpostoIS>", is.toString());
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() throws Exception {
        final String xmlEsperado = "<NFNotaInfoItemImpostoIS><CSTIS>000</CSTIS><cClassTribIS>000001</cClassTribIS><vBCIS>1000.00</vBCIS><pIS>10.00</pIS><adRemIS>2.50</adRemIS><uTrib>UN</uTrib><qTrib>3.0000</qTrib><vIS>107.50</vIS></NFNotaInfoItemImpostoIS>";
        final String xml = getISCompleto().toString();
        Assertions.assertEquals(xmlEsperado, xml);

        final StreamSource xsd = new StreamSource(new StringReader(XSD_WRAPPER),
                getClass().getClassLoader().getResource("schemas/PL_010g_v1.03/").toString() + "wrapper.xsd");
        SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(xsd).newValidator().validate(new StreamSource(new StringReader(xml)));
    }

    private static NFNotaInfoItemImpostoIS getISCompleto() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setCstIS(NFNotaInfoImpostoTributacaoIS.TRIBUTACAO_INTEGRAL);
        is.setCClassTribIS("000001");
        is.setVBCIS(new BigDecimal("1000"));
        is.setPIS(new BigDecimal("10"));
        is.setAdRemIS(new BigDecimal("2.5000"));
        is.setUTrib("UN");
        is.setQTrib(new BigDecimal("3"));
        is.setVIS(new BigDecimal("107.50"));
        return is;
    }
}
