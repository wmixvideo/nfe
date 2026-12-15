package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComNotaConsultaRetornoTest {

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsultaRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoAplicacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsultaRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
            objeto.setVersaoAplicacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirStatusNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsultaRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
            objeto.setStatus(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMotivoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsultaRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
            objeto.setMotivo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComNotaConsultaRetorno objeto = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
            objeto.setCodigoUF(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<retConsSitNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo><cUF>42</cUF><protNFCom versao=\"1.00\"><infProt><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhRecbto>2026-05-10T10:30:05-03:00</dhRecbto><nProt>3432600000012345</nProt><digVal>aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==</digVal><cStat>100</cStat><xMotivo>Autorizado o uso da NFCom</xMotivo></infProt></protNFCom><procEventoNFCom versao=\"1.00\" ipTransmissor=\"200.198.1.1\" nPortaCon=\"443\" dhConexao=\"2026-05-10T10:30:05-03:00\"><eventoNFCom versao=\"1.00\"><infEvento Id=\"ID11011142260512345678000195620010000001231000000016001\"><cOrgao>42</cOrgao><tpAmb>2</tpAmb><CNPJ>12345678000195</CNPJ><chNFCom>42260512345678000195620010000001231000000016</chNFCom><dhEvento>2026-05-10T10:30:05-03:00</dhEvento><tpEvento>110111</tpEvento><nSeqEvento>1</nSeqEvento><detEvento versaoEvento=\"1.00\"><evCancNFCom><descEvento>Cancelamento</descEvento><nProt>3432600000012345</nProt><xJust>Erro na emissao da fatura</xJust></evCancNFCom></detEvento></infEvento></eventoNFCom><retEventoNFCom versao=\"1.00\"><infEvento Id=\"ID3432600000012346\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cOrgao>42</cOrgao><cStat>135</cStat><xMotivo>Evento registrado e vinculado a NFCom</xMotivo><chNFCom>42260512345678000195620010000001231000000016</chNFCom><tpEvento>110111</tpEvento><xEvento>Cancelamento</xEvento><nSeqEvento>1</nSeqEvento><dhRegEvento>2026-05-10T10:30:05-03:00</dhRegEvento><nProt>3432600000012346</nProt></infEvento></retEventoNFCom></procEventoNFCom></retConsSitNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComNotaConsultaRetorno.class, xml).toString());
    }
}
