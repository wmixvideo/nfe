package com.fincatto.documentofiscal.cte400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.cte400.classes.CTModalAquavTpNav;
import com.fincatto.documentofiscal.cte400.classes.CTTipoDirecao;
import com.fincatto.documentofiscal.cte400.classes.CTeModalDutoClassDuto;
import com.fincatto.documentofiscal.cte400.classes.CTeModalDutoTpContratacao;
import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;
import java.io.StringReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;

/**
 * Valida o XML dos modais contra os schemas específicos do pacote PL_CTe_400_NT2026.005 RTC SN 1.00.
 * O cte_v4.00.xsd não confere o conteúdo do infModal.
 */
public class CTeNotaInfoCTeNormalInfoModalXSDTest {

    private static final String PACOTE = "/schemas/PL_CTe_400_NT2026.005_RTC_SN_1.00/";

    @Test
    public void deveValidarTipoNavegacaoDoModalAquaviario() throws Exception {
        for (final CTModalAquavTpNav tpNav : CTModalAquavTpNav.values()) {
            final CTeNotaInfoCTeNormalInfoModalAquaviario aquaviario = getAquaviario();
            aquaviario.setTpNav(tpNav);

            valida(aquaviario, "cteModalAquaviario_v4.00.xsd");
            Assertions.assertEquals(tpNav, le(aquaviario).getTpNav());
        }
    }

    @Test
    public void deveGerarTipoNavegacaoDepoisDosConteineres() throws Exception {
        final CTeNotaInfoCTeNormalInfoModalAquaviarioConteiner conteiner = new CTeNotaInfoCTeNormalInfoModalAquaviarioConteiner();
        conteiner.setIdentificacao("MSCU1234567");
        final CTeNotaInfoCTeNormalInfoModalAquaviario aquaviario = getAquaviario();
        aquaviario.setContainer(Collections.singletonList(conteiner));
        aquaviario.setTpNav(CTModalAquavTpNav.CABOTAGEM);

        valida(aquaviario, "cteModalAquaviario_v4.00.xsd");
        Assertions.assertTrue(aquaviario.toString().endsWith("<detCont><nCont>MSCU1234567</nCont></detCont><tpNav>1</tpNav></aquav>"));
    }

    @Test
    public void naoDeveGerarTipoNavegacaoNulo() throws Exception {
        final CTeNotaInfoCTeNormalInfoModalAquaviario aquaviario = getAquaviario();

        valida(aquaviario, "cteModalAquaviario_v4.00.xsd");
        Assertions.assertFalse(aquaviario.toString().contains("tpNav"));
    }

    @Test
    public void deveValidarClassificacaoDoDuto() throws Exception {
        for (final CTeModalDutoClassDuto classDuto : CTeModalDutoClassDuto.values()) {
            final CTeNotaInfoCTeNormalInfoModalDutoviario dutoviario = getDutoviario();
            dutoviario.setClassDuto(classDuto);

            valida(dutoviario, "cteModalDutoviario_v4.00.xsd");
            Assertions.assertEquals(classDuto, le(dutoviario).getClassDuto());
        }
    }

    @Test
    public void deveValidarTipoContratacaoDoDuto() throws Exception {
        for (final CTeModalDutoTpContratacao tpContratacao : CTeModalDutoTpContratacao.values()) {
            final CTeNotaInfoCTeNormalInfoModalDutoviario dutoviario = getDutoviario();
            dutoviario.setTpContratacao(tpContratacao);

            valida(dutoviario, "cteModalDutoviario_v4.00.xsd");
            Assertions.assertEquals(tpContratacao, le(dutoviario).getTpContratacao());
        }
    }

    @Test
    public void naoDeveGerarCamposNulosDoDuto() throws Exception {
        final CTeNotaInfoCTeNormalInfoModalDutoviario dutoviario = getDutoviario();

        valida(dutoviario, "cteModalDutoviario_v4.00.xsd");
        Assertions.assertFalse(dutoviario.toString().contains("classDuto"));
        Assertions.assertFalse(dutoviario.toString().contains("tpContratacao"));
    }

    private static CTeNotaInfoCTeNormalInfoModalAquaviario getAquaviario() {
        final CTeNotaInfoCTeNormalInfoModalAquaviario aquaviario = new CTeNotaInfoCTeNormalInfoModalAquaviario();
        aquaviario.setValorPrestacao(new BigDecimal("1000.00"));
        aquaviario.setValorAdicionalFrete(new BigDecimal("80.00"));
        aquaviario.setIdentificacaoNavio("NAVIO TESTE");
        aquaviario.setDirecao(CTTipoDirecao.NORTE);
        aquaviario.setIrin("PPXX");
        return aquaviario;
    }

    private static CTeNotaInfoCTeNormalInfoModalDutoviario getDutoviario() {
        final CTeNotaInfoCTeNormalInfoModalDutoviario dutoviario = new CTeNotaInfoCTeNormalInfoModalDutoviario();
        dutoviario.setDataInicioServico(LocalDate.of(2026, 12, 1));
        dutoviario.setDataFimServico(LocalDate.of(2026, 12, 31));
        return dutoviario;
    }

    @SuppressWarnings("unchecked")
    private static <T extends DFBase> T le(final T modal) throws Exception {
        return (T) new DFPersister().read(modal.getClass(), modal.toString());
    }

    private static void valida(final DFBase modal, final String xsd) throws Exception {
        SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI)
                .newSchema(CTeNotaInfoCTeNormalInfoModalXSDTest.class.getResource(PACOTE + xsd))
                .newValidator()
                .validate(new StreamSource(new StringReader(modal.toString())));
    }
}
