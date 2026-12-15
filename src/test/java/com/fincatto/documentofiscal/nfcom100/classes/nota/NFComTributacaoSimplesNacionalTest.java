package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComTributacaoSimplesNacionalTest {

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gTribSN xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><gIBSSN><pIBSSN>17.50</pIBSSN><vIBSSN>100.00</vIBSSN></gIBSSN><gCBSSN><pCBSSN>17.50</pCBSSN><vCBSSN>100.00</vCBSSN></gCBSSN></gTribSN>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComTributacaoSimplesNacional().toString());
    }
}
