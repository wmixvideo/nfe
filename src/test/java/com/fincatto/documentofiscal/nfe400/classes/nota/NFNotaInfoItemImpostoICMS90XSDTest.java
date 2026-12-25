package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoItemModalidadeBCICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaMotivoDesoneracaoICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFOrigem;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoDeducaoIcms;
import com.fincatto.documentofiscal.utils.DFPersister;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.math.BigDecimal;

/**
 * Grupo ICMS90 validado contra o leiauteNFe_v4.00.xsd.
 */
class NFNotaInfoItemImpostoICMS90XSDTest {

    private static final String GRUPO = "<orig>0</orig><CST>90</CST><modBC>3</modBC><vBC>90.00</vBC><pRedBC>10.00</pRedBC><cBenefRBC>SC123456</cBenefRBC>"
            + "<pICMS>18.00</pICMS><vICMSOp>16.20</vICMSOp><pDif>50.00</pDif><vICMSDif>8.10</vICMSDif><vICMS>8.10</vICMS>"
            + "<vBCFCP>90.00</vBCFCP><pFCP>2.00</pFCP><vFCP>1.80</vFCP><pFCPDif>50.00</pFCPDif><vFCPDif>0.90</vFCPDif><vFCPEfet>0.90</vFCPEfet>"
            + "<vICMSDeson>1.80</vICMSDeson><motDesICMS>9</motDesICMS><indDeduzDeson>1</indDeduzDeson><vICMSSTDeson>0.50</vICMSSTDeson><motDesICMSST>9</motDesICMSST>";

    @Test
    void deveGerarTodosOsCamposNaOrdemDoXSD() {
        final String xml = getICMS90().toString();
        Assertions.assertTrue(xml.contains(GRUPO), xml);
    }

    /**
     * Sem certificado, o unico erro esperado e a ausencia da Signature.
     */
    @Test
    void deveValidarContraXSD() {
        final NFNotaInfoItemImpostoICMS icms = new NFNotaInfoItemImpostoICMS();
        icms.setIcms90(getICMS90());
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getItens().get(0).getImposto().setIcms(icms);
        final String xml = nota.toString();
        final SAXParseException erro = Assertions.assertThrows(SAXParseException.class, () -> DFXMLValidador.validaNota400(xml));
        Assertions.assertTrue(erro.getMessage().contains("Signature"), erro.getMessage());
    }

    @Test
    void deveLerCamposDeDiferimento() throws Exception {
        final NFNotaInfoItemImpostoICMS90 lido = new DFPersister().read(NFNotaInfoItemImpostoICMS90.class, getICMS90().toString());
        Assertions.assertEquals("SC123456", lido.getCodigoBeneficioFiscalRBC());
        Assertions.assertEquals("16.20", lido.getValorICMSOperacao());
        Assertions.assertEquals("50.00", lido.getPercentualDiferimento());
        Assertions.assertEquals("8.10", lido.getValorICMSDiferimento());
        Assertions.assertEquals("50.00", lido.getPercentualDiferimentoFundoCombatePobreza());
        Assertions.assertEquals("0.90", lido.getValorDiferimentoFundoCombatePobreza());
        Assertions.assertEquals("0.90", lido.getValorEfetivoFundoCombatePobreza());
    }

    @Test
    void naoDeveGerarCamposOpcionaisNulos() {
        final NFNotaInfoItemImpostoICMS90 icms90 = new NFNotaInfoItemImpostoICMS90();
        icms90.setOrigem(NFOrigem.NACIONAL);
        icms90.setSituacaoTributaria(NFNotaInfoImpostoTributacaoICMS.CST_90);
        Assertions.assertTrue(icms90.toString().contains("<orig>0</orig><CST>90</CST></"), icms90.toString());
    }

    @Test
    void naoDevePermitirValoresForaDoTamanho() {
        final NFNotaInfoItemImpostoICMS90 icms90 = new NFNotaInfoItemImpostoICMS90();
        final BigDecimal valor = new BigDecimal("10000000000000");
        final BigDecimal percentual = new BigDecimal("1000");
        Assertions.assertThrows(IllegalStateException.class, () -> icms90.setCodigoBeneficioFiscalRBC("SC123456789"));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setValorICMSOperacao(valor));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setPercentualDiferimento(percentual));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setValorICMSDiferimento(valor));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setPercentualDiferimentoFundoCombatePobreza(percentual));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setValorDiferimentoFundoCombatePobreza(valor));
        Assertions.assertThrows(NumberFormatException.class, () -> icms90.setValorEfetivoFundoCombatePobreza(valor));
    }

    private static NFNotaInfoItemImpostoICMS90 getICMS90() {
        final NFNotaInfoItemImpostoICMS90 icms90 = new NFNotaInfoItemImpostoICMS90();
        icms90.setOrigem(NFOrigem.NACIONAL);
        icms90.setSituacaoTributaria(NFNotaInfoImpostoTributacaoICMS.CST_90);
        icms90.setModalidadeBCICMS(NFNotaInfoItemModalidadeBCICMS.VALOR_OPERACAO);
        icms90.setValorBC(new BigDecimal("90"));
        icms90.setPercentualReducaoBC(new BigDecimal("10"));
        icms90.setCodigoBeneficioFiscalRBC("SC123456");
        icms90.setPercentualAliquota(new BigDecimal("18"));
        icms90.setValorICMSOperacao(new BigDecimal("16.20"));
        icms90.setPercentualDiferimento(new BigDecimal("50"));
        icms90.setValorICMSDiferimento(new BigDecimal("8.10"));
        icms90.setValorTributo(new BigDecimal("8.10"));
        icms90.setValorBCFundoCombatePobreza(new BigDecimal("90"));
        icms90.setPercentualFundoCombatePobreza(new BigDecimal("2"));
        icms90.setValorFundoCombatePobreza(new BigDecimal("1.80"));
        icms90.setPercentualDiferimentoFundoCombatePobreza(new BigDecimal("50"));
        icms90.setValorDiferimentoFundoCombatePobreza(new BigDecimal("0.90"));
        icms90.setValorEfetivoFundoCombatePobreza(new BigDecimal("0.90"));
        icms90.setValorICMSDesoneracao(new BigDecimal("1.80"));
        icms90.setDesoneracao(NFNotaMotivoDesoneracaoICMS.OUTROS);
        icms90.setIndicaDeduzDesoneracao(NFTipoDeducaoIcms.DEDUZ_VALOR_ITEM);
        icms90.setValorICMSSTDesonerado(new BigDecimal("0.50"));
        icms90.setMotivoDesoneracaoICMSST(NFNotaMotivoDesoneracaoICMS.OUTROS);
        return icms90;
    }
}
