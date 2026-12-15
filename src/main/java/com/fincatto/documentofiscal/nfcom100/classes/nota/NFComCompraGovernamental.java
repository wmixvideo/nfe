package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEnteGovernamental;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoOperacaoCompraGovernamental;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import java.util.List;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Compras Governamentais</h1>
 * Grupo {@code gCompraGov} da NFCom.
 */
@Root(name = "gCompraGov")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComCompraGovernamental extends DFBase {

    private static final long serialVersionUID = -1804539754546874466L;

    @Element(name = "tpEnteGov")
    private NFComTipoEnteGovernamental tipoEnteGovernamental; // tpEnteGov

    @Element(name = "pRedutor")
    private String percentualRedutor; // pRedutor

    @Element(name = "tpOperGov")
    private NFComTipoOperacaoCompraGovernamental tipoOperacaoGovernamental; // tpOperGov

    @ElementList(entry = "refDFeAnt", inline = true, required = false)
    private List<String> chavesDFeAnteriores; // refDFeAnt

    public NFComTipoEnteGovernamental getTipoEnteGovernamental() {
        return this.tipoEnteGovernamental;
    }

    /**
     * Para administração pública direta e suas autarquias e fundações: 1=União 2=Estados 3=Distrito Federal
     * 4=Municípios 5=Consórcio Público 6=Comitê Gestor do IBS
     * <p>Tag {@code tpEnteGov}.</p>
     */
    public void setTipoEnteGovernamental(final NFComTipoEnteGovernamental tipoEnteGovernamental) {
        this.tipoEnteGovernamental = tipoEnteGovernamental;
    }

    public String getPercentualRedutor() {
        return this.percentualRedutor;
    }

    /**
     * Percentual de redução de aliquota em compra governamental
     * <p>Tag {@code pRedutor}.</p>
     */
    public void setPercentualRedutor(final BigDecimal percentualRedutor) {
        this.percentualRedutor = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(percentualRedutor, "Percentual de redução de aliquota em compra governamental");
    }

    public NFComTipoOperacaoCompraGovernamental getTipoOperacaoGovernamental() {
        return this.tipoOperacaoGovernamental;
    }

    /**
     * Tipo da operação com ente governamental: 1 – Fornecimento com pagamento posterior; 2 - Recebimento do
     * pagamento com fornecimento já realizado; 3 – Fornecimento com pagamento já realizado; 4 – Recebimento do
     * pagamento com fornecimento posterior;
     * <p>Tag {@code tpOperGov}.</p>
     */
    public void setTipoOperacaoGovernamental(final NFComTipoOperacaoCompraGovernamental tipoOperacaoGovernamental) {
        this.tipoOperacaoGovernamental = tipoOperacaoGovernamental;
    }

    public List<String> getChavesDFeAnteriores() {
        return this.chavesDFeAnteriores;
    }

    /**
     * Chave de acesso do documento fiscal anterior. Deverá ser informado para tpOperGov 2 e 3 e vedado para os tipos
     * 1 e 4. No caso do tpOperGov 2 aceitará apenas uma chave referenciada, no tipo 3 poderá aceitar múltiplas
     * chaves Obs: a chave de acesso deverá ser de um emitente com o mesmo CNPJ base
     * Maximo de 99 ocorrencias.
     * <p>Tag {@code refDFeAnt}.</p>
     */
    public void setChavesDFeAnteriores(final List<String> chavesDFeAnteriores) {
        this.chavesDFeAnteriores = DFListValidador.validaListaNaoObrigatoria(chavesDFeAnteriores, 99, "Chaves dos documentos anteriores");
    }

}
