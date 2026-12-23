package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaobens;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoSolicApropriCreditoBensAtdAdquirenteTest {

    @Test
    public void naoDevePermitirValoresForaDoPadrao() {
        final NFDetGrupoCredito grupo = new NFDetGrupoCredito();
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorCreditoIBS(new BigDecimal("10000000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> grupo.setValorCreditoCBS(new BigDecimal("1.001")));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoCredito grupo = new NFDetGrupoCredito();
        grupo.setNumeroItem(1);
        grupo.setValorCreditoIBS(new BigDecimal("1"));
        grupo.setValorCreditoCBS(new BigDecimal("2"));

        final NFDetEventoSolicApropriCreditoBensAtdAdquirente detEvento = new NFDetEventoSolicApropriCreditoBensAtdAdquirente();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito para bens e servi\u00e7os que dependem de atividade do adquirente");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposCredito(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito para bens e servi\u00e7os que dependem de atividade do adquirente</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><gCredito nItem=\"1\"><vCredIBS>1.00</vCredIBS><vCredCBS>2.00</vCredCBS></gCredito></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211150", detEvento.toString());
    }
}
