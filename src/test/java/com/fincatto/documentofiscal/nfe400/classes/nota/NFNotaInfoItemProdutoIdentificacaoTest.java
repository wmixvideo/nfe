package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.classes.NFTipoIdentificacaoProduto;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NFNotaInfoItemProdutoIdentificacaoTest {

    @Test
    public void naoDevePermitirCodigoForaDoTamanho() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigo("1"));
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigo("123456789012345678901234567890123456789012345678901"));
        identificacao.setCodigo("12");
        identificacao.setCodigo("12345678901234567890123456789012345678901234567890");
    }

    @Test
    public void naoDevePermitirIndicadorAutomotorInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemProdutoIdentificacao().setIndicadorAutomotor("2"));
    }

    @Test
    public void naoDeveGerarCamposOpcionaisNulos() {
        Assertions.assertEquals("<NFNotaInfoItemProdutoIdentificacao/>", new NFNotaInfoItemProdutoIdentificacao().toString());
    }

    @Test
    public void deveGerarXMLNaOrdemDoXSD() {
        Assertions.assertEquals("<NFNotaInfoItemProdutoIdentificacao><tpIdentProd>01</tpIdentProd><cIdentProd>ABC1234567</cIdentProd><indAutomotor>1</indAutomotor></NFNotaInfoItemProdutoIdentificacao>", getIdentificacao().toString());
    }

    @Test
    public void naoDevePermitirMaisDe500Codigos() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        final List<String> acimaDoLimite = Collections.nCopies(501, "ABC1234567");
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigos(acimaDoLimite));
        identificacao.setCodigos(Collections.nCopies(500, "ABC1234567"));
        Assertions.assertEquals(500, identificacao.getCodigos().size());
    }

    @Test
    public void naoDevePermitirCodigoForaDoTamanhoNaLista() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        final List<String> comCodigoCurto = Arrays.asList("ABC1234567", "1");
        final List<String> comCodigoLongo = Arrays.asList("ABC1234567", "123456789012345678901234567890123456789012345678901");
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigos(comCodigoCurto));
        Assertions.assertThrows(IllegalStateException.class, () -> identificacao.setCodigos(comCodigoLongo));
    }

    @Test
    public void deveGerarELerVariosCodigosNaOrdemDoXSD() throws Exception {
        final NFNotaInfoItemProdutoIdentificacao identificacao = getIdentificacao();
        identificacao.setCodigos(Arrays.asList("ABC1234567", "DEF1234567"));
        final String xml = "<NFNotaInfoItemProdutoIdentificacao><tpIdentProd>01</tpIdentProd><cIdentProd>ABC1234567</cIdentProd><cIdentProd>DEF1234567</cIdentProd><indAutomotor>1</indAutomotor></NFNotaInfoItemProdutoIdentificacao>";
        Assertions.assertEquals(xml, identificacao.toString());
        Assertions.assertEquals(Arrays.asList("ABC1234567", "DEF1234567"), new DFPersister().read(NFNotaInfoItemProdutoIdentificacao.class, xml).getCodigos());
    }

    @Test
    public void deveManterCompatibilidadeDoSetterDeCodigoUnico() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        Assertions.assertNull(identificacao.getCodigo());
        identificacao.setCodigo("ABC1234567");
        Assertions.assertEquals("ABC1234567", identificacao.getCodigo());
        Assertions.assertEquals(Collections.singletonList("ABC1234567"), identificacao.getCodigos());
        identificacao.setCodigo(null);
        Assertions.assertNull(identificacao.getCodigos());
    }

    static NFNotaInfoItemProdutoIdentificacao getIdentificacao() {
        final NFNotaInfoItemProdutoIdentificacao identificacao = new NFNotaInfoItemProdutoIdentificacao();
        identificacao.setTipo(NFTipoIdentificacaoProduto.RENAVAM);
        identificacao.setCodigo("ABC1234567");
        identificacao.setIndicadorAutomotor("1");
        return identificacao;
    }
}
