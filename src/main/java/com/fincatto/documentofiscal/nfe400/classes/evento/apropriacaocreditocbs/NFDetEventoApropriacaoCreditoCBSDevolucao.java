package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.nfe400.classes.evento.NFDetEvento;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

/**
 * detEvento do evento 211122 - Solicita&ccedil;&atilde;o de Apropria&ccedil;&atilde;o de Cr&eacute;dito de CBS relativo a bens
 * recebidos em devolu&ccedil;&atilde;o de vendas anteriores a janeiro/2027 (NT 2026.011, item 2.13).
 */
@Root(name = "detEvento")
public class NFDetEventoApropriacaoCreditoCBSDevolucao extends NFDetEvento {
    private static final long serialVersionUID = -6237104958812733460L;

    @ElementList(entry = "gCreditoCBS", inline = true)
    private List<NFDetGrupoCreditoCBS> gruposCreditoCBS;

    public List<NFDetGrupoCreditoCBS> getGruposCreditoCBS() {
        return this.gruposCreditoCBS;
    }

    public void setGruposCreditoCBS(final List<NFDetGrupoCreditoCBS> gruposCreditoCBS) {
        DFListValidador.tamanho990(gruposCreditoCBS, "Grupos de Cr\u00e9dito de CBS");
        this.gruposCreditoCBS = gruposCreditoCBS;
    }
}
