package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totais de IBS e CBS</h1>
 * Grupo {@code IBSCBSTot} da NFCom.
 */
@Root(name = "IBSCBSTot")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalIBSCBS extends DFBase {

    private static final long serialVersionUID = -2956150395465904980L;

    @Element(name = "vBCIBSCBS")
    private String valorBaseCalculo; // vBCIBSCBS

    @Element(name = "gIBS")
    private NFComTotalIBS ibs; // gIBS

    @Element(name = "gCBS")
    private NFComTotalCBS cbs; // gCBS

    @Element(name = "gTribSN", required = false)
    private NFComTotalSimplesNacional simplesNacional; // gTribSN

    @Element(name = "gEstornoCred", required = false)
    private NFComTotalEstornoCredito estornoCredito; // gEstornoCred

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Total Base de Calculo
     * <p>Tag {@code vBCIBSCBS}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Total Base de Calculo");
    }

    public NFComTotalIBS getIbs() {
        return this.ibs;
    }

    /**
     * Totalização do IBS
     * <p>Tag {@code gIBS}.</p>
     */
    public void setIbs(final NFComTotalIBS ibs) {
        this.ibs = ibs;
    }

    public NFComTotalCBS getCbs() {
        return this.cbs;
    }

    /**
     * Totalização da CBS
     * <p>Tag {@code gCBS}.</p>
     */
    public void setCbs(final NFComTotalCBS cbs) {
        this.cbs = cbs;
    }

    public NFComTotalSimplesNacional getSimplesNacional() {
        return this.simplesNacional;
    }

    /**
     * Totalização da CBS
     * <p>Tag {@code gTribSN}.</p>
     */
    public void setSimplesNacional(final NFComTotalSimplesNacional simplesNacional) {
        this.simplesNacional = simplesNacional;
    }

    public NFComTotalEstornoCredito getEstornoCredito() {
        return this.estornoCredito;
    }

    /**
     * Totalização do estorno de crédito
     * <p>Tag {@code gEstornoCred}.</p>
     */
    public void setEstornoCredito(final NFComTotalEstornoCredito estornoCredito) {
        this.estornoCredito = estornoCredito;
    }

}
