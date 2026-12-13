package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tributação SN do CBS</h1>
 * Grupo {@code gCBSSN} da NFCom.
 */
@Root(name = "gCBSSN")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComCBSSimplesNacional extends DFBase {

    private static final long serialVersionUID = 2396072328337136120L;

    @Element(name = "pCBSSN")
    private String aliquotaCBS; // pCBSSN

    @Element(name = "vCBSSN")
    private String valorCBS; // vCBSSN

    public String getAliquotaCBS() {
        return this.aliquotaCBS;
    }

    /**
     * Aliquota do CBS SN
     * <p>Tag {@code pCBSSN}.</p>
     */
    public void setAliquotaCBS(final BigDecimal aliquotaCBS) {
        this.aliquotaCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaCBS, "Aliquota do CBS SN");
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor do CBS SN
     * <p>Tag {@code vCBSSN}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor do CBS SN");
    }

}
