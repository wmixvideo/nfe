package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totalização do IBS</h1>
 * Grupo {@code gIBS} da NFCom.
 */
@Root(name = "gIBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalIBS extends DFBase {

    private static final long serialVersionUID = -88697879497380741L;

    @Element(name = "gIBSUF")
    private NFComTotalIBSUF ibsUF; // gIBSUF

    @Element(name = "gIBSMun")
    private NFComTotalIBSMunicipio ibsMunicipio; // gIBSMun

    @Element(name = "vIBS")
    private String valorIBS; // vIBS

    public NFComTotalIBSUF getIbsUF() {
        return this.ibsUF;
    }

    /**
     * Totalização do IBS de competência da UF
     * <p>Tag {@code gIBSUF}.</p>
     */
    public void setIbsUF(final NFComTotalIBSUF ibsUF) {
        this.ibsUF = ibsUF;
    }

    public NFComTotalIBSMunicipio getIbsMunicipio() {
        return this.ibsMunicipio;
    }

    /**
     * Totalização do IBS de competência Municipal
     * <p>Tag {@code gIBSMun}.</p>
     */
    public void setIbsMunicipio(final NFComTotalIBSMunicipio ibsMunicipio) {
        this.ibsMunicipio = ibsMunicipio;
    }

    public String getValorIBS() {
        return this.valorIBS;
    }

    /**
     * Valor total do IBS
     * <p>Tag {@code vIBS}.</p>
     */
    public void setValorIBS(final BigDecimal valorIBS) {
        this.valorIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBS, "Valor total do IBS");
    }

}
