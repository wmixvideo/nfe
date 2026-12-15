package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>gIBSCBS</h1>
 * Grupo {@code gIBSCBS} da NFCom.
 */
@Root(name = "gIBSCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComIBSCBS extends DFBase {

    private static final long serialVersionUID = -3834330219251106086L;

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "gIBSUF")
    private NFComIBSUF ibsUF; // gIBSUF

    @Element(name = "gIBSMun")
    private NFComIBSMunicipio ibsMunicipio; // gIBSMun

    @Element(name = "vIBS")
    private String valorIBS; // vIBS

    @Element(name = "gCBS")
    private NFComCBS cbs; // gCBS

    @Element(name = "gTribRegular", required = false)
    private NFComTributacaoRegular tributacaoRegular; // gTribRegular

    @Element(name = "gTribCompraGov", required = false)
    private NFComTributacaoCompraGovernamental tributacaoCompraGovernamental; // gTribCompraGov

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor do BC
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor do BC");
    }

    public NFComIBSUF getIbsUF() {
        return this.ibsUF;
    }

    /**
     * Grupo de informações do IBS na UF
     * <p>Tag {@code gIBSUF}.</p>
     */
    public void setIbsUF(final NFComIBSUF ibsUF) {
        this.ibsUF = ibsUF;
    }

    public NFComIBSMunicipio getIbsMunicipio() {
        return this.ibsMunicipio;
    }

    /**
     * Grupo de Informações do IBS no Município
     * <p>Tag {@code gIBSMun}.</p>
     */
    public void setIbsMunicipio(final NFComIBSMunicipio ibsMunicipio) {
        this.ibsMunicipio = ibsMunicipio;
    }

    public String getValorIBS() {
        return this.valorIBS;
    }

    /**
     * Valor do IBS
     * <p>Tag {@code vIBS}.</p>
     */
    public void setValorIBS(final BigDecimal valorIBS) {
        this.valorIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBS, "Valor do IBS");
    }

    public NFComCBS getCbs() {
        return this.cbs;
    }

    /**
     * Grupo de Tributação da CBS
     * <p>Tag {@code gCBS}.</p>
     */
    public void setCbs(final NFComCBS cbs) {
        this.cbs = cbs;
    }

    public NFComTributacaoRegular getTributacaoRegular() {
        return this.tributacaoRegular;
    }

    /**
     * Grupo de informações da Tributação Regular. Informar como seria a tributação caso não cumprida a condição
     * resolutória/suspensiva. Exemplo 1: Art. 442, §4. Operações com ZFM e ALC. Exemplo 2: Operações com suspensão
     * do tributo.
     * <p>Tag {@code gTribRegular}.</p>
     */
    public void setTributacaoRegular(final NFComTributacaoRegular tributacaoRegular) {
        this.tributacaoRegular = tributacaoRegular;
    }

    public NFComTributacaoCompraGovernamental getTributacaoCompraGovernamental() {
        return this.tributacaoCompraGovernamental;
    }

    /**
     * Grupo de informações da composição do valor do IBS e da CBS em compras governamental
     * <p>Tag {@code gTribCompraGov}.</p>
     */
    public void setTributacaoCompraGovernamental(final NFComTributacaoCompraGovernamental tributacaoCompraGovernamental) {
        this.tributacaoCompraGovernamental = tributacaoCompraGovernamental;
    }

}
