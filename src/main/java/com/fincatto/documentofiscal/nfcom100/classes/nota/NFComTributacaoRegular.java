package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações da Tributação Regular. Informar como seria a tributação caso não cumprida a condição resolutória/suspensiva. Exemplo 1: Art. 442, §4. Operações com ZFM e ALC. Exemplo 2: Operações com suspensão do tributo.</h1>
 * Grupo {@code gTribRegular} da NFCom.
 */
@Root(name = "gTribRegular")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTributacaoRegular extends DFBase {

    private static final long serialVersionUID = -1156581506343924959L;

    @Element(name = "CSTReg")
    private NFNotaInfoImpostoTributacaoIBSCBS situacaoTributariaRegular; // CSTReg

    @Element(name = "cClassTribReg")
    private String classificacaoTributariaRegular; // cClassTribReg

    @Element(name = "pAliqEfetRegIBSUF")
    private String aliquotaEfetivaRegularIBSUF; // pAliqEfetRegIBSUF

    @Element(name = "vTribRegIBSUF")
    private String valorTributoRegularIBSUF; // vTribRegIBSUF

    @Element(name = "pAliqEfetRegIBSMun")
    private String aliquotaEfetivaRegularIBSMunicipio; // pAliqEfetRegIBSMun

    @Element(name = "vTribRegIBSMun")
    private String valorTributoRegularIBSMunicipio; // vTribRegIBSMun

    @Element(name = "pAliqEfetRegCBS")
    private String aliquotaEfetivaRegularCBS; // pAliqEfetRegCBS

    @Element(name = "vTribRegCBS")
    private String valorTributoRegularCBS; // vTribRegCBS

    public NFNotaInfoImpostoTributacaoIBSCBS getSituacaoTributariaRegular() {
        return this.situacaoTributariaRegular;
    }

    /**
     * Código da Situação Tributária do IBS e CBS Informar qual seria o CST caso não cumprida a condição
     * resolutória/suspensiva
     * <p>Tag {@code CSTReg}.</p>
     */
    public void setSituacaoTributariaRegular(final NFNotaInfoImpostoTributacaoIBSCBS situacaoTributariaRegular) {
        this.situacaoTributariaRegular = situacaoTributariaRegular;
    }

    public String getClassificacaoTributariaRegular() {
        return this.classificacaoTributariaRegular;
    }

    /**
     * Informar qual seria o cClassTrib caso não cumprida a condição resolutória/suspensiva
     * <p>Tag {@code cClassTribReg}.</p>
     */
    public void setClassificacaoTributariaRegular(final String classificacaoTributariaRegular) {
        DFStringValidador.validaIntervalo(classificacaoTributariaRegular, 6, 6, "Classificação tributária regular (cClassTribReg)", true);
        this.classificacaoTributariaRegular = classificacaoTributariaRegular;
    }

    public String getAliquotaEfetivaRegularIBSUF() {
        return this.aliquotaEfetivaRegularIBSUF;
    }

    /**
     * Alíquota do IBS da UF Informar como seria a Alíquota caso não cumprida a condição resolutória/suspensiva
     * <p>Tag {@code pAliqEfetRegIBSUF}.</p>
     */
    public void setAliquotaEfetivaRegularIBSUF(final BigDecimal aliquotaEfetivaRegularIBSUF) {
        this.aliquotaEfetivaRegularIBSUF = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaEfetivaRegularIBSUF, "Alíquota do IBS da UF");
    }

    public String getValorTributoRegularIBSUF() {
        return this.valorTributoRegularIBSUF;
    }

    /**
     * Valor do IBS da UF Informar como seria o valor do Tributo caso não cumprida a condição resolutória/suspensiva
     * <p>Tag {@code vTribRegIBSUF}.</p>
     */
    public void setValorTributoRegularIBSUF(final BigDecimal valorTributoRegularIBSUF) {
        this.valorTributoRegularIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoRegularIBSUF, "Valor do IBS da UF");
    }

    public String getAliquotaEfetivaRegularIBSMunicipio() {
        return this.aliquotaEfetivaRegularIBSMunicipio;
    }

    /**
     * Alíquota do IBS do Município Informar como seria a Alíquota caso não cumprida a condição
     * resolutória/suspensiva
     * <p>Tag {@code pAliqEfetRegIBSMun}.</p>
     */
    public void setAliquotaEfetivaRegularIBSMunicipio(final BigDecimal aliquotaEfetivaRegularIBSMunicipio) {
        this.aliquotaEfetivaRegularIBSMunicipio = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaEfetivaRegularIBSMunicipio, "Alíquota do IBS do Município");
    }

    public String getValorTributoRegularIBSMunicipio() {
        return this.valorTributoRegularIBSMunicipio;
    }

    /**
     * Valor do IBS do Município Informar como seria o valor do Tributo caso não cumprida a condição
     * resolutória/suspensiva
     * <p>Tag {@code vTribRegIBSMun}.</p>
     */
    public void setValorTributoRegularIBSMunicipio(final BigDecimal valorTributoRegularIBSMunicipio) {
        this.valorTributoRegularIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoRegularIBSMunicipio, "Valor do IBS do Município");
    }

    public String getAliquotaEfetivaRegularCBS() {
        return this.aliquotaEfetivaRegularCBS;
    }

    /**
     * Alíquota da CBS Informar como seria a Alíquota caso não cumprida a condição resolutória/suspensiva
     * <p>Tag {@code pAliqEfetRegCBS}.</p>
     */
    public void setAliquotaEfetivaRegularCBS(final BigDecimal aliquotaEfetivaRegularCBS) {
        this.aliquotaEfetivaRegularCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaEfetivaRegularCBS, "Alíquota da CBS");
    }

    public String getValorTributoRegularCBS() {
        return this.valorTributoRegularCBS;
    }

    /**
     * Valor da CBS Informar como seria o valor do Tributo caso não cumprida a condição resolutória/suspensiva
     * <p>Tag {@code vTribRegCBS}.</p>
     */
    public void setValorTributoRegularCBS(final BigDecimal valorTributoRegularCBS) {
        this.valorTributoRegularCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoRegularCBS, "Valor da CBS");
    }

}
