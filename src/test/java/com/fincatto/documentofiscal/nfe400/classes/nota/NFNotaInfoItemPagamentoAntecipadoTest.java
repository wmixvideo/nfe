package com.fincatto.documentofiscal.nfe400.classes.nota;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NFNotaInfoItemPagamentoAntecipadoTest {

    static final String CHAVE = "42150512345678901234550010000000011000000015";
    static final String CHAVE_CNPJ_ALFANUMERICO = "421505AB345678CD0123550010000000011000000015";

    @Test
    public void naoDevePermitirChaveComTamanhoInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe("4215051234567890123455001000000001100000001"));
    }

    @Test
    public void deveAceitarChaveComCNPJAlfanumerico() {
        Assertions.assertEquals(CHAVE_CNPJ_ALFANUMERICO, new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe(CHAVE_CNPJ_ALFANUMERICO).getChaveAcesso());
    }

    @Test
    public void naoDevePermitirListaVaziaOuAcimaDe99() {
        final NFNotaInfoItemPagamentoAntecipado pagamento = new NFNotaInfoItemPagamentoAntecipado();
        Assertions.assertThrows(IllegalStateException.class, () -> pagamento.setReferencias(Collections.emptyList()));
        final List<NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe> referencias = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            referencias.add(new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe(CHAVE));
        }
        Assertions.assertThrows(IllegalStateException.class, () -> pagamento.setReferencias(referencias));
    }

    @Test
    public void deveGerarXMLEsperado() {
        Assertions.assertEquals("<NFNotaInfoItemPagamentoAntecipado><gRefNFe><refNFe>" + CHAVE + "</refNFe></gRefNFe><gRefNFe><refNFe>" + CHAVE + "</refNFe></gRefNFe></NFNotaInfoItemPagamentoAntecipado>", getPagamentoAntecipado().toString());
    }

    static NFNotaInfoItemPagamentoAntecipado getPagamentoAntecipado() {
        final NFNotaInfoItemPagamentoAntecipado pagamento = new NFNotaInfoItemPagamentoAntecipado();
        final List<NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe> referencias = new ArrayList<>();
        referencias.add(new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe(CHAVE));
        referencias.add(new NFNotaInfoItemPagamentoAntecipado.ReferenciaNFe(CHAVE));
        pagamento.setReferencias(referencias);
        return pagamento;
    }
}
