package com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFDetEventoAceiteCreditoApuracaoTest {

    @Test
    public void deveAceitarApenasIndicadorDeAceitacaoZeroOuUm() {
        final NFDetEventoAceiteCreditoApuracao detEvento = new NFDetEventoAceiteCreditoApuracao();
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndAceitacao(2));
        Assertions.assertThrows(NumberFormatException.class, () -> detEvento.setIndAceitacao(-1));
        detEvento.setIndAceitacao(0);
        Assertions.assertEquals(0, detEvento.getIndAceitacao());
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetEventoAceiteCreditoApuracao detEvento = new NFDetEventoAceiteCreditoApuracao();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Aceite de cr\u00e9dito na apura\u00e7\u00e3o por emiss\u00e3o de nota de d\u00e9bito");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setIndAceitacao(1);

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Aceite de cr\u00e9dito na apura\u00e7\u00e3o por emiss\u00e3o de nota de d\u00e9bito</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><indAceitacao>1</indAceitacao></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211134", detEvento.toString());
    }
}
