package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocolo;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.time.ZonedDateTime;

/**
 * NFCom autorizada: nota com o protocolo de autorizacao (tag {@code nfcomProc}).
 */
@Root(name = "nfcomProc")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComProcessado extends DFBase {
    private static final long serialVersionUID = 2195563791328845164L;

    @Attribute(name = "versao")
    private String versao; // versao

    @Attribute(name = "ipTransmissor", required = false)
    private String ipTransmissor; // ipTransmissor

    @Attribute(name = "nPortaCon", required = false)
    private String portaConexao; // nPortaCon

    @Attribute(name = "dhConexao", required = false)
    private ZonedDateTime dataHoraConexao; // dhConexao

    @Element(name = "NFCom")
    private NFCom nfcom; // NFCom

    @Element(name = "protNFCom")
    private NFComProtocolo protocolo; // protNFCom

    public String getVersao() {
        return this.versao;
    }

    public void setVersao(final String versao) {
        this.versao = versao;
    }

    public String getIpTransmissor() {
        return this.ipTransmissor;
    }

    public void setIpTransmissor(final String ipTransmissor) {
        this.ipTransmissor = ipTransmissor;
    }

    public String getPortaConexao() {
        return this.portaConexao;
    }

    public void setPortaConexao(final String portaConexao) {
        this.portaConexao = portaConexao;
    }

    public ZonedDateTime getDataHoraConexao() {
        return this.dataHoraConexao;
    }

    public void setDataHoraConexao(final ZonedDateTime dataHoraConexao) {
        this.dataHoraConexao = dataHoraConexao;
    }

    public NFCom getNfcom() {
        return this.nfcom;
    }

    public void setNfcom(final NFCom nfcom) {
        this.nfcom = nfcom;
    }

    public NFComProtocolo getProtocolo() {
        return this.protocolo;
    }

    public void setProtocolo(final NFComProtocolo protocolo) {
        this.protocolo = protocolo;
    }
}
