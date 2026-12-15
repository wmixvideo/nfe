package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIS;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.math.BigDecimal;

public class NFNotaInfoItemImpostoISTest {

    @Test
    public void naoDevePermitirAdRemISComTamanhoInvalido() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1000")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1234.56")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setAdRemIS(new BigDecimal("1.12345")));
    }

    @Test
    public void naoDevePermitirPISComTamanhoInvalido() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        Assertions.assertThrows(NumberFormatException.class, () -> is.setPIS(new BigDecimal("1234.56")));
        Assertions.assertThrows(NumberFormatException.class, () -> is.setPIS(new BigDecimal("1.12345")));
    }

    @Test
    public void setPISEspecDeveManterCompatibilidadeComAdRemIS() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setPISEspec(new BigDecimal("1.5"));
        Assertions.assertEquals("1.50", is.getAdRemIS());
        Assertions.assertEquals("1.50", is.getPISEspec());
    }

    @Test
    public void naoDeveGerarCamposOpcionaisNulos() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setCstIS(NFNotaInfoImpostoTributacaoIS.TRIBUTACAO_INTEGRAL);
        is.setCClassTribIS("000001");
        Assertions.assertEquals("<NFNotaInfoItemImpostoIS><CSTIS>000</CSTIS><cClassTribIS>000001</cClassTribIS></NFNotaInfoItemImpostoIS>", is.toString());
    }

    @Test
    public void deveGerarXMLDeAcordoComOPadraoEstabelecido() {
        final String xmlEsperado = "<NFNotaInfoItemImpostoIS><CSTIS>000</CSTIS><cClassTribIS>000001</cClassTribIS><vBCIS>1000.00</vBCIS><pIS>10.00</pIS><adRemIS>2.50</adRemIS><uTrib>UN</uTrib><qTrib>3.0000</qTrib><vIS>107.50</vIS></NFNotaInfoItemImpostoIS>";
        Assertions.assertEquals(xmlEsperado, getISCompleto().toString());
    }

    @Test
    public void deveValidarNotaComImpostoSeletivoNoXSD() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        for (final NFNotaInfoItem item : nota.getInfo().getItens()) {
            item.getImposto().setIs(getISCompleto());
        }
        final String xml = nota.toString();
        Assertions.assertTrue(xml.contains("<adRemIS>2.50</adRemIS>"), xml);
        try {
            DFXMLValidador.validaNota400(xml);
            Assertions.fail("Esperava falha de validacao apenas pela ausencia da assinatura (Signature)");
        } catch (final SAXParseException e) {
            Assertions.assertTrue(e.getMessage().contains("Signature"), e.getMessage());
        }
    }

    private static NFNotaInfoItemImpostoIS getISCompleto() {
        final NFNotaInfoItemImpostoIS is = new NFNotaInfoItemImpostoIS();
        is.setCstIS(NFNotaInfoImpostoTributacaoIS.TRIBUTACAO_INTEGRAL);
        is.setCClassTribIS("000001");
        is.setVBCIS(new BigDecimal("1000"));
        is.setPIS(new BigDecimal("10"));
        is.setAdRemIS(new BigDecimal("2.5000"));
        is.setUTrib("UN");
        is.setQTrib(new BigDecimal("3"));
        is.setVIS(new BigDecimal("107.50"));
        return is;
    }
}
