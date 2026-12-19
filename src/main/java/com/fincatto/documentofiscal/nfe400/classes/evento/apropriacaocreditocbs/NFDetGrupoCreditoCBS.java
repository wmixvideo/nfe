package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * Grupo gCreditoCBS do evento 211122 (NT 2026.011, item 2.13): credito de CBS por item devolvido.
 */
@Root(name = "gCreditoCBS")
public class NFDetGrupoCreditoCBS extends DFBase {
    private static final long serialVersionUID = 4529183764120598713L;

    @Attribute(name = "nItem")
    private Integer numeroItem;

    @Element(name = "vCredCBS")
    private String valorCreditoCBS;

    public Integer getNumeroItem() {
        return this.numeroItem;
    }

    public void setNumeroItem(final Integer numeroItem) {
        DFIntegerValidador.tamanho1a3(numeroItem, "N\u00famero do Item");
        this.numeroItem = numeroItem;
    }

    public String getValorCreditoCBS() {
        return this.valorCreditoCBS;
    }

    public void setValorCreditoCBS(final BigDecimal valorCreditoCBS) {
        this.valorCreditoCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCreditoCBS, "Valor do Cr\u00e9dito CBS");
    }
}
