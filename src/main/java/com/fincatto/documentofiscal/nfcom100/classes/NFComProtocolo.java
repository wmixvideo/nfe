package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe310.classes.nota.assinatura.NFSignature;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Protocolo de autorizacao da NFCom (tag {@code protNFCom}).
 */
@Root(name = "protNFCom")
public class NFComProtocolo extends DFBase {
    private static final long serialVersionUID = -6436916462214396418L;

    @Attribute(name = "versao")
    private String versao; // versao

    @Element(name = "infProt")
    private NFComProtocoloInfo protocoloInfo; // infProt

    @Element(name = "infFisco", required = false)
    private NFComProtocoloInfoFisco infoFisco; // infFisco

    @Element(name = "Signature", required = false)
    private NFSignature assinatura; // Signature

    public String getVersao() {
        return this.versao;
    }

    public void setVersao(final String versao) {
        this.versao = versao;
    }

    public NFComProtocoloInfo getProtocoloInfo() {
        return this.protocoloInfo;
    }

    public void setProtocoloInfo(final NFComProtocoloInfo protocoloInfo) {
        this.protocoloInfo = protocoloInfo;
    }

    public NFComProtocoloInfoFisco getInfoFisco() {
        return this.infoFisco;
    }

    public void setInfoFisco(final NFComProtocoloInfoFisco infoFisco) {
        this.infoFisco = infoFisco;
    }

    public NFSignature getAssinatura() {
        return this.assinatura;
    }

    public void setAssinatura(final NFSignature assinatura) {
        this.assinatura = assinatura;
    }
}
