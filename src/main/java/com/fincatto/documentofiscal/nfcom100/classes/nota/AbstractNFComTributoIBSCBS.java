package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Element;

/**
 * Base dos grupos gIBSUF, gIBSMun e gCBS: diferimento, devolução de tributos e redução de alíquota.
 */
public abstract class AbstractNFComTributoIBSCBS extends DFBase {

    private static final long serialVersionUID = 5185526384203411752L;

    @Element(name = "gDif", required = false)
    private NFComDiferimento diferimento; // gDif

    @Element(name = "gDevTrib", required = false)
    private NFComDevolucaoTributo devolucaoTributo; // gDevTrib

    @Element(name = "gRed", required = false)
    private NFComReducaoAliquota reducaoAliquota; // gRed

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
}
