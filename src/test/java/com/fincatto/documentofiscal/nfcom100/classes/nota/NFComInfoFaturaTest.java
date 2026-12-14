package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoFaturaTest {

    @Test
    public void naoDevePermitirCompetenciaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCompetencia("1234567"));
    }

    @Test
    public void naoDevePermitirCompetenciaNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFatura objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFatura();
            objeto.setCompetencia(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataVencimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFatura objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFatura();
            objeto.setDataVencimento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoBarrasComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCodigoBarras("1234567890123456789012345678901234567890123456789"));
    }

    @Test
    public void naoDevePermitirCodigoBarrasNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoFatura objeto = FabricaDeObjetosFakeNFCom.getNFComInfoFatura();
            objeto.setCodigoBarras(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoDebitoAutomaticoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCodigoDebitoAutomatico("123456789012345678901"));
    }

    @Test
    public void naoDevePermitirCodigoBancoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCodigoBanco("ABCDEF"));
    }

    @Test
    public void naoDevePermitirCodigoAgenciaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCodigoAgencia("ABCDEFGHIJA"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<gFat xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><CompetFat>202605</CompetFat><dVencFat>2026-06-10</dVencFat><dPerUsoIni>2026-04-01</dPerUsoIni><dPerUsoFim>2026-04-30</dPerUsoFim><codBarras>23790000000000000000000000000000000000000000</codBarras></gFat>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoFatura().toString());
    }

    @Test
    public void naoDevePermitirCompetenciaSemSeisDigitos() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoFatura().setCompetencia("20261"));
    }
}
