package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * URLs conferidas com a relacao de servicos web do Portal NFCom (SVRS).
 */
public class NFComAutorizador100Test {

    @Test
    public void deveBuscarCorretamenteURLsWebServiceMG() {
        final NFComAutorizador100 autorizador = NFComAutorizador100.MG;
        Assertions.assertEquals("https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://portalnfcom.fazenda.mg.gov.br/qrcode", autorizador.getQRCode(DFAmbiente.PRODUCAO));
    }

    @Test
    public void deveBuscarCorretamenteURLsWebServiceMS() {
        final NFComAutorizador100 autorizador = NFComAutorizador100.MS;
        Assertions.assertEquals("https://hom.nfcom.sefaz.ms.gov.br/ws/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hom.nfcom.sefaz.ms.gov.br/ws/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hom.nfcom.sefaz.ms.gov.br/ws/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://hom.nfcom.sefaz.ms.gov.br/ws/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://www.dfe.ms.gov.br/nfcom/qrcode", autorizador.getQRCode(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom.sefaz.ms.gov.br/ws/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.sefaz.ms.gov.br/ws/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.sefaz.ms.gov.br/ws/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.sefaz.ms.gov.br/ws/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://www.dfe.ms.gov.br/nfcom/qrcode", autorizador.getQRCode(DFAmbiente.PRODUCAO));
    }

    @Test
    public void deveBuscarCorretamenteURLsWebServiceMT() {
        final NFComAutorizador100 autorizador = NFComAutorizador100.MT;
        Assertions.assertEquals("https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://homologacao.sefaz.mt.gov.br/nfcom-ext-fe/qrcode", autorizador.getQRCode(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://www.sefaz.mt.gov.br/nfcom/services/NFComRecepcao", autorizador.getNFComRecepcao(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://www.sefaz.mt.gov.br/nfcom/services/NFComRecepcaoEvento", autorizador.getNFComRecepcaoEvento(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://www.sefaz.mt.gov.br/nfcom/services/NFComConsulta", autorizador.getNFComConsulta(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://www.sefaz.mt.gov.br/nfcom/services/NFComStatusServico", autorizador.getNFComStatusServico(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://www.sefaz.mt.gov.br/nfcom-ext-fe/qrcode", autorizador.getQRCode(DFAmbiente.PRODUCAO));
    }

    @Test
    public void deveBuscarCorretamenteURLsWebServiceSVRS() {
        final NFComAutorizador100 autorizador = NFComAutorizador100.SVRS;
        Assertions.assertEquals("https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComConsulta/NFComConsulta.asmx", autorizador.getNFComConsulta(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComRecepcao/NFComRecepcao.asmx", autorizador.getNFComRecepcao(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComRecepcaoEvento/NFComRecepcaoEvento.asmx", autorizador.getNFComRecepcaoEvento(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComStatusServico/NFComStatusServico.asmx", autorizador.getNFComStatusServico(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode", autorizador.getQRCode(DFAmbiente.HOMOLOGACAO));
        Assertions.assertEquals("https://nfcom.svrs.rs.gov.br/WS/NFComConsulta/NFComConsulta.asmx", autorizador.getNFComConsulta(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.svrs.rs.gov.br/WS/NFComRecepcao/NFComRecepcao.asmx", autorizador.getNFComRecepcao(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.svrs.rs.gov.br/WS/NFComRecepcaoEvento/NFComRecepcaoEvento.asmx", autorizador.getNFComRecepcaoEvento(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://nfcom.svrs.rs.gov.br/WS/NFComStatusServico/NFComStatusServico.asmx", autorizador.getNFComStatusServico(DFAmbiente.PRODUCAO));
        Assertions.assertEquals("https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode", autorizador.getQRCode(DFAmbiente.PRODUCAO));
    }

    @Test
    public void deveUsarSVRSParaUFSemAutorizadorProprio() {
        Assertions.assertEquals(NFComAutorizador100.SVRS, NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.RS));
        Assertions.assertEquals(NFComAutorizador100.SVRS, NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.SP));
        Assertions.assertEquals(NFComAutorizador100.MG, NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.MG));
        Assertions.assertEquals(NFComAutorizador100.MS, NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.MS));
        Assertions.assertEquals(NFComAutorizador100.MT, NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.MT));
    }

    @Test
    public void naoDeveRetornarAutorizadorParaUFNulaOuNaoEstadual() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFComAutorizador100.valueOfCodigoUF(null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.RFB));
        Assertions.assertThrows(IllegalArgumentException.class, () -> NFComAutorizador100.valueOfCodigoUF(DFUnidadeFederativa.EX));
    }
}
