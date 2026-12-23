package com.fincatto.documentofiscal.nfe400.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.NFeConfigFake;
import com.fincatto.documentofiscal.nfe400.classes.NFAutorizador400;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao.NFInfoEventoTransferenciaCreditoSucessao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WSTransferenciaCreditoSucessaoTest {

    private static final String CHAVE = "42250199999999000191550010000001231000000010";

    @Test
    public void deveSerAutorizadoNaSVRS() {
        final NFeConfigFake config = new NFeConfigFake();
        final String urlSVRS = NFAutorizador400.SVRS.getRecepcaoEvento(config.getAmbiente());
        Assertions.assertEquals(urlSVRS, new WSTransferenciaCreditoSucessao(config, null, false).getUrlRecepcaoEvento(CHAVE));
        Assertions.assertEquals(urlSVRS, new WSTransferenciaCreditoSucessao(config, null, true).getUrlRecepcaoEvento(CHAVE));
    }

    @Test
    public void deveGerarEventoDeIBSComSucessoraComoAutorEValidoNoXSD() throws Exception {
        final NFInfoEventoTransferenciaCreditoSucessao infoEvento = this.geraInfoEvento(false);
        Assertions.assertEquals("212110", infoEvento.getCodigoEvento());
        Assertions.assertEquals("ID2121104225019999999900019155001000000123100000001001", infoEvento.getId());
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_SUCESSORA, infoEvento.getDetalhesEvento().getTipoAutor());
        final String xmlEsperado = " Id=\"ID2121104225019999999900019155001000000123100000001001\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFe>" + CHAVE + "</chNFe><dhEvento/><tpEvento>212110</tpEvento><nSeqEvento>1</nSeqEvento><verEvento>1.00</verEvento><detEvento versao=\"1.00\">";
        final String xmlGerado = infoEvento.toString().replaceFirst("<dhEvento>[^<]+</dhEvento>", "<dhEvento/>");
        Assertions.assertTrue(xmlGerado.contains(xmlEsperado), xmlGerado);
        Assertions.assertTrue(xmlGerado.contains("<verAplic>1.00</verAplic>"), xmlGerado);
        ValidadorDetEventoXSD.valida("212110", infoEvento.getDetalhesEvento().toString());
    }

    @Test
    public void deveGerarEventoDeCBSComSucessoraComoAutorEValidoNoXSD() throws Exception {
        final NFInfoEventoTransferenciaCreditoSucessao infoEvento = this.geraInfoEvento(true);
        Assertions.assertEquals("212120", infoEvento.getCodigoEvento());
        Assertions.assertEquals(NFEventoTipoAutor.EMPRESA_SUCESSORA, infoEvento.getDetalhesEvento().getTipoAutor());
        ValidadorDetEventoXSD.valida("212120", infoEvento.getDetalhesEvento().toString());
    }

    private NFInfoEventoTransferenciaCreditoSucessao geraInfoEvento(final boolean cbs) {
        return new WSTransferenciaCreditoSucessao(new NFeConfigFake(), null, cbs)
                .adicionarDadosEvento(CHAVE, DFUnidadeFederativa.SC, 1, 1, "12345678000195")
                .gerarDadosXml().getEvento().get(0).getInfoEvento();
    }
}
