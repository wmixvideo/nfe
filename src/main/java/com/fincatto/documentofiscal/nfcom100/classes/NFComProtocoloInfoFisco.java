package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * Mensagem da SEFAZ para o emissor (grupo {@code infFisco} do protocolo).
 */
@Root(name = "infFisco")
public class NFComProtocoloInfoFisco extends DFBase {
    private static final long serialVersionUID = 4419640214393318093L;

    @Element(name = "cMsg")
    private String codigoMensagem; // cMsg

    @Element(name = "xMsg")
    private String mensagem; // xMsg

    public String getCodigoMensagem() {
        return this.codigoMensagem;
    }

    public void setCodigoMensagem(final String codigoMensagem) {
        this.codigoMensagem = codigoMensagem;
    }

    public String getMensagem() {
        return this.mensagem;
    }

    public void setMensagem(final String mensagem) {
        this.mensagem = mensagem;
    }
}
