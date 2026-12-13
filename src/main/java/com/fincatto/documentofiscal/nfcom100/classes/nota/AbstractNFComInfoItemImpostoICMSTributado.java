package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import org.simpleframework.xml.Element;

import java.math.BigDecimal;

/**
 * Base dos grupos ICMS00 e ICMS20: base de cálculo, alíquota e valor do ICMS obrigatórios, e o FCP.
 */
public abstract class AbstractNFComInfoItemImpostoICMSTributado extends AbstractNFComInfoItemImpostoICMS {

    private static final long serialVersionUID = 1406815262437593510L;

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pICMS")
    private String aliquotaICMS; // pICMS

    @Element(name = "vICMS")
    private String valorICMS; // vICMS

    @Element(name = "pFCP", required = false)
    private String percentualFundoCombatePobreza; // pFCP

    @Element(name = "vFCP", required = false)
    private String valorFundoCombatePobreza; // vFCP

    protected AbstractNFComInfoItemImpostoICMSTributado(final String grupo, final NFComSituacaoTributariaICMS... situacoesTributariasAceitas) {
        super(grupo, situacoesTributariasAceitas);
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
