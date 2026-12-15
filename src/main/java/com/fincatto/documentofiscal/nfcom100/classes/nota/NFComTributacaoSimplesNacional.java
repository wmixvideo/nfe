package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>gTribSN</h1>
 * Grupo {@code gTribSN} da NFCom.
 */
@Root(name = "gTribSN")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTributacaoSimplesNacional extends DFBase {

    private static final long serialVersionUID = 2326937811701830427L;

    @Element(name = "gIBSSN", required = false)
    private NFComIBSSimplesNacional ibs; // gIBSSN

    @Element(name = "gCBSSN", required = false)
    private NFComCBSSimplesNacional cbs; // gCBSSN

    public NFComIBSSimplesNacional getIbs() {
        return this.ibs;
    }

    /**
     * Tributação SN do IBS
     * <p>Tag {@code gIBSSN}.</p>
     */
    public void setIbs(final NFComIBSSimplesNacional ibs) {
        this.ibs = ibs;
    }

    public NFComCBSSimplesNacional getCbs() {
        return this.cbs;
    }

    /**
     * Tributação SN do CBS
     * <p>Tag {@code gCBSSN}.</p>
     */
    public void setCbs(final NFComCBSSimplesNacional cbs) {
        this.cbs = cbs;
    }

}
