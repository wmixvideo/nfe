package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do FUNTTEL</h1>
 * Grupo {@code FUNTTEL} da NFCom.
 */
@Root(name = "FUNTTEL")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoFUNTTEL extends DFBase {

    private static final long serialVersionUID = -1913750485330888021L;

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pFUNTTEL")
    private String aliquotaFUNTTEL; // pFUNTTEL

    @Element(name = "vFUNTTEL")
    private String valorFUNTTEL; // vFUNTTEL

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor da BC do FUNTTEL
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do FUNTTEL");
    }

    public String getAliquotaFUNTTEL() {
        return this.aliquotaFUNTTEL;
    }

    /**
     * Alíquota do FUNTTEL (em percentual)
     * <p>Tag {@code pFUNTTEL}.</p>
     */
    public void setAliquotaFUNTTEL(final BigDecimal aliquotaFUNTTEL) {
        this.aliquotaFUNTTEL = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaFUNTTEL, "Alíquota do FUNTTEL (em percentual)");
    }

    public String getValorFUNTTEL() {
        return this.valorFUNTTEL;
    }

    /**
     * Valor do FUNTEL
     * <p>Tag {@code vFUNTTEL}.</p>
     */
    public void setValorFUNTTEL(final BigDecimal valorFUNTTEL) {
        this.valorFUNTTEL = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorFUNTTEL, "Valor do FUNTEL");
    }

}
