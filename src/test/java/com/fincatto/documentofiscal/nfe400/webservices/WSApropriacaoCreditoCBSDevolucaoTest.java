package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.NFAutorizador400;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFDetGrupoCreditoCBS;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFInfoEventoApropriacaoCreditoCBSDevolucao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class WSApropriacaoCreditoCBSDevolucaoTest {

    private static final String CHAVE = "42250199999999000191550010000001231000000010";

    @Test
    public void deveSerAutorizadoNoAmbienteNacional() {
        final NFeConfigFake config = new NFeConfigFake();
        final WSApropriacaoCreditoCBSDevolucao ws = new WSApropriacaoCreditoCBSDevolucao(config, null);
        final String urlAN = NFAutorizador400.AN.getRecepcaoEventoAN(config.getAmbiente());
        Assertions.assertEquals(urlAN, ws.getUrlRecepcaoEvento(CHAVE));
        Assertions.assertNotEquals(NFAutorizador400.SVRS.getRecepcaoEvento(config.getAmbiente()), urlAN);
    }

    @Test
    public void deveGerarEventoComOAutorInformadoEDetEventoValidoNoXSD() throws Exception {
        final WSApropriacaoCreditoCBSDevolucao ws = new WSApropriacaoCreditoCBSDevolucao(new NFeConfigFake(), null);
        final NFInfoEventoApropriacaoCreditoCBSDevolucao infoEvento = ws
                .adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, this.grupos(), 1, "12345678000195", NFEventoTipoAutor.EMPRESA_DESTINADA)
                .gerarDadosXml().getEvento().get(0).getInfoEvento();
        Assertions.assertEquals("211122", infoEvento.getCodigoEvento());
        Assertions.assertEquals(DFUnidadeFederativa.RFB, infoEvento.getOrgao());
        Assertions.assertTrue(infoEvento.toString().contains("<cOrgao>91</cOrgao>"));
        Assertions.assertEquals(DFUnidadeFederativa.SC, infoEvento.getDetalhesEvento().getUfAutorEvento());
        Assertions.assertEquals("12345678000195", infoEvento.getCnpj());
        Assertions.assertNull(infoEvento.getCpf());
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_DESTINADA, infoEvento.getDetalhesEvento().getTipoAutor());
        final String xmlEsperado = " Id=\"ID2111224225019999999900019155001000000123100000001001\"><cOrgao>91</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFe>" + CHAVE + "</chNFe><dhEvento/><tpEvento>211122</tpEvento><nSeqEvento>1</nSeqEvento><verEvento>1.00</verEvento><detEvento versao=\"1.00\">";
        final String xmlGerado = infoEvento.toString().replaceFirst("<dhEvento>[^<]+</dhEvento>", "<dhEvento/>");
        Assertions.assertTrue(xmlGerado.contains(xmlEsperado), xmlGerado);
        Assertions.assertTrue(xmlGerado.contains("<verAplic>1.00</verAplic>"), xmlGerado);
        ValidadorDetEventoXSD.valida("211122", infoEvento.getDetalhesEvento().toString());
    }

    @Test
    public void naoDevePermitirAutorDiferenteDeEmitenteOuDestinatario() {
        final WSApropriacaoCreditoCBSDevolucao ws = new WSApropriacaoCreditoCBSDevolucao(new NFeConfigFake(), null);
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> ws.adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, this.grupos(), 1, "12345678000195", NFEventoTipoAutor.EMPRESA_SUCESSORA));
    }

    private List<NFDetGrupoCreditoCBS> grupos() {
        final NFDetGrupoCreditoCBS grupo = new NFDetGrupoCreditoCBS();
        grupo.setNumeroItem(1);
        grupo.setValorCreditoCBS(new BigDecimal("10.00"));
        return Collections.singletonList(grupo);
    }
}
