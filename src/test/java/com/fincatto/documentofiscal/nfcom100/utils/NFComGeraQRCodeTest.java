package com.fincatto.documentofiscal.nfcom100.utils;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.NFComConfigFake;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComGeraQRCodeTest {

    @Test
    public void deveGerarQRCodeEmissaoNormal() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        final String chave = nfcom.getInfo().getIdentificador().substring(5);
        Assertions.assertEquals("https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode?chNFCom=" + chave + "&tpAmb=2", new NFComGeraQRCode(nfcom, new NFComConfigFake()).getQRCode());
    }

    @Test
    public void deveAssinarChaveNoQRCodeEmContingencia() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setTipoEmissao(NFComTipoEmissao.CONTINGENCIA);
        final String qrCode = new NFComGeraQRCode(nfcom, new NFComConfigFake()).getQRCode();
        Assertions.assertTrue(qrCode.contains("&tpAmb=2&sign="));
    }
}
