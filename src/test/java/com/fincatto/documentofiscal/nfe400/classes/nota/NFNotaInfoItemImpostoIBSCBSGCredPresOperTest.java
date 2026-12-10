package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

/**
 * NT 2025.002 v1.60 - xDecPag (UB122a) no gCredPresOper.
 */
public class NFNotaInfoItemImpostoIBSCBSGCredPresOperTest {

    private static final String GRUPOS = "<gIBSCredPres><pCredPres>1.00</pCredPres><vCredPres>10.00</vCredPres></gIBSCredPres>"
            + "<gCBSCredPres><pCredPres>2.00</pCredPres><vCredPres>20.00</vCredPres></gCBSCredPres>";

    private static NFNotaInfoItemImpostoIBSCBSGCredPresOper credPresOper() {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credPresOper = new NFNotaInfoItemImpostoIBSCBSGCredPresOper();
        credPresOper.setValorBaseCalculoCreditoPresumido(new BigDecimal("1000.00"));
        credPresOper.setClassificacaoCreditoPresumido("01");
        credPresOper.setGrupoIBSCreditoPresumido(grupo("1.00", "10.00"));
        credPresOper.setGrupoCBSCreditoPresumido(grupo("2.00", "20.00"));
        return credPresOper;
    }

    private static NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres grupo(final String percentual, final String valor) {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres grupo = new NFNotaInfoItemImpostoIBSCBSGCredPresOper.GCredPres();
        grupo.setPCredPres(new BigDecimal(percentual));
        grupo.setVCredPres(new BigDecimal(valor));
        return grupo;
    }

    @Test
    public void deveGerarXDecPagAposCCredPres() {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credPresOper = credPresOper();
        credPresOper.setDeclaracaoPagamento(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_SEM_ACENTUACAO);
        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBSGCredPresOper><vBCCredPres>1000.00</vBCCredPres><cCredPres>01</cCredPres>"
                + "<xDecPag>" + NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_SEM_ACENTUACAO + "</xDecPag>"
                + GRUPOS + "</NFNotaInfoItemImpostoIBSCBSGCredPresOper>", credPresOper.toString());
    }

    @Test
    public void naoDeveGerarXDecPagQuandoNulo() {
        Assertions.assertEquals("<NFNotaInfoItemImpostoIBSCBSGCredPresOper><vBCCredPres>1000.00</vBCCredPres><cCredPres>01</cCredPres>"
                + GRUPOS + "</NFNotaInfoItemImpostoIBSCBSGCredPresOper>", credPresOper().toString());
    }

    @Test
    public void deveAceitarAsDuasDeclaracoesDoXSD() {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper credPresOper = credPresOper();
        credPresOper.setDeclaracaoPagamento(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO);
        Assertions.assertEquals(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO, credPresOper.getDeclaracaoPagamento());
        credPresOper.setDeclaracaoPagamento(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_SEM_ACENTUACAO);
        Assertions.assertEquals(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO_SEM_ACENTUACAO, credPresOper.getDeclaracaoPagamento());
        credPresOper.setDeclaracaoPagamento(null);
        Assertions.assertNull(credPresOper.getDeclaracaoPagamento());
    }

    @Test
    public void deveRejeitarDeclaracaoForaDoXSD() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> credPresOper().setDeclaracaoPagamento("Declaro qualquer coisa"));
    }

    @Test
    public void deveLerXDecPag() throws Exception {
        final NFNotaInfoItemImpostoIBSCBSGCredPresOper lido = new DFPersister().read(NFNotaInfoItemImpostoIBSCBSGCredPresOper.class,
                "<gCredPresOper><vBCCredPres>1000.00</vBCCredPres><cCredPres>01</cCredPres><xDecPag>"
                        + NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO + "</xDecPag>" + GRUPOS + "</gCredPresOper>");
        Assertions.assertEquals(NFNotaInfoItemImpostoIBSCBSGCredPresOper.DECLARACAO_PAGAMENTO, lido.getDeclaracaoPagamento());
    }
}
