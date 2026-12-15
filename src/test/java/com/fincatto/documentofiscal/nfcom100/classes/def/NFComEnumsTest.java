package com.fincatto.documentofiscal.nfcom100.classes.def;

import com.fincatto.documentofiscal.transformers.DFRegistryMatcher;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

public class NFComEnumsTest {

    private static final Class<?>[] ENUMS = {
            NFComFinalidade.class,
            NFComIndicadorIEDestinatario.class,
            NFComModeloNotaReferenciada.class,
            NFComMotivoSubstituicao.class,
            NFComRegimeIBSCBS.class,
            NFComRegimeTributario.class,
            NFComSituacaoTributariaICMS.class,
            NFComSituacaoTributariaPISCOFINS.class,
            NFComTipoAssinante.class,
            NFComTipoEmissao.class,
            NFComTipoEnteGovernamental.class,
            NFComTipoFaturamento.class,
            NFComTipoOperacaoCompraGovernamental.class,
            NFComTipoPagamentoAntecipado.class,
            NFComTipoProcesso.class,
            NFComTipoReceitaBrutaSimplesNacional.class,
            NFComTipoRessarcimento.class,
            NFComTipoServicoUtilizado.class,
            NFComUnidadeMedida.class,
    };

    @Test
    public void valueOfCodigoDeveVoltarAoMesmoValor() throws Exception {
        for (final Class<?> classe : ENUMS) {
            final Method getCodigo = classe.getMethod("getCodigo");
            final Method getDescricao = classe.getMethod("getDescricao");
            final Method valueOfCodigo = classe.getMethod("valueOfCodigo", String.class);
            for (final Object valor : classe.getEnumConstants()) {
                final String codigo = (String) getCodigo.invoke(valor);
                Assertions.assertEquals(valor, valueOfCodigo.invoke(null, codigo), classe.getSimpleName());
                Assertions.assertEquals(codigo + " - " + getDescricao.invoke(valor), valor.toString(), classe.getSimpleName());
            }
            Assertions.assertNull(valueOfCodigo.invoke(null, "codigo-inexistente"), classe.getSimpleName());
        }
    }

    @Test
    public void transformersDevemEstarRegistrados() throws Exception {
        final DFRegistryMatcher matcher = new DFRegistryMatcher();
        for (final Class<?> classe : ENUMS) {
            Assertions.assertNotNull(matcher.match(classe), classe.getSimpleName());
        }
    }
}
