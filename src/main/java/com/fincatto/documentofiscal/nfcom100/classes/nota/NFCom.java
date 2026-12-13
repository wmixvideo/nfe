package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe310.classes.nota.assinatura.NFSignature;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Nota Fiscal Fatura de Servico de Comunicacao Eletronica (NFCom), modelo 62</h1>
 */
@Root(name = "NFCom")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFCom extends DFBase {

    private static final long serialVersionUID = -3195623745028341837L;

    @Element(name = "infNFCom")
    private NFComInfo info; // infNFCom

    @Element(name = "infNFComSupl")
    private NFComInfoSuplementar infoSuplementar; // infNFComSupl

    @Element(name = "Signature", required = false)
    private NFSignature assinatura; // Signature

    public NFComInfo getInfo() {
        return this.info;
    }

    /**
     * Informações da NFCom
     * <p>Tag {@code infNFCom}.</p>
     */
    public void setInfo(final NFComInfo info) {
        this.info = info;
    }

    public NFComInfoSuplementar getInfoSuplementar() {
        return this.infoSuplementar;
    }

    /**
     * Informacoes suplementares (QR Code). Preenchido pelo {@code WSFacade} na assinatura da NFCom.
     * <p>Tag {@code infNFComSupl}.</p>
     */
    public void setInfoSuplementar(final NFComInfoSuplementar infoSuplementar) {
        this.infoSuplementar = infoSuplementar;
    }

    public NFSignature getAssinatura() {
        return this.assinatura;
    }

    /**
     * Assinatura XML do grupo identificado pelo atributo Id
     * <p>Tag {@code Signature}.</p>
     */
    public void setAssinatura(final NFSignature assinatura) {
        this.assinatura = assinatura;
    }
}
