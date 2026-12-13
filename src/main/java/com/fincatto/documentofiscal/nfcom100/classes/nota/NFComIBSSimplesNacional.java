package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tributação SN do IBS</h1>
 * Grupo {@code gIBSSN} da NFCom.
 */
@Root(name = "gIBSSN")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComIBSSimplesNacional extends DFBase {

    private static final long serialVersionUID = 1546613325028599240L;

    @Element(name = "pIBSSN")
    private String aliquotaIBS; // pIBSSN

    @Element(name = "vIBSSN")
    private String valorIBS; // vIBSSN

    public String getAliquotaIBS() {
        return this.aliquotaIBS;
    }

    /**
     * Aliquota do IBS SN
     * <p>Tag {@code pIBSSN}.</p>
     */
    public void setAliquotaIBS(final BigDecimal aliquotaIBS) {
        this.aliquotaIBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBS, "Aliquota do IBS SN");
    }

    public String getValorIBS() {
        return this.valorIBS;
    }

    /**
     * Valor do IBS SN
     * <p>Tag {@code vIBSSN}.</p>
     */
    public void setValorIBS(final BigDecimal valorIBS) {
        this.valorIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBS, "Valor do IBS SN");
    }

}
