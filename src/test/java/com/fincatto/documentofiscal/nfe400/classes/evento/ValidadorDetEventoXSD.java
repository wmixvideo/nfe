package com.fincatto.documentofiscal.nfe400.classes.evento;

import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import java.io.IOException;
import java.io.StringReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Valida o detEvento gerado pela biblioteca contra o XSD do evento no pacote PL_010i_v1.02
 * (schemas/PL_010i_v1.02/Evento/e&lt;codigo&gt;_v1.00.xsd).
 * <p>
 * Os XSDs de evento declaram detEvento como raiz no namespace da NF-e. Como as classes serializam o
 * detEvento sem namespace e, em alguns casos, com o nome da classe como raiz, a raiz e renomeada para
 * detEvento e recebe o namespace antes da validacao.
 */
public final class ValidadorDetEventoXSD {

    private static final String PACOTE = "schemas/PL_010i_v1.02/Evento/";
    private static final Pattern RAIZ = Pattern.compile("^<([A-Za-z0-9_]+)([\\s>])(.*)</\\1>$", Pattern.DOTALL);

    private ValidadorDetEventoXSD() {
    }

    public static void valida(final String codigoEvento, final String xml) throws IOException, SAXException {
        final String caminho = PACOTE + "e" + codigoEvento + "_v1.00.xsd";
        final URL xsd = ValidadorDetEventoXSD.class.getClassLoader().getResource(caminho);
        if (xsd == null) {
            throw new IllegalStateException("Schema nao encontrado no classpath: " + caminho);
        }
        final Matcher matcher = RAIZ.matcher(xml.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("XML sem elemento raiz reconhecivel: " + xml);
        }
        final String detEvento = "<detEvento xmlns=\"http://www.portalfiscal.inf.br/nfe\"" + matcher.group(2) + matcher.group(3) + "</detEvento>";
        SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI)
                .newSchema(new StreamSource(xsd.toString()))
                .newValidator()
                .validate(new StreamSource(new StringReader(detEvento)));
    }
}
