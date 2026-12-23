package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.NFAutorizador400;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao.NFInfoEventoAceiteCreditoApuracao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSAceiteCreditoApuracaoTest {

    private static final String CHAVE = "42250199999999000191550010000001231000000010";

    @Test
    public void deveSerAutorizadoNaSVRS() {
        final NFeConfigFake config = new NFeConfigFake();
        final WSAceiteCreditoApuracao ws = new WSAceiteCreditoApuracao(config, null);
        Assertions.assertEquals(NFAutorizador400.SVRS.getRecepcaoEvento(config.getAmbiente()), ws.getUrlRecepcaoEvento(CHAVE));
    }

    @Test
    public void deveGerarEventoComDestinatarioComoAutorEDetEventoValidoNoXSD() throws Exception {
        final WSAceiteCreditoApuracao ws = new WSAceiteCreditoApuracao(new NFeConfigFake(), null);
        final NFInfoEventoAceiteCreditoApuracao infoEvento = ws
                .adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, 1, 1, "12345678909")
                .gerarDadosXml().getEvento().get(0).getInfoEvento();
        Assertions.assertEquals("211134", infoEvento.getCodigoEvento());
        Assertions.assertEquals("12345678909", infoEvento.getCpf());
        Assertions.assertNull(infoEvento.getCnpj());
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_DESTINADA, infoEvento.getDetalhesEvento().getTipoAutor());
        final String xmlEsperado = " Id=\"ID2111344225019999999900019155001000000123100000001001\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CPF>12345678909</CPF><chNFe>" + CHAVE + "</chNFe><dhEvento/><tpEvento>211134</tpEvento><nSeqEvento>1</nSeqEvento><verEvento>1.00</verEvento><detEvento versao=\"1.00\">";
        final String xmlGerado = infoEvento.toString().replaceFirst("<dhEvento>[^<]+</dhEvento>", "<dhEvento/>");
        Assertions.assertTrue(xmlGerado.contains(xmlEsperado), xmlGerado);
        Assertions.assertTrue(xmlGerado.contains("<verAplic>1.00</verAplic>"), xmlGerado);
        ValidadorDetEventoXSD.valida("211134", infoEvento.getDetalhesEvento().toString());
    }
}
