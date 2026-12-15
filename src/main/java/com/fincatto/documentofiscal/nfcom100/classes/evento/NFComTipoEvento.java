package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * <h1>Tipo base dos eventos da NFCom</h1>
 * Campo {@code descEvento} comum ao grupo de cada evento (ex.: {@code evCancNFCom}).
 */
@Root(strict = false)
public class NFComTipoEvento extends DFBase {

    private static final long serialVersionUID = 816294038341796557L;

    @Element(name = "descEvento")
    private String descricaoEvento; // descEvento

    public String getDescricaoEvento() {
        return this.descricaoEvento;
    }

    /**
     * Descrição do Evento
     * <p>Tag {@code descEvento}.</p>
     */
    public void setDescricaoEvento(final String descricaoEvento) {
        DFStringValidador.validaIntervalo(descricaoEvento, 5, 60, "Descrição do Evento");
        this.descricaoEvento = descricaoEvento;
    }
}
