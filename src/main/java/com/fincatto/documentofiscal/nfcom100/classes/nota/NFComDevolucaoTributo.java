package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Informações da devolução de tributos</h1>
 * Grupo {@code gDevTrib} da NFCom.
 */
@Root(name = "gDevTrib")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComDevolucaoTributo extends DFBase {

    private static final long serialVersionUID = 188916974087730764L;

    @Element(name = "pDevTrib", required = false)
    private String percentualDevolucaoTributo; // pDevTrib

    @Element(name = "vDevTrib")
    private String valorDevolucaoTributo; // vDevTrib

    public String getPercentualDevolucaoTributo() {
        return this.percentualDevolucaoTributo;
    }

    /**
     * Percentual de devolução do tributo, conforme LC 214/25 art. 118.
     * <p>Tag {@code pDevTrib}.</p>
     */
    public void setPercentualDevolucaoTributo(final BigDecimal percentualDevolucaoTributo) {
        this.percentualDevolucaoTributo = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(percentualDevolucaoTributo, "Percentual de devolução do tributo, conforme LC 214/25 art");
    }

    public String getValorDevolucaoTributo() {
        return this.valorDevolucaoTributo;
    }

    /**
     * Valor do tributo devolvido ("cashback" de desconto na própria Nota Fiscal / Fatura)
     * <p>Tag {@code vDevTrib}.</p>
     */
    public void setValorDevolucaoTributo(final BigDecimal valorDevolucaoTributo) {
        this.valorDevolucaoTributo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDevolucaoTributo, "Valor do tributo devolvido");
    }

}
