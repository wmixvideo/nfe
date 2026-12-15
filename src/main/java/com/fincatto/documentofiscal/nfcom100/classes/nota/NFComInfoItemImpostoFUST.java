package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do FUST</h1>
 * Grupo {@code FUST} da NFCom.
 */
@Root(name = "FUST")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoFUST extends DFBase {

    private static final long serialVersionUID = 930095792912153140L;

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pFUST")
    private String aliquotaFUST; // pFUST

    @Element(name = "vFUST")
    private String valorFUST; // vFUST

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor da BC do FUST
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do FUST");
    }

    public String getAliquotaFUST() {
        return this.aliquotaFUST;
    }

    /**
     * Alíquota do FUST (em percentual)
     * <p>Tag {@code pFUST}.</p>
     */
    public void setAliquotaFUST(final BigDecimal aliquotaFUST) {
        this.aliquotaFUST = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaFUST, "Alíquota do FUST (em percentual)");
    }

    public String getValorFUST() {
        return this.valorFUST;
    }

    /**
     * Valor do FUST
     * <p>Tag {@code vFUST}.</p>
     */
    public void setValorFUST(final BigDecimal valorFUST) {
        this.valorFUST = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorFUST, "Valor do FUST");
    }

}
