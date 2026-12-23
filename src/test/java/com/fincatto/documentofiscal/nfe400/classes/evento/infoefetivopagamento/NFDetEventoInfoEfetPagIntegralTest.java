package com.fincatto.documentofiscal.nfe400.classes.evento.infoefetivopagamento;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFDetEventoInfoEfetPagIntegralTest {

    @Test
    public void naoDevePermitirIndicadorQuitacaoDiferenteDeUm() {
        final NFDetEventoInfoEfetPagIntegral detEvento = new NFDetEventoInfoEfetPagIntegral();
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndicadorQuitacao(0));
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndicadorQuitacao(2));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetEventoInfoEfetPagIntegral detEvento = new NFDetEventoInfoEfetPagIntegral();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Informa\u00e7\u00e3o de efetivo pagamento integral para liberar cr\u00e9dito presumido do adquirente");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setIndicadorQuitacao(1);

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Informa\u00e7\u00e3o de efetivo pagamento integral para liberar cr\u00e9dito presumido do adquirente</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><indQuitacao>1</indQuitacao></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("112110", detEvento.toString());
    }
}
