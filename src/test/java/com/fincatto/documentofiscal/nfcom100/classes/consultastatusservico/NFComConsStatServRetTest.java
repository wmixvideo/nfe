package com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComConsStatServRetTest {

    @Test
    public void naoDevePermitirAmbienteNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setAmbiente(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirVersaoAplicacaoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setVersaoAplicacao(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirStatusNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setStatus(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirMotivoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setMotivo(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirCodigoUFNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setCodigoUF(null);
            objeto.toString();
        });
    }

    @Test
    public void naoDevePermitirDataRecebimentoNulo() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            final NFComConsStatServRet objeto = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet();
            objeto.setDataRecebimento(null);
            objeto.toString();
        });
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<retConsStatServNFCom versao=\"1.00\" xmlns=\"http://www.portalfiscal.inf.br/nfcom\"><tpAmb>2</tpAmb><verAplic>RS20260510103000</verAplic><cStat>107</cStat><xMotivo>Servico em Operacao</xMotivo><cUF>42</cUF><dhRecbto>2026-05-10T10:30:05-03:00</dhRecbto><tMed>1</tMed><dhRetorno>2026-05-10T10:30:05-03:00</dhRetorno><xObs>Observacao</xObs></retConsStatServNFCom>";
        Assertions.assertEquals(xmlEsperado, FabricaDeObjetosFakeNFCom.getNFComConsStatServRet().toString());
    }

    @Test
    public void deveLerXMLDeRetornoDoAutorizador() throws Exception {
        final String xml = FabricaDeObjetosFakeNFCom.getNFComConsStatServRet().toString();
        Assertions.assertEquals(xml, new DFPersister().read(NFComConsStatServRet.class, xml).toString());
    }
}
