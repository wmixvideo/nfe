package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do IBS na UF</h1>
 * Grupo {@code gIBSUF} da NFCom.
 */
@Root(name = "gIBSUF")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComIBSUF extends DFBase {

    private static final long serialVersionUID = -2847735558574464102L;

    @Element(name = "pIBSUF")
    private String aliquotaIBSUF; // pIBSUF

    @Element(name = "gDif", required = false)
    private NFComDiferimento diferimento; // gDif

    @Element(name = "gDevTrib", required = false)
    private NFComDevolucaoTributo devolucaoTributo; // gDevTrib

    @Element(name = "gRed", required = false)
    private NFComReducaoAliquota reducaoAliquota; // gRed

    @Element(name = "vIBSUF")
    private String valorIBSUF; // vIBSUF

    public String getAliquotaIBSUF() {
        return this.aliquotaIBSUF;
    }

    /**
     * Aliquota do IBS de competência das UF (em percentual)
     * <p>Tag {@code pIBSUF}.</p>
     */
    public void setAliquotaIBSUF(final BigDecimal aliquotaIBSUF) {
        this.aliquotaIBSUF = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSUF, "Aliquota do IBS de competência das UF (em percentual)");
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

    public String getValorIBSUF() {
        return this.valorIBSUF;
    }

    /**
     * Valor do IBS de competência das UF
     * <p>Tag {@code vIBSUF}.</p>
     */
    public void setValorIBSUF(final BigDecimal valorIBSUF) {
        this.valorIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSUF, "Valor do IBS de competência das UF");
    }

}
