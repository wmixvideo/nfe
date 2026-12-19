package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocredito;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoSolicitacaoApropriacaoCreditoPresumidoTest {

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoImpostoCreditoPresumido ibs = new NFDetGrupoImpostoCreditoPresumido();
        ibs.setPercentual(new BigDecimal("1"));
        ibs.setValor(new BigDecimal("1"));
        final NFDetGrupoImpostoCreditoPresumido cbs = new NFDetGrupoImpostoCreditoPresumido();
        cbs.setPercentual(new BigDecimal("2"));
        cbs.setValor(new BigDecimal("2"));
        final NFDetGrupoCreditoPresumido grupo = new NFDetGrupoCreditoPresumido();
        grupo.setNumeroItem(1);
        grupo.setValorBaseCalculo(new BigDecimal("100"));
        grupo.setCodigoClassicacaoCreditoPresumido("01");
        grupo.setGrupoIbsCreditoPresumido(ibs);
        grupo.setGrupoCbsCreditoPresumido(cbs);

        final NFDetEventoSolicitacaoApropriacaoCreditoPresumido detEvento = new NFDetEventoSolicitacaoApropriacaoCreditoPresumido();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de cr\u00e9dito presumido");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposCreditoPresumido(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de cr\u00e9dito presumido</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic><gCredPresOper nItem=\"1\"><vBCCredPres>100.00</vBCCredPres><cCredPres>01</cCredPres><gIBSCredPres><pCredPres>1.00</pCredPres><vCredPres>1.00</vCredPres></gIBSCredPres><gCBSCredPres><pCredPres>2.00</pCredPres><vCredPres>2.00</vCredPres></gCBSCredPres></gCredPresOper></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211110", detEvento.toString());
    }
}
