package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

import java.math.BigDecimal;

/**
 * Base dos grupos ICMS40, ICMS51 e ICMS90: valor do ICMS desonerado e código de benefício fiscal.
 */
public abstract class AbstractNFComInfoItemImpostoICMSDesonerado extends AbstractNFComInfoItemImpostoICMS {

    private static final long serialVersionUID = -3049276713869562618L;

    @Element(name = "vICMSDeson", required = false)
    private String valorICMSDesonerado; // vICMSDeson

    @Element(name = "cBenef", required = false)
    private String codigoBeneficioFiscal; // cBenef

    protected AbstractNFComInfoItemImpostoICMSDesonerado(final String grupo, final NFComSituacaoTributariaICMS... situacoesTributariasAceitas) {
        super(grupo, situacoesTributariasAceitas);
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
        if (codigoBeneficioFiscal != null && !codigoBeneficioFiscal.matches("[!-\u00ff]{8}|[!-\u00ff]{10}")) {
            throw new IllegalStateException(String.format("Código de Benefício Fiscal na UF aplicado ao item (%s) fora do padrao do XSD", codigoBeneficioFiscal));
        }
        this.codigoBeneficioFiscal = codigoBeneficioFiscal;
    }
}
