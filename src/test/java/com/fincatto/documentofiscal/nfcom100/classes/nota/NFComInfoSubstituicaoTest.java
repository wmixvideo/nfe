package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoSubstituicaoTest {

    @Test
    public void naoDevePermitirChaveNFComComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoSubstituicao().setChaveNFCom("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDE"));
    }

    @Test
    public void naoDevePermitirMotivoSubstituicaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoSubstituicao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoSubstituicao();
            objeto.setMotivoSubstituicao(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gSub xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><chNFCom>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chNFCom><gNF><CNPJ>12345678000195</CNPJ><mod>21</mod><serie>ABC</serie><nNF>12345678</nNF><CompetEmis>123456</CompetEmis><hash115>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hash115></gNF><motSub>01</motSub></gSub>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoSubstituicao().toString());
    }
}
