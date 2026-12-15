package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoReceitaBrutaSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComDetalhamentoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsultaRetorno;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

/**
 * Os eventos de tributacao do Simples Nacional (412140/412141) sao gerados pela Administracao
 * Tributaria: o emissor so os recebe, dentro do {@code procEventoNFCom} da consulta da NFCom.
 */
public class NFComEventoTributacaoSimplesNacionalLeituraTest {

    @Test
    public void deveLerEventoDeTributacaoSimplesNacionalNoRetornoDaConsulta() throws Exception {
        final NFComNotaConsultaRetorno retorno = FabricaDeObjetosFakeNFCom.getNFComNotaConsultaRetorno();
        final NFComDetalhamentoEvento detalhe = retorno.getProtocoloEvento().get(0).getEvento().getInfoEvento().getDetalheEvento();
        detalhe.setEvento(FabricaDeObjetosFakeNFCom.getNFComEventoTributacaoSimplesNacional());
        retorno.getProtocoloEvento().get(0).getEvento().getInfoEvento().setCodigoEvento("412140");

        final NFComNotaConsultaRetorno lido = new DFPersister().read(NFComNotaConsultaRetorno.class, retorno.toString());
        final NFComEventoTributacaoSimplesNacional evento = lido.getProtocoloEvento().get(0).getEvento().getInfoEvento().getDetalheEvento().getTributacaoSimplesNacional();

        Assertions.assertEquals("3432600000012345", evento.getProtocoloAutorizacao());
        Assertions.assertEquals(NFComTipoReceitaBrutaSimplesNacional.RECEITA_BRUTA_INTERNA, evento.getTributacaoItens().get(0).getTipoReceitaBruta());
        Assertions.assertEquals(0, new BigDecimal("1000.00").compareTo(new BigDecimal(evento.getTotal().getValorTotalReceitaBruta())));
        Assertions.assertThrows(IllegalStateException.class, () -> lido.getProtocoloEvento().get(0).getEvento().getInfoEvento().getDetalheEvento().getCancelamento());
    }

    @Test
    public void deveLerEventoDeCancelamentoDaTributacaoSimplesNacional() throws Exception {
        final NFComDetalhamentoEvento detalhe = FabricaDeObjetosFakeNFCom.getNFComDetalhamentoEvento();
        detalhe.setEvento(FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional());
        final String xml = "<detEvento versaoEvento=\"1.00\">" + FabricaDeObjetosFakeNFCom.getNFComEventoCancelamentoTributacaoSimplesNacional().toString() + "</detEvento>";

        final NFComDetalhamentoEvento lido = new DFPersister().read(NFComDetalhamentoEvento.class, xml);

        Assertions.assertEquals("3432600000012348", lido.getCancelamentoTributacaoSimplesNacional().getProtocoloEventoTributacao());
    }
}
