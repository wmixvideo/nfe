package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do IBS e CBS a serem considerados sem a aplicação do processo judicial</h1>
 * Grupo {@code gIBSCBS} da NFCom.
 */
@Root(name = "gIBSCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemProcessoReferenciadoIBSCBS extends DFBase {

    private static final long serialVersionUID = 454082454987979623L;

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "vIBSUF")
    private String valorIBSUF; // vIBSUF

    @Element(name = "vIBSMun")
    private String valorIBSMunicipio; // vIBSMun

    @Element(name = "vCBS")
    private String valorCBS; // vCBS

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor do BC
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor do BC");
    }

    public String getValorIBSUF() {
        return this.valorIBSUF;
    }

    /**
     * Valor do IBS de competência das UF
     * <p>Tag {@code vIBSUF}.</p>
     */
    public void setValorIBSUF(final BigDecimal valorIBSUF) {
        this.valorIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSUF, "Valor do IBS de competência das UF");
    }

    public String getValorIBSMunicipio() {
        return this.valorIBSMunicipio;
    }

    /**
     * Valor do IBS Municipal
     * <p>Tag {@code vIBSMun}.</p>
     */
    public void setValorIBSMunicipio(final BigDecimal valorIBSMunicipio) {
        this.valorIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSMunicipio, "Valor do IBS Municipal");
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor da CBS
     * <p>Tag {@code vCBS}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor da CBS");
    }

}
