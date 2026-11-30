package com.fincatto.documentofiscal.nfe400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFNotaInfoImpostoTributacaoISTest {

    @Test
    public void deveConterApenasOsCodigosOficiaisDoImpostoSeletivo() {
        final String[] codigos = {"000", "100", "200", "300", "400", "500", "600"};
        Assertions.assertEquals(codigos.length, NFNotaInfoImpostoTributacaoIS.values().length);
        for (final String codigo : codigos) {
            Assertions.assertEquals(codigo, NFNotaInfoImpostoTributacaoIS.valueOfCodigo(codigo).getCodigo());
        }
    }

    @Test
    public void deveMapearSignificadoOficial() {
        Assertions.assertEquals(NFNotaInfoImpostoTributacaoIS.NAO_OCORRENCIA_FATO_GERADOR, NFNotaInfoImpostoTributacaoIS.valueOfCodigo("200"));
        Assertions.assertEquals(NFNotaInfoImpostoTributacaoIS.SUSPENSAO, NFNotaInfoImpostoTributacaoIS.valueOfCodigo("400"));
        Assertions.assertEquals(NFNotaInfoImpostoTributacaoIS.ISENCAO, NFNotaInfoImpostoTributacaoIS.valueOfCodigo("600"));
    }

    @Test
    public void codigoDoIbsCbsNaoExisteNoImpostoSeletivo() {
        Assertions.assertNull(NFNotaInfoImpostoTributacaoIS.valueOfCodigo("010"));
        Assertions.assertNull(NFNotaInfoImpostoTributacaoIS.valueOfCodigo("410"));
    }

    @Test
    public void toStringDeveTrazerCodigoEDescricao() {
        Assertions.assertEquals("200 - Não ocorrência do Fato Gerador", NFNotaInfoImpostoTributacaoIS.NAO_OCORRENCIA_FATO_GERADOR.toString());
        Assertions.assertEquals("500 - Alíquota Zero", NFNotaInfoImpostoTributacaoIS.ALIQUOTA_ZERO.toString());
    }
}
