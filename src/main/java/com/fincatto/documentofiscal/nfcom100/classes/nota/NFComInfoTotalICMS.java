package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totais referentes ao ICMS</h1>
 * Grupo {@code ICMSTot} da NFCom.
 */
@Root(name = "ICMSTot")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoTotalICMS extends DFBase {

    private static final long serialVersionUID = -4521831910837059898L;

    @Element(name = "vBC")
    private String valorTotalBaseCalculo; // vBC

    @Element(name = "vICMS")
    private String valorTotalICMS; // vICMS

    @Element(name = "vICMSDeson")
    private String valorTotalICMSDesonerado; // vICMSDeson

    @Element(name = "vFCP")
    private String valorTotalFundoCombatePobreza; // vFCP

    public String getValorTotalBaseCalculo() {
        return this.valorTotalBaseCalculo;
    }

    /**
     * BC do ICMS
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorTotalBaseCalculo(final BigDecimal valorTotalBaseCalculo) {
        this.valorTotalBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalBaseCalculo, "BC do ICMS");
    }

    public String getValorTotalICMS() {
        return this.valorTotalICMS;
    }

    /**
     * Valor Total do ICMS
     * <p>Tag {@code vICMS}.</p>
     */
    public void setValorTotalICMS(final BigDecimal valorTotalICMS) {
        this.valorTotalICMS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalICMS, "Valor Total do ICMS");
    }

    public String getValorTotalICMSDesonerado() {
        return this.valorTotalICMSDesonerado;
    }

    /**
     * Valor Total do ICMS desonerado
     * <p>Tag {@code vICMSDeson}.</p>
     */
    public void setValorTotalICMSDesonerado(final BigDecimal valorTotalICMSDesonerado) {
        this.valorTotalICMSDesonerado = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalICMSDesonerado, "Valor Total do ICMS desonerado");
    }

    public String getValorTotalFundoCombatePobreza() {
        return this.valorTotalFundoCombatePobreza;
    }

    /**
     * Valor Total do FCP (Fundo de Combate à Pobreza).
     * <p>Tag {@code vFCP}.</p>
     */
    public void setValorTotalFundoCombatePobreza(final BigDecimal valorTotalFundoCombatePobreza) {
        this.valorTotalFundoCombatePobreza = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalFundoCombatePobreza, "Valor Total do FCP (Fundo de Combate à Pobreza)");
    }

}
