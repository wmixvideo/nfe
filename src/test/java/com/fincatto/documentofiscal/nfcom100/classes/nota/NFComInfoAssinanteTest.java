package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoAssinanteTest {

    @Test
    public void naoDevePermitirCodigoAssinanteComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAssinante().setCodigoAssinante("ABCDEFGHIJABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirCodigoAssinanteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoAssinante objeto = FabricaDeObjetosFakeNFCom.getNFComInfoAssinante();
            objeto.setCodigoAssinante(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoAssinanteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoAssinante objeto = FabricaDeObjetosFakeNFCom.getNFComInfoAssinante();
            objeto.setTipoAssinante(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoServicoUtilizadoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoAssinante objeto = FabricaDeObjetosFakeNFCom.getNFComInfoAssinante();
            objeto.setTipoServicoUtilizado(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroContratoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAssinante().setNumeroContrato("ABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirNumeroTerminalPrincipalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAssinante().setNumeroTerminalPrincipal("1234567890123"));
    }

    @Test
    public void naoDevePermitirCodigoMunicipioTerminalPrincipalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAssinante().setCodigoMunicipioTerminalPrincipal("12345678"));
    }

    @Test
    public void naoDevePermitirNumeroTerminalAdicionalComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoAssinante().setNumeroTerminalAdicional("1234567890123"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<assinante xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><iCodAssinante>998877</iCodAssinante><tpAssinante>3</tpAssinante><tpServUtil>4</tpServUtil><nContrato>CT-2026-0001</nContrato><dContratoIni>2026-01-01</dContratoIni></assinante>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoAssinante().toString());
    }
}
