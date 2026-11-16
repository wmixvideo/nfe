package com.fincatto.documentofiscal.cte400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * NT 2026.004 v1.01 - Grupo de informacoes de multa e juros (ide/gMultaJuros).<br>
 * Utilizado para lancar um CT-e com multa e juros referente a um CT-e emitido anteriormente.
 */
@Root(name = "gMultaJuros")
public class CTeNotaInfoIdeGrupoMultaJuros extends DFBase {
    private static final long serialVersionUID = 1L;

    @Element(required = true, name = "chCTeRef")
    private String chaveCTeReferenciado;

    public String getChaveCTeReferenciado() {
        return chaveCTeReferenciado;
    }

    /**
     * Chave de acesso do CT-e referenciado para cobrar multa e juros.
     */
    public void setChaveCTeReferenciado(final String chaveCTeReferenciado) {
        DFStringValidador.exatamente44N(chaveCTeReferenciado, "Chave de acesso do CT-e referenciado em multa e juros");
        this.chaveCTeReferenciado = chaveCTeReferenciado;
    }
}
