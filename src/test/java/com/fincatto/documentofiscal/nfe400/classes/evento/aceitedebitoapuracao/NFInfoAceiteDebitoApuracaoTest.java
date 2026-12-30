package com.fincatto.documentofiscal.nfe400.classes.evento.aceitedebitoapuracao;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFInfoAceiteDebitoApuracaoTest {

    @Test
    public void deveAceitarApenasIndicadorDeAceitacaoZeroOuUm() {
        final NFInfoAceiteDebitoApuracao info = new NFInfoAceiteDebitoApuracao();
        Assertions.assertThrows(NumberFormatException.class, () -> info.setIndAceitacao(2));
        Assertions.assertThrows(NumberFormatException.class, () -> info.setIndAceitacao(-1));
        info.setIndAceitacao(0);
        Assertions.assertEquals(0, info.getIndAceitacao());
        info.setIndAceitacao(1);
        Assertions.assertEquals(1, info.getIndAceitacao());
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFInfoAceiteDebitoApuracao info = new NFInfoAceiteDebitoApuracao();
        info.setVersao(new BigDecimal("1.00"));
        info.setDescricaoEvento("Aceite de d\u00e9bito na apura\u00e7\u00e3o por emiss\u00e3o de nota de cr\u00e9dito");
        info.setUfEmitenteEvento(DFUnidadeFederativa.SC);
        info.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        info.setVersaoAplicativo("app-1.0");
        info.setIndAceitacao(1);

        final String xmlEsperado = "<NFInfoAceiteDebitoApuracao versao=\"1.00\"><descEvento>Aceite de d\u00e9bito na apura\u00e7\u00e3o por emiss\u00e3o de nota de cr\u00e9dito</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><indAceitacao>1</indAceitacao></NFInfoAceiteDebitoApuracao>";
        Assertions.assertEquals(xmlEsperado, info.toString());
        ValidadorDetEventoXSD.valida("211128", info.toString());
    }
}
