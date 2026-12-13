package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações da vínculação com a transação de pagamento</h1>
 * Grupo {@code pgtoVinc} da NFCom.
 */
@Root(name = "pgtoVinc")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoPagamentoVinculado extends DFBase {

    private static final long serialVersionUID = 3275760225482149670L;

    @ElementList(entry = "pgto", inline = true)
    private List<NFComPagamento> pagamentos; // pgto

    public List<NFComPagamento> getPagamentos() {
        return this.pagamentos;
    }

    /**
     * Dados de cada pagamento previsto
     * Maximo de 99 ocorrencias.
     * <p>Tag {@code pgto}.</p>
     */
    public void setPagamentos(final List<NFComPagamento> pagamentos) {
        this.pagamentos = DFListValidador.validaListaObrigatoria(pagamentos, 99, "Pagamentos");
    }

}
