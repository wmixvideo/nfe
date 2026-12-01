package com.fincatto.documentofiscal.cte400.classes;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CTeCodigoSituacaoTributariaICMSTest {

    @Test
    public void deveRepresentarOCodigoCorretamente() {
    	Assertions.assertNull(CTCodigoSituacaoTributariaICMS.valueOfCodigo(null));
    	Assertions.assertEquals("00", CTeCodigoSituacaoTributariaICMS.TRIBUTACAO_INTEGRALMENTE.getCodigo());
    	Assertions.assertEquals("10", CTeCodigoSituacaoTributariaICMS.TRIBUTADA_COM_COBRANCA_ICMS_POR_SUBSTITUICAO_TRIBUTARIA.getCodigo());
    	Assertions.assertEquals("20", CTeCodigoSituacaoTributariaICMS.COM_REDUCAO_BASE_CALCULO.getCodigo());
    	Assertions.assertEquals("30", CTeCodigoSituacaoTributariaICMS.ISENTA_OU_NAO_TRIBUTADA_COM_COBRANCA_ICMS_POR_SUBSTITUICAO_TRIBUTARIA.getCodigo());
    	Assertions.assertEquals("40", CTeCodigoSituacaoTributariaICMS.ISENTA.getCodigo());
    	Assertions.assertEquals("41", CTeCodigoSituacaoTributariaICMS.NAO_TRIBUTADO.getCodigo());
    	Assertions.assertEquals("50", CTeCodigoSituacaoTributariaICMS.SUSPENSAO.getCodigo());
    	Assertions.assertEquals("51", CTeCodigoSituacaoTributariaICMS.DIFERIMENTO.getCodigo());
    	Assertions.assertEquals("60", CTeCodigoSituacaoTributariaICMS.ICMS_COBRADO_ANTERIORMENTE_POR_SUBSTITUICAO_TRIBUTARIA.getCodigo());
    	Assertions.assertEquals("70", CTeCodigoSituacaoTributariaICMS.COM_REDUCAO_BASE_CALCULO_COBRANCA_ICMS_POR_SUBSTITUICAO_TRIBUTARIA_ICMS_SUBSTITUICAO_TRIBUTARIA.getCodigo());
    	Assertions.assertEquals("90", CTeCodigoSituacaoTributariaICMS.OUTROS.getCodigo());
    	Assertions.assertEquals("01", CTeCodigoSituacaoTributariaICMS.SIMPLES_NACIONAL.getCodigo());
    }

}
