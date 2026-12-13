package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Informações do IBS no Município</h1>
 * Grupo {@code gIBSMun} da NFCom.
 */
@Root(name = "gIBSMun")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComIBSMunicipio extends DFBase {

    private static final long serialVersionUID = -1577596238965848881L;

    @Element(name = "pIBSMun")
    private String aliquotaIBSMunicipio; // pIBSMun

    @Element(name = "gDif", required = false)
    private NFComDiferimento diferimento; // gDif

    @Element(name = "gDevTrib", required = false)
    private NFComDevolucaoTributo devolucaoTributo; // gDevTrib

    @Element(name = "gRed", required = false)
    private NFComReducaoAliquota reducaoAliquota; // gRed

    @Element(name = "vIBSMun")
    private String valorIBSMunicipio; // vIBSMun

    public String getAliquotaIBSMunicipio() {
        return this.aliquotaIBSMunicipio;
    }

    /**
     * Aliquota do IBS Municipal (em percentual)
     * <p>Tag {@code pIBSMun}.</p>
     */
    public void setAliquotaIBSMunicipio(final BigDecimal aliquotaIBSMunicipio) {
        this.aliquotaIBSMunicipio = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSMunicipio, "Aliquota do IBS Municipal (em percentual)");
    }

    public NFComDiferimento getDiferimento() {
        return this.diferimento;
    }

    /**
     * Grupo de campos do Diferimento
     * <p>Tag {@code gDif}.</p>
     */
    public void setDiferimento(final NFComDiferimento diferimento) {
        this.diferimento = diferimento;
    }

    public NFComDevolucaoTributo getDevolucaoTributo() {
        return this.devolucaoTributo;
    }

    /**
     * Grupo de Informações da devolução de tributos
     * <p>Tag {@code gDevTrib}.</p>
     */
    public void setDevolucaoTributo(final NFComDevolucaoTributo devolucaoTributo) {
        this.devolucaoTributo = devolucaoTributo;
    }

    public NFComReducaoAliquota getReducaoAliquota() {
        return this.reducaoAliquota;
    }

    /**
     * Grupo de campos da redução de aliquota
     * <p>Tag {@code gRed}.</p>
     */
    public void setReducaoAliquota(final NFComReducaoAliquota reducaoAliquota) {
        this.reducaoAliquota = reducaoAliquota;
    }

    public String getValorIBSMunicipio() {
        return this.valorIBSMunicipio;
    }

    /**
     * Valor do IBS Municipal
     * <p>Tag {@code vIBSMun}.</p>
     */
    public void setValorIBSMunicipio(final BigDecimal valorIBSMunicipio) {
        this.valorIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSMunicipio, "Valor do IBS Municipal");
    }

}
