package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoCofaturamentoTest {

    @Test
    public void naoDevePermitirChaveNFComLocalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoCofaturamento().setChaveNFComLocal("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDE"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gCofat xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><chNFComLocal>ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD</chNFComLocal><gNF><CNPJ>12345678000195</CNPJ><mod>21</mod><serie>ABC</serie><nNF>12345678</nNF><CompetEmis>123456</CompetEmis><hash115>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</hash115></gNF></gCofat>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoCofaturamento().toString());
    }
}
