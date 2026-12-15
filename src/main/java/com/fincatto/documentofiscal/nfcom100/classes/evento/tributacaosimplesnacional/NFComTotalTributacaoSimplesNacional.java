package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;

/**
 * <h1>Totais do Simples Nacional</h1>
 * Grupo {@code gTotalSN} da NFCom.
 */
@Root(name = "gTotalSN")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComTotalTributacaoSimplesNacional extends DFBase {

    private static final long serialVersionUID = 6432346388705181915L;

    @Element(name = "vRBSNTot")
    private String valorTotalReceitaBruta; // vRBSNTot

    @Element(name = "vIBSSNTot", required = false)
    private String valorTotalIBS; // vIBSSNTot

    @Element(name = "vIBSSNtotPendSusp", required = false)
    private String valorTotalIBSPendenteSuspenso; // vIBSSNtotPendSusp

    @Element(name = "vCBSSNTot", required = false)
    private String valorTotalCBS; // vCBSSNTot

    @Element(name = "vCBSSNtotPendSusp", required = false)
    private String valorTotalCBSPendenteSuspenso; // vCBSSNtotPendSusp

    public String getValorTotalReceitaBruta() {
        return this.valorTotalReceitaBruta;
    }

    /**
     * Valor total da receita bruta do Simples Nacional
     * <p>Tag {@code vRBSNTot}.</p>
     */
    public void setValorTotalReceitaBruta(final BigDecimal valorTotalReceitaBruta) {
        this.valorTotalReceitaBruta = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalReceitaBruta, "Valor total da receita bruta do Simples Nacional");
    }

    public String getValorTotalIBS() {
        return this.valorTotalIBS;
    }

    /**
     * Valor total do IBS devido pelo Simples Nacional apurado no documento
     * <p>Tag {@code vIBSSNTot}.</p>
     */
    public void setValorTotalIBS(final BigDecimal valorTotalIBS) {
        this.valorTotalIBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalIBS, "Valor total do IBS devido pelo Simples Nacional apurado no documento");
    }

    public String getValorTotalIBSPendenteSuspenso() {
        return this.valorTotalIBSPendenteSuspenso;
    }

    /**
     * Valor total do IBS devido pelo Simples Nacional pendente ou com exigibilidade suspensa
     * <p>Tag {@code vIBSSNtotPendSusp}.</p>
     */
    public void setValorTotalIBSPendenteSuspenso(final BigDecimal valorTotalIBSPendenteSuspenso) {
        this.valorTotalIBSPendenteSuspenso = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalIBSPendenteSuspenso, "Valor total do IBS devido pelo Simples Nacional pendente ou com exigibilidade suspensa");
    }

    public String getValorTotalCBS() {
        return this.valorTotalCBS;
    }

    /**
     * Valor total da CBS devido pelo Simples Nacional apurado no documento
     * <p>Tag {@code vCBSSNTot}.</p>
     */
    public void setValorTotalCBS(final BigDecimal valorTotalCBS) {
        this.valorTotalCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalCBS, "Valor total da CBS devido pelo Simples Nacional apurado no documento");
    }

    public String getValorTotalCBSPendenteSuspenso() {
        return this.valorTotalCBSPendenteSuspenso;
    }

    /**
     * Valor total da CBS devido pelo Simples Nacional pendente ou com exigibilidade suspensa
     * <p>Tag {@code vCBSSNtotPendSusp}.</p>
     */
    public void setValorTotalCBSPendenteSuspenso(final BigDecimal valorTotalCBSPendenteSuspenso) {
        this.valorTotalCBSPendenteSuspenso = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalCBSPendenteSuspenso, "Valor total da CBS devido pelo Simples Nacional pendente ou com exigibilidade suspensa");
    }
}
