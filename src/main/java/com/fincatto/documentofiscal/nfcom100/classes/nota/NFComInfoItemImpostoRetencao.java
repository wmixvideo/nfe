package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações de retenção de tributos federais</h1>
 * Grupo {@code retTrib} da NFCom.
 */
@Root(name = "retTrib")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoRetencao extends DFBase {

    private static final long serialVersionUID = -143625119416122471L;

    @Element(name = "vRetPIS")
    private String valorRetidoPIS; // vRetPIS

    @Element(name = "vRetCofins")
    private String valorRetidoCOFINS; // vRetCofins

    @Element(name = "vRetCSLL")
    private String valorRetidoCSLL; // vRetCSLL

    @Element(name = "vBCIRRF")
    private String valorBaseCalculoIRRF; // vBCIRRF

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
        this.valorRetidoPIS = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorRetidoPIS, "Valor do PIS retido");
    }

    public String getValorRetidoCOFINS() {
        return this.valorRetidoCOFINS;
    }

    /**
     * Valor do COFNS retido
     * <p>Tag {@code vRetCofins}.</p>
     */
    public void setValorRetidoCOFINS(final BigDecimal valorRetidoCOFINS) {
        this.valorRetidoCOFINS = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorRetidoCOFINS, "Valor do COFNS retido");
    }

    public String getValorRetidoCSLL() {
        return this.valorRetidoCSLL;
    }

    /**
     * Valor da CSLL retida
     * <p>Tag {@code vRetCSLL}.</p>
     */
    public void setValorRetidoCSLL(final BigDecimal valorRetidoCSLL) {
        this.valorRetidoCSLL = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorRetidoCSLL, "Valor da CSLL retida");
    }

    public String getValorBaseCalculoIRRF() {
        return this.valorBaseCalculoIRRF;
    }

    /**
     * Base de cálculo do IRRF
     * <p>Tag {@code vBCIRRF}.</p>
     */
    public void setValorBaseCalculoIRRF(final BigDecimal valorBaseCalculoIRRF) {
        this.valorBaseCalculoIRRF = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorBaseCalculoIRRF, "Base de cálculo do IRRF");
    }

    public String getValorRetidoIRRF() {
        return this.valorRetidoIRRF;
    }

    /**
     * Valor do IRRF retido
     * <p>Tag {@code vIRRF}.</p>
     */
    public void setValorRetidoIRRF(final BigDecimal valorRetidoIRRF) {
        this.valorRetidoIRRF = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorRetidoIRRF, "Valor do IRRF retido");
    }

}
