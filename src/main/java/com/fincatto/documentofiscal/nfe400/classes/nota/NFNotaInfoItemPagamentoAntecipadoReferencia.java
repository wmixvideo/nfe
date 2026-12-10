package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

/**
 * VD02 - gRefNFe - Grupo de referências de notas de antecipação de pagamento (NT 2025.002 v1.60).
 */
public class NFNotaInfoItemPagamentoAntecipadoReferencia extends DFBase {

    private static final long serialVersionUID = 7398361027460021591L;

    /**
     * VD03 - Chave de acesso da NF-e de antecipação de pagamento.
     */
    @Element(name = "refNFe")
    private String chaveAcesso;

    public String getChaveAcesso() {
        return chaveAcesso;
    }

    public void setChaveAcesso(String chaveAcesso) {
        DFStringValidador.exatamente44N(chaveAcesso, "Chave de Acesso da NF-e de antecipacao de pagamento");
        this.chaveAcesso = chaveAcesso;
    }
}
