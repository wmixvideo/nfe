package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de antecipação de pagamento Permite informar apenas quando tpPagAnt=3 Informado para abater as parcelas de antecipação de pagamento</h1>
 * Grupo {@code gPagAntecipado} da NFCom.
 */
@Root(name = "gPagAntecipado")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemPagamentoAntecipado extends DFBase {

    private static final long serialVersionUID = 2017314068794432116L;

    @Element(name = "chDFePagAnt")
    private String chaveDFePagamentoAntecipado; // chDFePagAnt

    @Element(name = "nItemPagAnt", required = false)
    private String numeroItemPagamentoAntecipado; // nItemPagAnt

    public String getChaveDFePagamentoAntecipado() {
        return this.chaveDFePagamentoAntecipado;
    }

    /**
     * Chave de acesso da nota de antecipação de pagamento (com tpPagAnt=1 ou 2) Referência a DFe emitido
     * anteriormente, referente a pagamento antecipado
     * <p>Tag {@code chDFePagAnt}.</p>
     */
    public void setChaveDFePagamentoAntecipado(final String chaveDFePagamentoAntecipado) {
        DFStringValidador.validaIntervalo(chaveDFePagamentoAntecipado, 44, 44, "Chave de acesso da nota de antecipação de pagamento (com tpPagAnt=1 ou 2)");
        this.chaveDFePagamentoAntecipado = chaveDFePagamentoAntecipado;
    }

    public String getNumeroItemPagamentoAntecipado() {
        return this.numeroItemPagamentoAntecipado;
    }

    /**
     * Número do item do DFe de antecipação para referência direta a um item
     * <p>Tag {@code nItemPagAnt}.</p>
     */
    public void setNumeroItemPagamentoAntecipado(final String numeroItemPagamentoAntecipado) {
        DFStringValidador.validaIntervalo(numeroItemPagamentoAntecipado, 1, 3, "Número do item do DFe de antecipação para referência direta a um item");
        this.numeroItemPagamentoAntecipado = numeroItemPagamentoAntecipado;
    }

}
