package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totalização da CBS</h1>
 * Grupo {@code gTribSN} da NFCom.
 */
@Root(name = "gTribSN")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalSimplesNacional extends DFBase {

    private static final long serialVersionUID = -2772358978894616835L;

    @Element(name = "vIBSSN")
    private String valorIBS; // vIBSSN

    @Element(name = "vCBSSN")
    private String valorCBS; // vCBSSN

    public String getValorIBS() {
        return this.valorIBS;
    }

    /**
     * Valor total de IBS SN
     * <p>Tag {@code vIBSSN}.</p>
     */
    public void setValorIBS(final BigDecimal valorIBS) {
        this.valorIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBS, "Valor total de IBS SN");
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor total da CBS SN
     * <p>Tag {@code vCBSSN}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor total da CBS SN");
    }

}
