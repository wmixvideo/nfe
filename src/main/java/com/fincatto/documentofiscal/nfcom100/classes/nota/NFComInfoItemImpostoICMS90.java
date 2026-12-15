package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * <h1>ICMS Outros</h1>
 * Grupo {@code ICMS90} da NFCom. CST: 90 - ICMS outros. Base de cálculo, alíquota e valor são opcionais.
 */
@Root(name = "ICMS90")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"CST", "vBC", "pICMS", "vICMS", "vICMSDeson", "cBenef", "pFCP", "vFCP"})
public class NFComInfoItemImpostoICMS90 extends AbstractNFComInfoItemImpostoICMSDesonerado {

    private static final long serialVersionUID = 3626538080231803261L;

    @Element(name = "vBC", required = false)
    private String valorBaseCalculo; // vBC

    @Element(name = "pICMS", required = false)
    private String aliquotaICMS; // pICMS

    @Element(name = "vICMS", required = false)
    private String valorICMS; // vICMS

    @Element(name = "pFCP", required = false)
    private String percentualFundoCombatePobreza; // pFCP

    @Element(name = "vFCP", required = false)
    private String valorFundoCombatePobreza; // vFCP

    public NFComInfoItemImpostoICMS90() {
        super("ICMS90", NFComSituacaoTributariaICMS.CST_90);
    }

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor da BC do ICMS
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do ICMS");
    }

    public String getAliquotaICMS() {
        return this.aliquotaICMS;
    }

    /**
     * Alíquota do ICMS
     * <p>Tag {@code pICMS}.</p>
     */
    public void setAliquotaICMS(final BigDecimal aliquotaICMS) {
        this.aliquotaICMS = DFBigDecimalValidador.tamanho5Com2CasasDecimais(aliquotaICMS, "Alíquota do ICMS");
    }

    public String getValorICMS() {
        return this.valorICMS;
    }

    /**
     * Valor do ICMS
     * <p>Tag {@code vICMS}.</p>
     */
    public void setValorICMS(final BigDecimal valorICMS) {
        this.valorICMS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMS, "Valor do ICMS");
    }

    public String getPercentualFundoCombatePobreza() {
        return this.percentualFundoCombatePobreza;
    }

    /**
     * Percentual de ICMS relativo ao Fundo de Combate à Pobreza (FCP).
     * <p>Tag {@code pFCP}.</p>
     */
    public void setPercentualFundoCombatePobreza(final BigDecimal percentualFundoCombatePobreza) {
        this.percentualFundoCombatePobreza = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(percentualFundoCombatePobreza, "Percentual de ICMS relativo ao Fundo de Combate à Pobreza (FCP)");
    }

    public String getValorFundoCombatePobreza() {
        return this.valorFundoCombatePobreza;
    }

    /**
     * Valor do ICMS relativo ao Fundo de Combate à Pobreza (FCP).
     * <p>Tag {@code vFCP}.</p>
     */
    public void setValorFundoCombatePobreza(final BigDecimal valorFundoCombatePobreza) {
        this.valorFundoCombatePobreza = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorFundoCombatePobreza, "Valor do ICMS");
    }
}
