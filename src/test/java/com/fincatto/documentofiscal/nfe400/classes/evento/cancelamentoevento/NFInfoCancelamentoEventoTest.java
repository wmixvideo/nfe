package com.fincatto.documentofiscal.nfe400.classes.evento.cancelamentoevento;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFInfoCancelamentoEventoTest {

    @Test
    public void naoDevePermitirTipoDeEventoForaDaListaDoXsd() {
        final NFInfoCancelamentoEvento info = new NFInfoCancelamentoEvento();
        Assertions.assertThrows(IllegalArgumentException.class, () -> info.setTipoEventoAutorizado("110111"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> info.setTipoEventoAutorizado("211120"));
    }

    @Test
    public void devePermitirTodosOsTiposDeEventoDoXsd() {
        final NFInfoCancelamentoEvento info = new NFInfoCancelamentoEvento();
        for (final String codigo : new String[]{"110300", "112120", "112124", "112130", "112140", "112160", "211122", "211124", "211130", "211158", "211170", "211190", "412150", "412154"}) {
            info.setTipoEventoAutorizado(codigo);
            Assertions.assertEquals(codigo, info.getTipoEventoAutorizado());
        }
    }

    @Test
    public void naoDevePermitirProtocoloForaDoPadrao() {
        final NFInfoCancelamentoEvento info = new NFInfoCancelamentoEvento();
        Assertions.assertThrows(IllegalStateException.class, () -> info.setNumeroProtocoloEvento("1234567890123456"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFInfoCancelamentoEvento info = new NFInfoCancelamentoEvento();
        info.setVersao(new BigDecimal("1.00"));
        info.setDescricaoEvento("Cancelamento de Evento");
        info.setUfEmitenteEvento(DFUnidadeFederativa.SC);
        info.setVersaoAplicativo("app-1.0");
        info.setTipoEventoAutorizado("112120");
        info.setNumeroProtocoloEvento("142250000000001");

        final String xmlEsperado = "<NFInfoCancelamentoEvento versao=\"1.00\"><descEvento>Cancelamento de Evento</descEvento><cOrgaoAutor>42</cOrgaoAutor><verAplic>app-1.0</verAplic><tpEventoAut>112120</tpEventoAut><nProtEvento>142250000000001</nProtEvento></NFInfoCancelamentoEvento>";
        Assertions.assertEquals(xmlEsperado, info.toString());
        ValidadorDetEventoXSD.valida("110001", info.toString());
    }

    @Test
    public void deveValidarCancelamentoDoEvento110300ContraXSD() {
        final NFInfoCancelamentoEvento info = new NFInfoCancelamentoEvento();
        info.setVersao(new BigDecimal("1.00"));
        info.setDescricaoEvento("Cancelamento de Evento");
        info.setUfEmitenteEvento(DFUnidadeFederativa.SC);
        info.setVersaoAplicativo("app-1.0");
        info.setTipoEventoAutorizado("110300");
        info.setNumeroProtocoloEvento("142250000000001");
        Assertions.assertDoesNotThrow(() -> ValidadorDetEventoXSD.valida("110001", info.toString()));
    }
}
