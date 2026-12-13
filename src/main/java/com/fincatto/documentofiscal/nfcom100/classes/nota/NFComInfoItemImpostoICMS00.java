package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Prestação sujeito à tributação normal do ICMS Tributada integralmente</h1>
 * Grupo {@code ICMS00} da NFCom.
 */
@Root(name = "ICMS00")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMS00 extends DFBase {

    private static final long serialVersionUID = 761296103017806361L;

    @Element(name = "CST")
    private NFComSituacaoTributariaICMS situacaoTributaria; // CST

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

    public NFComSituacaoTributariaICMS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * classificação Tributária do Serviço 00 - tributação normal ICMS
     * Valores aceitos pelo XSD: 00
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (!NFComSituacaoTributariaICMS.CST_00.equals(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo ICMS00: " + situacaoTributaria);
        }
        this.situacaoTributaria = situacaoTributaria;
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
