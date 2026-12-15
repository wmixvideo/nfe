package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Total da retenção de tributos federais</h1>
 * Grupo {@code vRetTribTot} da NFCom.
 */
@Root(name = "vRetTribTot")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoTotalRetencao extends DFBase {

    private static final long serialVersionUID = -1811950318884320950L;

    @Element(name = "vRetPIS")
    private String valorRetidoPIS; // vRetPIS

    @Element(name = "vRetCofins")
    private String valorRetidoCOFINS; // vRetCofins

    @Element(name = "vRetCSLL")
    private String valorRetidoCSLL; // vRetCSLL

    @Element(name = "vIRRF")
    private String valorRetidoIRRF; // vIRRF

    public String getValorRetidoPIS() {
        return this.valorRetidoPIS;
    }

    /**
     * Valor do PIS retido
     * <p>Tag {@code vRetPIS}.</p>
     */
    public void setValorRetidoPIS(final BigDecimal valorRetidoPIS) {
        this.valorRetidoPIS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorRetidoPIS, "Valor do PIS retido");
    }

    public String getValorRetidoCOFINS() {
        return this.valorRetidoCOFINS;
    }

    /**
     * Valor do COFNS retido
     * <p>Tag {@code vRetCofins}.</p>
     */
    public void setValorRetidoCOFINS(final BigDecimal valorRetidoCOFINS) {
        this.valorRetidoCOFINS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorRetidoCOFINS, "Valor do COFNS retido");
    }

    public String getValorRetidoCSLL() {
        return this.valorRetidoCSLL;
    }

    /**
     * Valor da CSLL retida
     * <p>Tag {@code vRetCSLL}.</p>
     */
    public void setValorRetidoCSLL(final BigDecimal valorRetidoCSLL) {
        this.valorRetidoCSLL = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorRetidoCSLL, "Valor da CSLL retida");
    }

    public String getValorRetidoIRRF() {
        return this.valorRetidoIRRF;
    }

    /**
     * Valor do IRRF retido
     * <p>Tag {@code vIRRF}.</p>
     */
    public void setValorRetidoIRRF(final BigDecimal valorRetidoIRRF) {
        this.valorRetidoIRRF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorRetidoIRRF, "Valor do IRRF retido");
    }

}
