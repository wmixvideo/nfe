package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informações suplementares da NFCom</h1>
 * Grupo {@code infNFComSupl} da NFCom.
 */
@Root(name = "infNFComSupl")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoSuplementar extends DFBase {

    private static final long serialVersionUID = 3489225272512365324L;

    @Element(data = true, name = "qrCodNFCom")
    private String qrCode; // qrCodNFCom

    public String getQrCode() {
        return this.qrCode;
    }

    /**
     * Texto com o QR-Code para consulta da NFCom
     * <p>Tag {@code qrCodNFCom}.</p>
     */
    public void setQrCode(final String qrCode) {
        DFStringValidador.validaIntervalo(qrCode, 50, 1000, "Texto com o QR-Code para consulta da NFCom");
        this.qrCode = qrCode;
    }

}
