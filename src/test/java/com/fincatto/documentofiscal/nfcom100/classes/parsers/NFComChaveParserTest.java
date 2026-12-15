package com.fincatto.documentofiscal.nfcom100.classes.parsers;

import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class NFComChaveParserTest {

    private NFComChaveParser parser;

    @BeforeEach
    public void setUp() {
        this.parser = new NFComChaveParser("43260512345678000195620010000001231012345673");
    }

    @Test
    public void deveRetornarUnidadeFederativaCorreta() {
        Assertions.assertEquals(DFUnidadeFederativa.RS, this.parser.getNFUnidadeFederativa());
    }

    @Test
    public void deveRetornarDataEmissaoCorreta() {
        Assertions.assertEquals(LocalDate.of(2026, 5, 1), this.parser.getDataEmissao());
    }

    @Test
    public void deveRetornarCnpjEmitente() {
        Assertions.assertEquals("12345678000195", this.parser.getCnpjEmitente());
    }

    @Test
    public void deveRetornarCnpjEmitenteAlfanumerico() {
        Assertions.assertEquals("12ABC34501DE35", new NFComChaveParser("43260512ABC34501DE35620010000001231012345673").getCnpjEmitente());
    }

    @Test
    public void deveRetornarDemaisCamposNasPosicoesDoLeiaute() {
        Assertions.assertEquals(DFModelo.NFCOM, this.parser.getModelo());
        Assertions.assertEquals("001", this.parser.getSerie());
        Assertions.assertEquals("000000123", this.parser.getNumero());
        Assertions.assertEquals(NFComTipoEmissao.NORMAL, this.parser.getFormaEmissao());
        Assertions.assertEquals("0", this.parser.getNumeroSiteAutorizador());
        Assertions.assertEquals("1234567", this.parser.getCodigoNumerico());
        Assertions.assertEquals("3", this.parser.getDV());
    }

    @Test
    public void deveFormatarChave() {
        Assertions.assertEquals("4326 0512 3456 7800 0195 6200 1000 0001 2310 1234 5673", this.parser.getFormatado());
    }

    @Test
    public void deveAceitarChaveComMascara() {
        Assertions.assertEquals("43260512345678000195620010000001231012345673", new NFComChaveParser("4326 0512 3456 7800 0195 6200 1000 0001 2310 1234 5673").getChave());
    }

    @Test
    public void naoDeveAceitarChaveComTamanhoInvalido() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComChaveParser("4326051234567800019562001000000123101234567"));
    }

    @Test
    public void naoDeveAceitarLetraForaDoCnpj() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComChaveParser("4326051234567800019562001000000123101234567A"));
    }

    @Test
    public void naoDeveAceitarLetraNosDigitosVerificadoresDoCnpj() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComChaveParser("43260512ABC34501DE3A620010000001231012345673"));
    }

    @Test
    public void deveConferirDigitoVerificador() {
        Assertions.assertTrue(this.parser.isDVValido());
        Assertions.assertTrue(new NFComChaveParser("43260512ABC34501DE35620010000001231012345673").isDVValido());
        Assertions.assertFalse(new NFComChaveParser("43260512345678000195620010000001231012345674").isDVValido());
    }

    @Test
    public void naoDeveValidarChaveComDigitoVerificadorErrado() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComChaveParser("43260512345678000195620010000001231012345674").validaChaveNFCom());
    }

    @Test
    public void naoDeveValidarChaveDeOutroModelo() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new NFComChaveParser("43260512345678000195550010000001231012345673").validaChaveNFCom());
    }
}
