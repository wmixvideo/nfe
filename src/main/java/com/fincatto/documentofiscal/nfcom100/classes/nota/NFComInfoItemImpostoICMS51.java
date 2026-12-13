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
 * <h1>Tributação com Diferimento A exigência do preenchimento das informações do ICMS diferido fica a critério de cada UF</h1>
 * Grupo {@code ICMS51} da NFCom.
 */
@Root(name = "ICMS51")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMS51 extends DFBase {

    private static final long serialVersionUID = 2578662962849953169L;

    @Element(name = "CST")
    private NFComSituacaoTributariaICMS situacaoTributaria; // CST

    @Element(name = "vICMSDeson", required = false)
    private String valorICMSDesonerado; // vICMSDeson

    @Element(name = "cBenef", required = false)
    private String codigoBeneficioFiscal; // cBenef

    public NFComSituacaoTributariaICMS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * Classificação Tributária do serviço Tributação pelo ICMS 51 - Diferimento
     * Valores aceitos pelo XSD: 51
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (!NFComSituacaoTributariaICMS.CST_51.equals(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo ICMS51: " + situacaoTributaria);
        }
        this.situacaoTributaria = situacaoTributaria;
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

}
