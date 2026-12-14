package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * <h1>Prestação sujeito à tributação com redução de BC do ICMS</h1>
 * Grupo {@code ICMS20} da NFCom. CST: 20 - tributação com BC reduzida do ICMS.
 */
@Root(name = "ICMS20")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"CST", "pRedBC", "vBC", "pICMS", "vICMS", "vICMSDeson", "cBenef", "pFCP", "vFCP"})
public class NFComInfoItemImpostoICMS20 extends AbstractNFComInfoItemImpostoICMSTributado {

    private static final long serialVersionUID = 3771134430875225750L;

    @Element(name = "pRedBC")
    private String percentualReducaoBaseCalculo; // pRedBC

    @Element(name = "vICMSDeson", required = false)
    private String valorICMSDesonerado; // vICMSDeson

    @Element(name = "cBenef", required = false)
    private String codigoBeneficioFiscal; // cBenef

    public NFComInfoItemImpostoICMS20() {
        super("ICMS20", NFComSituacaoTributariaICMS.CST_20);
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
     * Código de Benefício Fiscal na UF aplicado ao item.
     * <p>Tag {@code cBenef}.</p>
     */
    public void setCodigoBeneficioFiscal(final String codigoBeneficioFiscal) {
        if (codigoBeneficioFiscal != null && !codigoBeneficioFiscal.matches("[!-\u00ff]{8}|[!-\u00ff]{10}")) {
            throw new IllegalStateException(String.format("Código de Benefício Fiscal na UF aplicado ao item (%s) fora do padrao do XSD", codigoBeneficioFiscal));
        }
        this.codigoBeneficioFiscal = codigoBeneficioFiscal;
    }
}
