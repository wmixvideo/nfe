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
 * <h1>Tributação Isenta, Não tributada</h1>
 * Grupo {@code ICMS40} da NFCom.
 */
@Root(name = "ICMS40")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMS40 extends DFBase {

    private static final long serialVersionUID = -2717204399291294288L;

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
     * Classificação Tributária do serviço 40=Isenta; 41=Não tributada;
     * Valores aceitos pelo XSD: 40, 41
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (!NFComSituacaoTributariaICMS.CST_40.equals(situacaoTributaria) && !NFComSituacaoTributariaICMS.CST_41.equals(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo ICMS40: " + situacaoTributaria);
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
