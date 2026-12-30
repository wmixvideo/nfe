package com.fincatto.documentofiscal.nfe400.classes.evento.alczfmimportacao;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

public class NFDetEventoImportacaoALCZFMNaoConvertidaIsencaoTest {

    @Test
    public void naoDevePermitirQuantidadeOuUnidadeForaDoPadrao() {
        final NFDetGrupoControleEstoqueZFM controle = new NFDetGrupoControleEstoqueZFM();
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeZFM(new BigDecimal("100000000000")));
        Assertions.assertThrows(NumberFormatException.class, () -> controle.setQuantidadeZFM(new BigDecimal("1.00001")));
        Assertions.assertThrows(IllegalStateException.class, () -> controle.setUnidadeZFM("1234567"));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoControleEstoqueZFM controle = new NFDetGrupoControleEstoqueZFM();
        controle.setQuantidadeZFM(new BigDecimal("1"));
        controle.setUnidadeZFM("UN");
        final NFDetGrupoConsumoZFM grupo = new NFDetGrupoConsumoZFM();
        grupo.setNumeroItem(1);
        grupo.setValorIBS(new BigDecimal("1"));
        grupo.setValorCBS(new BigDecimal("2"));
        grupo.setGrupoControleEstoque(controle);

        final NFDetEventoImportacaoALCZFMNaoConvertidaIsencao detEvento = new NFDetEventoImportacaoALCZFMNaoConvertidaIsencao();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento("Importa\u00e7\u00e3o em ALC/ZFM n\u00e3o convertida em isen\u00e7\u00e3o");
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_EMITENTE);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposConsumo(Collections.singletonList(grupo));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>Importa\u00e7\u00e3o em ALC/ZFM n\u00e3o convertida em isen\u00e7\u00e3o</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>1</tpAutor><verAplic>app-1.0</verAplic><gConsumo nItem=\"1\"><vIBS>1.00</vIBS><vCBS>2.00</vCBS><gControleEstoque><qtde>1.0000</qtde><unidade>UN</unidade></gControleEstoque></gConsumo></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("112120", detEvento.toString());
    }
}
