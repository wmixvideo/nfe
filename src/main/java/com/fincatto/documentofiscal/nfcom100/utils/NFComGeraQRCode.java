package com.fincatto.documentofiscal.nfcom100.utils;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComAutorizador100;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;

/**
 * Gera a URL do QR Code da NFCom (MOC NFCom, QR Code e Consulta Publica, item 1.2).<br>
 * Emissao normal: URL?chNFCom=...&tpAmb=...<br>
 * Contingencia off-line: acrescenta &sign= com a assinatura RSA-SHA1 (Base64) da chave de acesso.
 */
public class NFComGeraQRCode {

    private final NFCom nfcom;
    private final NFComConfig config;

    public NFComGeraQRCode(final NFCom nfcom, final NFComConfig config) {
        this.nfcom = nfcom;
        this.config = config;
    }

    public String getQRCode() throws Exception {
        final String chaveAcesso = this.nfcom.getInfo().getChaveAcesso();
        final String url = NFComAutorizador100.valueOfCodigoUF(this.nfcom.getInfo().getIdentificacao().getCodigoUF()).getQRCode(this.config.getAmbiente());
        final StringBuilder qrCode = new StringBuilder(url).append("?chNFCom=").append(chaveAcesso).append("&tpAmb=").append(this.config.getAmbiente().getCodigo());
        if (NFComTipoEmissao.CONTINGENCIA.equals(this.nfcom.getInfo().getIdentificacao().getTipoEmissao())) {
            qrCode.append("&sign=").append(new DFAssinaturaDigital(this.config).assinarString(chaveAcesso));
        }
        return qrCode.toString();
    }
}
