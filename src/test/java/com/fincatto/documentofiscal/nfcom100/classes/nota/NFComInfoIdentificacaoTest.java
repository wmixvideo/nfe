package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComInfoIdentificacaoTest {

    @Test
    public void naoDevePermitirCodigoUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setCodigoUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirModeloNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setModelo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirSerieComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoIdentificacao().setSerie(1000));
    }

    @Test
    public void naoDevePermitirNumeroComTamanhoInvalido() {
        Assertions.assertThrows(NumberFormatException.class, () -> new NFComInfoIdentificacao().setNumero(1000000000));
    }

    @Test
    public void naoDevePermitirCodigoNumericoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setCodigoNumerico("12345678"));
    }

    @Test
    public void naoDevePermitirCodigoNumericoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setCodigoNumerico(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDigitoVerificadorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setDigitoVerificador("12"));
    }

    @Test
    public void naoDevePermitirDigitoVerificadorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setDigitoVerificador(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataHoraEmissaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setDataHoraEmissao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoEmissaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setTipoEmissao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirNumeroSiteAutorizadorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setNumeroSiteAutorizador("12"));
    }

    @Test
    public void naoDevePermitirNumeroSiteAutorizadorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setNumeroSiteAutorizador(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoMunicipioFatoGeradorComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setCodigoMunicipioFatoGerador("12345678"));
    }

    @Test
    public void naoDevePermitirCodigoMunicipioFatoGeradorNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setCodigoMunicipioFatoGerador(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirFinalidadeNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setFinalidade(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirTipoFaturamentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setTipoFaturamento(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoProcessoEmissaoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setVersaoProcessoEmissao("ABCDEFGHIJABCDEFGHIJA"));
    }

    @Test
    public void naoDevePermitirVersaoProcessoEmissaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComInfoIdentificacao objeto = FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao();
            objeto.setVersaoProcessoEmissao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirIndicadorPrePagoComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorPrePago("AB"));
    }

    @Test
    public void naoDevePermitirIndicadorCessaoMeiosRedeComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorCessaoMeiosRede("AB"));
    }

    @Test
    public void naoDevePermitirIndicadorNotaEntradaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorNotaEntrada("AB"));
    }

    @Test
    public void naoDevePermitirJustificativaContingenciaComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setJustificativaContingencia("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFG"));
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<ide xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><cUF>43</cUF><tpAmb>2</tpAmb><mod>62</mod><serie>1</serie><nNF>123</nNF><cNF>1234567</cNF><cDV>4</cDV><dhEmi>2026-05-10T10:30:00-03:00</dhEmi><tpEmis>1</tpEmis><nSiteAutoriz>0</nSiteAutoriz><cMunFG>4314902</cMunFG><finNFCom>0</finNFCom><tpFat>0</tpFat><verProc>java-nfe-1.0</verProc></ide>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao().toString());
    }

    @Test
    public void naoDevePermitirValoresForaDoPadraoDoXSD() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setNumero(0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComInfoIdentificacao().setModelo(DFModelo.NFE));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorPrePago("2"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorCessaoMeiosRede("0"));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComInfoIdentificacao().setIndicadorNotaEntrada("A"));
    }
}
