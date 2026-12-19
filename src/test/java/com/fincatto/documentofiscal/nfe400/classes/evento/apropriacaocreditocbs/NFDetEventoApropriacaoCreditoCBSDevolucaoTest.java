package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NFDetEventoApropriacaoCreditoCBSDevolucaoTest {

    private static final String DESCRICAO = "Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito de CBS relativo a bens recebidos em devolu\u00e7\u00e3o de vendas anteriores a janeiro/2027";

    @Test
    public void deveAceitarDescricaoDoEventoCom119Caracteres() {
        Assertions.assertEquals(119, DESCRICAO.length());
        final NFDetEventoApropriacaoCreditoCBSDevolucao detEvento = new NFDetEventoApropriacaoCreditoCBSDevolucao();
        detEvento.setDescricaoEvento(DESCRICAO);
        Assertions.assertThrows(IllegalStateException.class, () -> detEvento.setDescricaoEvento(DESCRICAO + "X"));
    }

    @Test
    public void deveExigirEntreUmE990GruposDeCredito() {
        final NFDetEventoApropriacaoCreditoCBSDevolucao detEvento = new NFDetEventoApropriacaoCreditoCBSDevolucao();
        Assertions.assertThrows(IllegalStateException.class, () -> detEvento.setGruposCreditoCBS(Collections.emptyList()));
        final List<NFDetGrupoCreditoCBS> grupos = new ArrayList<>(Collections.nCopies(991, new NFDetGrupoCreditoCBS()));
        Assertions.assertThrows(IllegalStateException.class, () -> detEvento.setGruposCreditoCBS(grupos));
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFDetGrupoCreditoCBS grupo1 = new NFDetGrupoCreditoCBS();
        grupo1.setNumeroItem(1);
        grupo1.setValorCreditoCBS(new BigDecimal("150.00"));
        final NFDetGrupoCreditoCBS grupo2 = new NFDetGrupoCreditoCBS();
        grupo2.setNumeroItem(2);
        grupo2.setValorCreditoCBS(new BigDecimal("7.35"));

        final NFDetEventoApropriacaoCreditoCBSDevolucao detEvento = new NFDetEventoApropriacaoCreditoCBSDevolucao();
        detEvento.setVersao(new BigDecimal("1.00"));
        detEvento.setDescricaoEvento(DESCRICAO);
        detEvento.setUfAutorEvento(DFUnidadeFederativa.SC);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo("app-1.0");
        detEvento.setGruposCreditoCBS(Arrays.asList(grupo1, grupo2));

        final String xmlEsperado = "<detEvento versao=\"1.00\"><descEvento>" + DESCRICAO + "</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>2</tpAutor><verAplic>app-1.0</verAplic>"
                + "<gCreditoCBS nItem=\"1\"><vCredCBS>150.00</vCredCBS></gCreditoCBS><gCreditoCBS nItem=\"2\"><vCredCBS>7.35</vCredCBS></gCreditoCBS></detEvento>";
        Assertions.assertEquals(xmlEsperado, detEvento.toString());
        ValidadorDetEventoXSD.valida("211122", detEvento.toString());
    }
}
