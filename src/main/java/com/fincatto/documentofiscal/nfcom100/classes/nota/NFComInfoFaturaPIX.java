package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do PIX</h1>
 * Grupo {@code gPIX} da NFCom.
 */
@Root(name = "gPIX")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoFaturaPIX extends DFBase {

    private static final long serialVersionUID = -1352905675199798691L;

    @Element(name = "urlQRCodePIX")
    private String urlQRCode; // urlQRCodePIX

    public String getUrlQRCode() {
        return this.urlQRCode;
    }

    /**
     * URL do QRCode do PIX que será apresentado na fatura
     * <p>Tag {@code urlQRCodePIX}.</p>
     */
    public void setUrlQRCode(final String urlQRCode) {
        DFStringValidador.validaIntervalo(urlQRCode, 2, 2000, "URL do QRCode do PIX que será apresentado na fatura");
        this.urlQRCode = urlQRCode;
    }

}
