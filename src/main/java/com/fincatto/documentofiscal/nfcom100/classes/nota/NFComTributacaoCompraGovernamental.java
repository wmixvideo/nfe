package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações da composição do valor do IBS e da CBS em compras governamental</h1>
 * Grupo {@code gTribCompraGov} da NFCom.
 */
@Root(name = "gTribCompraGov")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTributacaoCompraGovernamental extends DFBase {

    private static final long serialVersionUID = -4475776241136531211L;

    @Element(name = "pAliqIBSUF")
    private String aliquotaIBSUF; // pAliqIBSUF

    @Element(name = "vTribIBSUF")
    private String valorTributoIBSUF; // vTribIBSUF

    @Element(name = "pAliqIBSMun")
    private String aliquotaIBSMunicipio; // pAliqIBSMun

    @Element(name = "vTribIBSMun")
    private String valorTributoIBSMunicipio; // vTribIBSMun

    @Element(name = "pAliqCBS")
    private String aliquotaCBS; // pAliqCBS

    @Element(name = "vTribCBS")
    private String valorTributoCBS; // vTribCBS

    public String getAliquotaIBSUF() {
        return this.aliquotaIBSUF;
    }

    /**
     * Alíquota do IBS de competência do Estado
     * <p>Tag {@code pAliqIBSUF}.</p>
     */
    public void setAliquotaIBSUF(final BigDecimal aliquotaIBSUF) {
        this.aliquotaIBSUF = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSUF, "pAliqIBSUF");
    }

    public String getValorTributoIBSUF() {
        return this.valorTributoIBSUF;
    }

    /**
     * Valor que seria devido a UF, sem aplicação do Art. 473. da LC 214/2025
     * <p>Tag {@code vTribIBSUF}.</p>
     */
    public void setValorTributoIBSUF(final BigDecimal valorTributoIBSUF) {
        this.valorTributoIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoIBSUF, "Valor que seria devido a UF, sem aplicação do Art");
    }

    public String getAliquotaIBSMunicipio() {
        return this.aliquotaIBSMunicipio;
    }

    /**
     * Alíquota do IBS de competência do Município
     * <p>Tag {@code pAliqIBSMun}.</p>
     */
    public void setAliquotaIBSMunicipio(final BigDecimal aliquotaIBSMunicipio) {
        this.aliquotaIBSMunicipio = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSMunicipio, "pAliqIBSMun");
    }

    public String getValorTributoIBSMunicipio() {
        return this.valorTributoIBSMunicipio;
    }

    /**
     * Valor que seria devido ao município, sem aplicação do Art. 473. da LC 214/2025
     * <p>Tag {@code vTribIBSMun}.</p>
     */
    public void setValorTributoIBSMunicipio(final BigDecimal valorTributoIBSMunicipio) {
        this.valorTributoIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoIBSMunicipio, "Valor que seria devido ao município, sem aplicação do Art");
    }

    public String getAliquotaCBS() {
        return this.aliquotaCBS;
    }

    /**
     * Alíquota da CBS
     * <p>Tag {@code pAliqCBS}.</p>
     */
    public void setAliquotaCBS(final BigDecimal aliquotaCBS) {
        this.aliquotaCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaCBS, "pAliqCBS");
    }

    public String getValorTributoCBS() {
        return this.valorTributoCBS;
    }

    /**
     * Valor que seria devido a CBS, sem aplicação do Art. 473. da LC 214/2025
     * <p>Tag {@code vTribCBS}.</p>
     */
    public void setValorTributoCBS(final BigDecimal valorTributoCBS) {
        this.valorTributoCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoCBS, "Valor que seria devido a CBS, sem aplicação do Art");
    }

}
