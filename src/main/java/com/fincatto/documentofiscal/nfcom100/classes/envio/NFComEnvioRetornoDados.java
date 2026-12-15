package com.fincatto.documentofiscal.nfcom100.classes.envio;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;

/**
 * Retorno do envio da NFCom ({@code retNFCom}) junto com a NFCom assinada que foi enviada.
 */
public class NFComEnvioRetornoDados extends DFBase {

    private static final long serialVersionUID = 6213978140651473042L;

    private final NFComEnvioRetorno retorno;
    private final NFCom nfcomAssinada;

    public NFComEnvioRetornoDados(final NFComEnvioRetorno retorno, final NFCom nfcomAssinada) {
        this.retorno = retorno;
        this.nfcomAssinada = nfcomAssinada;
    }

    public NFComEnvioRetorno getRetorno() {
        return this.retorno;
    }

    public NFCom getNfcomAssinada() {
        return this.nfcomAssinada;
    }
}
