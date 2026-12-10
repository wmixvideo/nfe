package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * NT 2025.002 v1.60 - gPagAntecipado/gRefNFe/refNFe no item (VD01-VD03).
 */
public class NFNotaInfoItemPagamentoAntecipadoTest {

    static final String CHAVE_1 = "42261212345678000195550010000000011000000010";
    static final String CHAVE_2 = "42261212345678000195550010000000021000000025";

    static NFNotaInfoItemPagamentoAntecipadoReferencia referencia(final String chave) {
        final NFNotaInfoItemPagamentoAntecipadoReferencia referencia = new NFNotaInfoItemPagamentoAntecipadoReferencia();
        referencia.setChaveAcesso(chave);
        return referencia;
    }

    static NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado() {
        final NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado = new NFNotaInfoItemPagamentoAntecipado();
        pagamentoAntecipado.setReferencias(Arrays.asList(referencia(CHAVE_1), referencia(CHAVE_2)));
        return pagamentoAntecipado;
    }

    @Test
    public void deveGerarGPagAntecipadoComVariasChaves() {
        Assertions.assertEquals("<NFNotaInfoItemPagamentoAntecipado>"
                + "<gRefNFe><refNFe>" + CHAVE_1 + "</refNFe></gRefNFe>"
                + "<gRefNFe><refNFe>" + CHAVE_2 + "</refNFe></gRefNFe>"
                + "</NFNotaInfoItemPagamentoAntecipado>", pagamentoAntecipado().toString());
    }

    @Test
    public void deveLerGPagAntecipadoDoItem() throws Exception {
        final NFNotaInfoItemPagamentoAntecipado lido = new DFPersister().read(NFNotaInfoItemPagamentoAntecipado.class,
                "<gPagAntecipado><gRefNFe><refNFe>" + CHAVE_1 + "</refNFe></gRefNFe><gRefNFe><refNFe>" + CHAVE_2 + "</refNFe></gRefNFe></gPagAntecipado>");
        Assertions.assertEquals(2, lido.getReferencias().size());
        Assertions.assertEquals(CHAVE_2, lido.getReferencias().get(1).getChaveAcesso());
    }

    @Test
    public void deveRejeitarChaveComTamanhoErrado() {
        Assertions.assertThrows(IllegalStateException.class, () -> referencia("4226121234567800019555001000000001100000001"));
        Assertions.assertThrows(IllegalStateException.class, () -> referencia("422612123456780001955500100000000110000000100"));
    }

    @Test
    public void deveRejeitarChaveNaoNumerica() {
        Assertions.assertThrows(IllegalStateException.class, () -> referencia("4226121234567800019555001000000001100000001A"));
    }

    @Test
    public void deveRejeitarListaVazia() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemPagamentoAntecipado().setReferencias(Collections.emptyList()));
    }

    @Test
    public void deveRejeitarMaisDe99Referencias() {
        final List<NFNotaInfoItemPagamentoAntecipadoReferencia> referencias = new ArrayList<>(Collections.nCopies(100, referencia(CHAVE_1)));
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoItemPagamentoAntecipado().setReferencias(referencias));
        Assertions.assertDoesNotThrow(() -> new NFNotaInfoItemPagamentoAntecipado().setReferencias(referencias.subList(0, 99)));
    }
}
