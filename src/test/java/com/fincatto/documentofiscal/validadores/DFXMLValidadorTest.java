package com.fincatto.documentofiscal.validadores;

import com.fincatto.documentofiscal.cte400.classes.evento.creditopresumido.CTeEnviaEventoApropriacaoCreditoPresumido;
import com.fincatto.documentofiscal.cte400.classes.evento.creditopresumido.CTeEnviaEventoApropriacaoCreditoPresumidoTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * O schema compilado e reaproveitado entre validacoes: um XML invalido continua sendo rejeitado
 * depois de um valido (e vice-versa), inclusive com varias threads usando o mesmo schema.
 */
public class DFXMLValidadorTest {

    private static String xmlValido() {
        return CTeEnviaEventoApropriacaoCreditoPresumidoTest.getApropriacao().toString();
    }

    private static String xmlInvalido() {
        final CTeEnviaEventoApropriacaoCreditoPresumido apropriacao = CTeEnviaEventoApropriacaoCreditoPresumidoTest.getApropriacao();
        apropriacao.setDeclaracaoPagamento("Declaro que paguei o transportador");
        return apropriacao.toString();
    }

    @Test
    public void deveValidarCadaXmlIndependenteDoAnteriorComOMesmoSchema() throws Exception {
        final String valido = DFXMLValidadorTest.xmlValido();
        final String invalido = DFXMLValidadorTest.xmlInvalido();
        Assertions.assertThrows(SAXParseException.class, () -> DFXMLValidador.validaEventoApropriacaoCreditoPresumidoCTe400(invalido));
        Assertions.assertTrue(DFXMLValidador.validaEventoApropriacaoCreditoPresumidoCTe400(valido));
        Assertions.assertThrows(SAXParseException.class, () -> DFXMLValidador.validaEventoApropriacaoCreditoPresumidoCTe400(invalido));
        Assertions.assertTrue(DFXMLValidador.validaEventoApropriacaoCreditoPresumidoCTe400(valido));
    }

    @Test
    public void deveValidarEmVariasThreadsComOMesmoSchema() throws Exception {
        final String valido = DFXMLValidadorTest.xmlValido();
        final String invalido = DFXMLValidadorTest.xmlInvalido();
        final ExecutorService executor = Executors.newFixedThreadPool(8);
        try {
            final List<Future<Boolean>> resultados = new ArrayList<>();
            for (int i = 0; i < 200; i++) {
                final String xml = i % 2 == 0 ? valido : invalido;
                resultados.add(executor.submit(() -> {
                    try {
                        return DFXMLValidador.validaEventoApropriacaoCreditoPresumidoCTe400(xml);
                    } catch (final SAXParseException e) {
                        return false;
                    }
                }));
            }
            for (int i = 0; i < resultados.size(); i++) {
                Assertions.assertEquals(i % 2 == 0, resultados.get(i).get(), "validacao " + i);
            }
        } finally {
            executor.shutdownNow();
        }
    }
}
