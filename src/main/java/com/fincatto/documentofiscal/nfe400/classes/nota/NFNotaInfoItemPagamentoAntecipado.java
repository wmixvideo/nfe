package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import org.simpleframework.xml.ElementList;

import java.util.List;

/**
 * VD01 - gPagAntecipado - Grupo de notas de antecipação de pagamento do item (NT 2025.002 v1.60).
 * Substitui o grupo BB01 da identificação ({@link NFNotaInfoIdentificacaoPagAntecipado}).
 */
public class NFNotaInfoItemPagamentoAntecipado extends DFBase {

    private static final long serialVersionUID = -4412093380761529318L;

    /**
     * VD02 - gRefNFe (1-99).
     */
    @ElementList(entry = "gRefNFe", inline = true)
    private List<NFNotaInfoItemPagamentoAntecipadoReferencia> referencias;

    public List<NFNotaInfoItemPagamentoAntecipadoReferencia> getReferencias() {
        return referencias;
    }

    public void setReferencias(List<NFNotaInfoItemPagamentoAntecipadoReferencia> referencias) {
        if (referencias != null && referencias.isEmpty()) {
            throw new IllegalStateException("Lista de referencias de notas de antecipacao de pagamento (gRefNFe) obrigatoria esta vazia");
        }
        DFListValidador.tamanho99(referencias, "Referencias de notas de antecipacao de pagamento");
        this.referencias = referencias;
    }
}
