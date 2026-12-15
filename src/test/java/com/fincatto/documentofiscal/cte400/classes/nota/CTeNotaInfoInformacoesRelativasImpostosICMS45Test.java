package com.fincatto.documentofiscal.cte400.classes.nota;

import com.fincatto.documentofiscal.cte400.classes.CTCodigoSituacaoTributariaICMS;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class CTeNotaInfoInformacoesRelativasImpostosICMS45Test {

    @Test
    public void deveGerarXMLComCSTDoEnumDoCTe400() {
        final CTeNotaInfoInformacoesRelativasImpostosICMS45 icms45 = new CTeNotaInfoInformacoesRelativasImpostosICMS45();
        icms45.setCodigoSituacaoTributaria(CTCodigoSituacaoTributariaICMS.DIFERIMENTO);
        icms45.setValorICMSDesoneracao(new BigDecimal("10"));
        icms45.setCodigoBeneficioFiscal("SC123456");
        Assertions.assertEquals("<ICMS45 xmlns=\"http://www.portalfiscal.inf.br/cte\"><CST>51</CST><vICMSDeson>10.00</vICMSDeson><cBenef>SC123456</cBenef></ICMS45>", icms45.toString());
    }

    @Test
    public void naoDeveGerarCamposOpcionaisQuandoNulos() {
        final CTeNotaInfoInformacoesRelativasImpostosICMS45 icms45 = new CTeNotaInfoInformacoesRelativasImpostosICMS45();
        icms45.setCodigoSituacaoTributaria(CTCodigoSituacaoTributariaICMS.ISENTA);
        Assertions.assertEquals("<ICMS45 xmlns=\"http://www.portalfiscal.inf.br/cte\"><CST>40</CST></ICMS45>", icms45.toString());
    }

    @Test
    public void deveLerCSTDoXML() throws Exception {
        final CTeNotaInfoInformacoesRelativasImpostosICMS45 icms45 = new CTeNotaInfoInformacoesRelativasImpostosICMS45();
        icms45.setCodigoSituacaoTributaria(CTCodigoSituacaoTributariaICMS.NAO_TRIBUTADO);
        final CTeNotaInfoInformacoesRelativasImpostosICMS45 lido = new DFPersister().read(CTeNotaInfoInformacoesRelativasImpostosICMS45.class, icms45.toString());
        Assertions.assertEquals(CTCodigoSituacaoTributariaICMS.NAO_TRIBUTADO, lido.getCodigoSituacaoTributaria());
    }
}
