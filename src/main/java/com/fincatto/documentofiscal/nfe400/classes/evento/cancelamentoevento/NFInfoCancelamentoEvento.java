package com.fincatto.documentofiscal.nfe400.classes.evento.cancelamentoevento;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFTipoEvento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

import java.util.Arrays;
import java.util.List;

public class NFInfoCancelamentoEvento extends NFTipoEvento {

    /**
     * Tipos de evento que podem ser cancelados pelo evento 110001, conforme tpEventoAut do e110001_v1.00.xsd (PL_010i).
     */
    private static final List<String> TIPOS_EVENTO_CANCELAVEIS = Arrays.asList(
            "110300", "112120", "112124", "112130", "112140", "112160", "211122", "211124", "211130", "211158", "211170", "211190", "412150", "412154"
    );

    @Element(name = "cOrgaoAutor", required = false)
    private DFUnidadeFederativa ufEmitenteEvento;

    @Element(name = "verAplic", required = false)
    private String versaoAplicativo;

    @Element(name = "tpEventoAut")
    private String tipoEventoAutorizado;

    @Element(name = "nProtEvento")
    private String numeroProtocoloEvento;

    public DFUnidadeFederativa getUfEmitenteEvento() {
        return this.ufEmitenteEvento;
    }

    public void setUfEmitenteEvento(DFUnidadeFederativa ufEmitenteEvento) {
        this.ufEmitenteEvento = ufEmitenteEvento;
    }

    public String getVersaoAplicativo() {
        return this.versaoAplicativo;
    }

    public void setVersaoAplicativo(String versaoAplicativo) {
        this.versaoAplicativo = versaoAplicativo;
    }

    public String getNumeroProtocoloEvento() { return this.numeroProtocoloEvento; }

    public void setNumeroProtocoloEvento(String numeroProtocoloEvento) {
        DFStringValidador.tamanho15ou17N(numeroProtocoloEvento, "Protocolo de Autorizacao");
        this.numeroProtocoloEvento = numeroProtocoloEvento;
    }

    public String getTipoEventoAutorizado() { return this.tipoEventoAutorizado; }

    public void setTipoEventoAutorizado(String tipoEventoAutorizado) {
        if (tipoEventoAutorizado != null && !TIPOS_EVENTO_CANCELAVEIS.contains(tipoEventoAutorizado)) {
            throw new IllegalArgumentException(String.format("Tipo do evento a ser cancelado \"%s\" inv\u00e1lido. V\u00e1lidos: %s", tipoEventoAutorizado, TIPOS_EVENTO_CANCELAVEIS));
        }
        this.tipoEventoAutorizado = tipoEventoAutorizado;
    }

}
