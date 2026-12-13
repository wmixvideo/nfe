package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Prestação sujeito à tributação com redução de BC do ICMS</h1>
 * Grupo {@code ICMS20} da NFCom.
 */
@Root(name = "ICMS20")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMS20 extends DFBase {

    private static final long serialVersionUID = 3771134430875225750L;

    @Element(name = "CST")
    private NFComSituacaoTributariaICMS situacaoTributaria; // CST

    @Element(name = "pRedBC")
    private String percentualReducaoBaseCalculo; // pRedBC

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pICMS")
    private String aliquotaICMS; // pICMS

    @Element(name = "vICMS")
    private String valorICMS; // vICMS

    @Element(name = "vICMSDeson", required = false)
    private String valorICMSDesonerado; // vICMSDeson

    @Element(name = "cBenef", required = false)
    private String codigoBeneficioFiscal; // cBenef

    @Element(name = "pFCP", required = false)
    private String percentualFundoCombatePobreza; // pFCP

    @Element(name = "vFCP", required = false)
    private String valorFundoCombatePobreza; // vFCP

    public NFComSituacaoTributariaICMS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * Classificação Tributária do serviço 20 - tributação com BC reduzida do ICMS
     * Valores aceitos pelo XSD: 20
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (!NFComSituacaoTributariaICMS.CST_20.equals(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo ICMS20: " + situacaoTributaria);
        }
        this.situacaoTributaria = situacaoTributaria;
    }

    public String getPercentualReducaoBaseCalculo() {
        return this.percentualReducaoBaseCalculo;
    }

    /**
     * Percentual de redução da BC
     * <p>Tag {@code pRedBC}.</p>
     */
    public void setPercentualReducaoBaseCalculo(final BigDecimal percentualReducaoBaseCalculo) {
        this.percentualReducaoBaseCalculo = DFBigDecimalValidador.tamanho5Com2CasasDecimais(percentualReducaoBaseCalculo, "Percentual de redução da BC");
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

    public String getValorICMSDesonerado() {
        return this.valorICMSDesonerado;
    }

    /**
     * Valor do ICMS de desoneração
     * <p>Tag {@code vICMSDeson}.</p>
     */
    public void setValorICMSDesonerado(final BigDecimal valorICMSDesonerado) {
        this.valorICMSDesonerado = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMSDesonerado, "Valor do ICMS de desoneração");
    }

    public String getCodigoBeneficioFiscal() {
        return this.codigoBeneficioFiscal;
    }

    /**
     * Código de Benefício Fiscal na UF aplicado ao item Código de Benefício Fiscal utilizado pela UF, aplicado ao
     * item.
     * <p>Tag {@code cBenef}.</p>
     */
    public void setCodigoBeneficioFiscal(final String codigoBeneficioFiscal) {
        DFStringValidador.validaIntervalo(codigoBeneficioFiscal, 1, 10, "Código de Benefício Fiscal na UF aplicado ao item");
        this.codigoBeneficioFiscal = codigoBeneficioFiscal;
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
