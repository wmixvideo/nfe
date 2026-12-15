package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoReceitaBrutaSimplesNacional;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * <h1>Detalhamento dos tributos por item</h1>
 * Grupo {@code gTribItemSN} da NFCom.
 */
@Root(name = "gTribItemSN")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComTributacaoItemSimplesNacional extends DFBase {

    private static final long serialVersionUID = 2591424515433337693L;

    @Attribute(name = "nItem")
    private String numeroItem; // nItem

    @Element(name = "vRBSNItem")
    private String valorReceitaBruta; // vRBSNItem

    @Element(name = "tpRBSN")
    private NFComTipoReceitaBrutaSimplesNacional tipoReceitaBruta; // tpRBSN

    @Element(name = "pIBSSN", required = false)
    private String aliquotaIBS; // pIBSSN

    @Element(name = "vIBSSN", required = false)
    private String valorIBS; // vIBSSN

    @Element(name = "pCBSSN", required = false)
    private String aliquotaCBS; // pCBSSN

    @Element(name = "vCBSSN", required = false)
    private String valorCBS; // vCBSSN

    @Element(name = "vIBSPendSusp", required = false)
    private String valorIBSPendenteSuspenso; // vIBSPendSusp

    @Element(name = "vCBSPendSusp", required = false)
    private String valorCBSPendenteSuspenso; // vCBSPendSusp

    public String getNumeroItem() {
        return this.numeroItem;
    }

    /**
     * Número do item
     * <p>Tag {@code nItem}.</p>
     */
    public void setNumeroItem(final String numeroItem) {
        DFStringValidador.validaIntervalo(numeroItem, 1, 3, "Número do item", true);
        this.numeroItem = numeroItem;
    }

    public String getValorReceitaBruta() {
        return this.valorReceitaBruta;
    }

    /**
     * Valor da receita bruta do Simples Nacional atribuída ao item
     * <p>Tag {@code vRBSNItem}.</p>
     */
    public void setValorReceitaBruta(final BigDecimal valorReceitaBruta) {
        this.valorReceitaBruta = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorReceitaBruta, "Valor da receita bruta do Simples Nacional atribuída ao item");
    }

    public NFComTipoReceitaBrutaSimplesNacional getTipoReceitaBruta() {
        return this.tipoReceitaBruta;
    }

    /**
     * Tipo de Receita Bruta do Simples Nacional
     * <p>Tag {@code tpRBSN}.</p>
     */
    public void setTipoReceitaBruta(final NFComTipoReceitaBrutaSimplesNacional tipoReceitaBruta) {
        this.tipoReceitaBruta = tipoReceitaBruta;
    }

    public String getAliquotaIBS() {
        return this.aliquotaIBS;
    }

    /**
     * Alíquota aplicável de cálculo do IBS referente ao item
     * <p>Tag {@code pIBSSN}.</p>
     */
    public void setAliquotaIBS(final BigDecimal aliquotaIBS) {
        this.aliquotaIBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBS, "Alíquota aplicável de cálculo do IBS referente ao item");
    }

    public String getValorIBS() {
        return this.valorIBS;
    }

    /**
     * Valor do IBS devido pelo Simples Nacional
     * <p>Tag {@code vIBSSN}.</p>
     */
    public void setValorIBS(final BigDecimal valorIBS) {
        this.valorIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBS, "Valor do IBS devido pelo Simples Nacional");
    }

    public String getAliquotaCBS() {
        return this.aliquotaCBS;
    }

    /**
     * Alíquota aplicável de cálculo da CBS referente ao item
     * <p>Tag {@code pCBSSN}.</p>
     */
    public void setAliquotaCBS(final BigDecimal aliquotaCBS) {
        this.aliquotaCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaCBS, "Alíquota aplicável de cálculo da CBS referente ao item");
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor da CBS devido pelo Simples Nacional
     * <p>Tag {@code vCBSSN}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor da CBS devido pelo Simples Nacional");
    }

    public String getValorIBSPendenteSuspenso() {
        return this.valorIBSPendenteSuspenso;
    }

    /**
     * Valor do IBS pendente ou suspenso referente ao item
     * <p>Tag {@code vIBSPendSusp}.</p>
     */
    public void setValorIBSPendenteSuspenso(final BigDecimal valorIBSPendenteSuspenso) {
        this.valorIBSPendenteSuspenso = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSPendenteSuspenso, "Valor do IBS pendente ou suspenso referente ao item");
    }

    public String getValorCBSPendenteSuspenso() {
        return this.valorCBSPendenteSuspenso;
    }

    /**
     * Valor da CBS pendente ou suspenso referente ao item
     * <p>Tag {@code vCBSPendSusp}.</p>
     */
    public void setValorCBSPendenteSuspenso(final BigDecimal valorCBSPendenteSuspenso) {
        this.valorCBSPendenteSuspenso = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBSPendenteSuspenso, "Valor da CBS pendente ou suspenso referente ao item");
    }
}
