package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados dos totais da NFCom</h1>
 * Grupo {@code total} da NFCom.
 */
@Root(name = "total")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoTotal extends DFBase {

    private static final long serialVersionUID = 3808582418450755514L;

    @Element(name = "vProd")
    private String valorTotalProdutos; // vProd

    @Element(name = "vProdLiq", required = false)
    private String valorTotalProdutosLiquido; // vProdLiq

    @Element(name = "ICMSTot")
    private NFComInfoTotalICMS icmsTotal; // ICMSTot

    @Element(name = "vCOFINS")
    private String valorTotalCOFINS; // vCOFINS

    @Element(name = "vPIS")
    private String valorTotalPIS; // vPIS

    @Element(name = "vFUNTTEL")
    private String valorTotalFUNTTEL; // vFUNTTEL

    @Element(name = "vFUST")
    private String valorTotalFUST; // vFUST

    @Element(name = "vRetTribTot")
    private NFComInfoTotalRetencao retencoesTributos; // vRetTribTot

    @Element(name = "vDesc")
    private String valorTotalDesconto; // vDesc

    @Element(name = "vOutro")
    private String valorTotalOutros; // vOutro

    @Element(name = "vNF")
    private String valorTotalNF; // vNF

    @Element(name = "IBSCBSTot", required = false)
    private NFComTotalIBSCBS ibsCbsTotal; // IBSCBSTot

    @Element(name = "vTotDFe", required = false)
    private String valorTotalDFe; // vTotDFe

    public String getValorTotalProdutos() {
        return this.valorTotalProdutos;
    }

    /**
     * Valor Total dos produtos e serviços
     * <p>Tag {@code vProd}.</p>
     */
    public void setValorTotalProdutos(final BigDecimal valorTotalProdutos) {
        this.valorTotalProdutos = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalProdutos, "Valor Total dos produtos e serviços");
    }

    public String getValorTotalProdutosLiquido() {
        return this.valorTotalProdutosLiquido;
    }

    /**
     * Valor Total Liquido dos produtos e serviços sem tributos
     * <p>Tag {@code vProdLiq}.</p>
     */
    public void setValorTotalProdutosLiquido(final BigDecimal valorTotalProdutosLiquido) {
        this.valorTotalProdutosLiquido = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalProdutosLiquido, "Valor Total Liquido dos produtos e serviços sem tributos");
    }

    public NFComInfoTotalICMS getIcmsTotal() {
        return this.icmsTotal;
    }

    /**
     * Totais referentes ao ICMS
     * <p>Tag {@code ICMSTot}.</p>
     */
    public void setIcmsTotal(final NFComInfoTotalICMS icmsTotal) {
        this.icmsTotal = icmsTotal;
    }

    public String getValorTotalCOFINS() {
        return this.valorTotalCOFINS;
    }

    /**
     * Valor do COFINS
     * <p>Tag {@code vCOFINS}.</p>
     */
    public void setValorTotalCOFINS(final BigDecimal valorTotalCOFINS) {
        this.valorTotalCOFINS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalCOFINS, "Valor do COFINS");
    }

    public String getValorTotalPIS() {
        return this.valorTotalPIS;
    }

    /**
     * Valor do PIS
     * <p>Tag {@code vPIS}.</p>
     */
    public void setValorTotalPIS(final BigDecimal valorTotalPIS) {
        this.valorTotalPIS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalPIS, "Valor do PIS");
    }

    public String getValorTotalFUNTTEL() {
        return this.valorTotalFUNTTEL;
    }

    /**
     * Valor do FUNTTEL
     * <p>Tag {@code vFUNTTEL}.</p>
     */
    public void setValorTotalFUNTTEL(final BigDecimal valorTotalFUNTTEL) {
        this.valorTotalFUNTTEL = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalFUNTTEL, "Valor do FUNTTEL");
    }

    public String getValorTotalFUST() {
        return this.valorTotalFUST;
    }

    /**
     * Valor do FUST
     * <p>Tag {@code vFUST}.</p>
     */
    public void setValorTotalFUST(final BigDecimal valorTotalFUST) {
        this.valorTotalFUST = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalFUST, "Valor do FUST");
    }

    public NFComInfoTotalRetencao getRetencoesTributos() {
        return this.retencoesTributos;
    }

    /**
     * Total da retenção de tributos federais
     * <p>Tag {@code vRetTribTot}.</p>
     */
    public void setRetencoesTributos(final NFComInfoTotalRetencao retencoesTributos) {
        this.retencoesTributos = retencoesTributos;
    }

    public String getValorTotalDesconto() {
        return this.valorTotalDesconto;
    }

    /**
     * Valor Total do Desconto
     * <p>Tag {@code vDesc}.</p>
     */
    public void setValorTotalDesconto(final BigDecimal valorTotalDesconto) {
        this.valorTotalDesconto = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalDesconto, "Valor Total do Desconto");
    }

    public String getValorTotalOutros() {
        return this.valorTotalOutros;
    }

    /**
     * Outras Despesas acessórias
     * <p>Tag {@code vOutro}.</p>
     */
    public void setValorTotalOutros(final BigDecimal valorTotalOutros) {
        this.valorTotalOutros = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalOutros, "Outras Despesas acessórias");
    }

    public String getValorTotalNF() {
        return this.valorTotalNF;
    }

    /**
     * Valor Total da NFCom
     * <p>Tag {@code vNF}.</p>
     */
    public void setValorTotalNF(final BigDecimal valorTotalNF) {
        this.valorTotalNF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalNF, "Valor Total da NFCom");
    }

    public NFComTotalIBSCBS getIbsCbsTotal() {
        return this.ibsCbsTotal;
    }

    /**
     * Totais de IBS e CBS
     * <p>Tag {@code IBSCBSTot}.</p>
     */
    public void setIbsCbsTotal(final NFComTotalIBSCBS ibsCbsTotal) {
        this.ibsCbsTotal = ibsCbsTotal;
    }

    public String getValorTotalDFe() {
        return this.valorTotalDFe;
    }

    /**
     * Valor total do documento fiscal (vNF + IBS + CBS)
     * <p>Tag {@code vTotDFe}.</p>
     */
    public void setValorTotalDFe(final BigDecimal valorTotalDFe) {
        this.valorTotalDFe = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTotalDFe, "Valor total do documento fiscal (vNF + IBS + CBS)");
    }

}
