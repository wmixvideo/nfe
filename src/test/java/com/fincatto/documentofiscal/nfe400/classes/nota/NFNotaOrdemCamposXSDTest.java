package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.nfe400.FabricaDeObjetosFake;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoItemModalidadeBCICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoItemModalidadeBCICMSST;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaMotivoDesoneracaoICMS;
import com.fincatto.documentofiscal.nfe400.classes.NFOrigem;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoDeducaoIcms;
import com.fincatto.documentofiscal.validadores.DFXMLValidador;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXParseException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;

/**
 * Campos opcionais cuja ordem no XML precisa seguir o leiauteNFe_v4.00.xsd.
 */
public class NFNotaOrdemCamposXSDTest {

    @Test
    public void deveGerarDeducoesDaCanaDepoisDasQuantidadesTotais() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        final NFNotaInfoCana cana = FabricaDeObjetosFake.getNFNotaInfoCana();
        cana.setDeducoes(Collections.singletonList(FabricaDeObjetosFake.getNFNotaInfoCanaDeducao()));
        nota.getInfo().setCana(cana);
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveGerarDataPrevistaDeEntregaDepoisDaDataDeSaida() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getIdentificacao().setDataPrevistaEntrega(LocalDate.of(2026, 12, 30));
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveGerarClassificacaoIbsZfmDepoisDoBeneficioFiscal() throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getItens().get(0).getProduto().setClassificacaoSubapuracaoIbsZfm("1");
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    @Test
    public void deveGerarIndicadorDeDeducaoAntesDaDesoneracaoSTNoICMS70() throws Exception {
        final NFNotaInfoItemImpostoICMS70 icms70 = new NFNotaInfoItemImpostoICMS70();
        icms70.setOrigem(NFOrigem.NACIONAL);
        icms70.setSituacaoTributaria(NFNotaInfoImpostoTributacaoICMS.CST_70);
        icms70.setModalidadeBCICMS(NFNotaInfoItemModalidadeBCICMS.VALOR_OPERACAO);
        icms70.setPercentualReducaoBC(new BigDecimal("10"));
        icms70.setValorBC(new BigDecimal("90"));
        icms70.setPercentualAliquota(new BigDecimal("18"));
        icms70.setValorTributo(new BigDecimal("16.20"));
        icms70.setModalidadeBCICMSST(NFNotaInfoItemModalidadeBCICMSST.MARGEM_VALOR_AGREGADO);
        icms70.setPercentualMargemValorAdicionadoICMSST(new BigDecimal("20"));
        icms70.setValorBCST(new BigDecimal("120"));
        icms70.setPercentualAliquotaImpostoICMSST(new BigDecimal("18"));
        icms70.setValorICMSST(new BigDecimal("5.40"));
        icms70.setValorICMSDesoneracao(new BigDecimal("1.80"));
        icms70.setDesoneracao(NFNotaMotivoDesoneracaoICMS.OUTROS);
        icms70.setIndicaDeduzDesoneracao(NFTipoDeducaoIcms.DEDUZ_VALOR_ITEM);
        icms70.setValorICMSSTDesonerado(new BigDecimal("0.50"));
        icms70.setMotivoDesoneracaoICMSST(NFNotaMotivoDesoneracaoICMS.OUTROS);
        final NFNotaInfoItemImpostoICMS icms = new NFNotaInfoItemImpostoICMS();
        icms.setIcms70(icms70);
        validaICMS(icms);
    }

    @Test
    public void deveGerarIndicadorDeDeducaoAntesDaDesoneracaoSTNoICMS90() throws Exception {
        final NFNotaInfoItemImpostoICMS90 icms90 = new NFNotaInfoItemImpostoICMS90();
        icms90.setOrigem(NFOrigem.NACIONAL);
        icms90.setSituacaoTributaria(NFNotaInfoImpostoTributacaoICMS.CST_90);
        icms90.setModalidadeBCICMS(NFNotaInfoItemModalidadeBCICMS.VALOR_OPERACAO);
        icms90.setValorBC(new BigDecimal("90"));
        icms90.setPercentualAliquota(new BigDecimal("18"));
        icms90.setValorTributo(new BigDecimal("16.20"));
        icms90.setModalidadeBCICMSST(NFNotaInfoItemModalidadeBCICMSST.MARGEM_VALOR_AGREGADO);
        icms90.setPercentualMargemValorAdicionadoICMSST(new BigDecimal("20"));
        icms90.setValorBCST(new BigDecimal("120"));
        icms90.setPercentualAliquotaImpostoICMSST(new BigDecimal("18"));
        icms90.setValorICMSST(new BigDecimal("5.40"));
        icms90.setValorICMSDesoneracao(new BigDecimal("1.80"));
        icms90.setDesoneracao(NFNotaMotivoDesoneracaoICMS.OUTROS);
        icms90.setIndicaDeduzDesoneracao(NFTipoDeducaoIcms.DEDUZ_VALOR_ITEM);
        icms90.setValorICMSSTDesonerado(new BigDecimal("0.50"));
        icms90.setMotivoDesoneracaoICMSST(NFNotaMotivoDesoneracaoICMS.OUTROS);
        final NFNotaInfoItemImpostoICMS icms = new NFNotaInfoItemImpostoICMS();
        icms.setIcms90(icms90);
        validaICMS(icms);
    }

    private static void validaICMS(final NFNotaInfoItemImpostoICMS icms) throws Exception {
        final NFNota nota = FabricaDeObjetosFake.getNFNota();
        nota.getInfo().getItens().get(0).getImposto().setIcms(icms);
        validaApenasAusenciaDeAssinatura(nota.toString());
    }

    /**
     * Sem certificado, o unico erro esperado e a ausencia da Signature.
     */
    private static void validaApenasAusenciaDeAssinatura(final String xml) {
        final SAXParseException erro = Assertions.assertThrows(SAXParseException.class, () -> DFXMLValidador.validaNota400(xml));
        Assertions.assertTrue(erro.getMessage().contains("Signature"), erro.getMessage());
    }
}
