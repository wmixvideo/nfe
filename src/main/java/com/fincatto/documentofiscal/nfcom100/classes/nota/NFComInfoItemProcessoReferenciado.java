package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import java.util.List;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo Processo referenciado Este grupo somente deverá ser preenchido quando houver processo judicial ou administrativo que altere valores.</h1>
 * Grupo {@code gProcRef} da NFCom.
 */
@Root(name = "gProcRef")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemProcessoReferenciado extends DFBase {

    private static final long serialVersionUID = -4352288271543575963L;

    @Element(name = "vItem")
    private String valorItem; // vItem

    @Element(name = "qFaturada")
    private String quantidadeFaturada; // qFaturada

    @Element(name = "vProd")
    private String valorProduto; // vProd

    @Element(name = "vDesc", required = false)
    private String valorDesconto; // vDesc

    @Element(name = "vOutro", required = false)
    private String valorOutros; // vOutro

    @Element(name = "indDevolucao", required = false)
    private String indicadorDevolucao; // indDevolucao

    @Element(name = "vBC", required = false)
    private String valorBaseCalculo; // vBC

    @Element(name = "pICMS", required = false)
    private String aliquotaICMS; // pICMS

    @Element(name = "vICMS", required = false)
    private String valorICMS; // vICMS

    @Element(name = "vPIS", required = false)
    private String valorPIS; // vPIS

    @Element(name = "vCOFINS", required = false)
    private String valorCOFINS; // vCOFINS

    @Element(name = "vFCP", required = false)
    private String valorFundoCombatePobreza; // vFCP

    @Element(name = "gIBSCBS", required = false)
    private NFComInfoItemProcessoReferenciadoIBSCBS ibsCbs; // gIBSCBS

    @ElementList(entry = "gProc", inline = true)
    private List<NFComInfoItemProcesso> processos; // gProc

    public String getValorItem() {
        return this.valorItem;
    }

    /**
     * Valor unitário do item Informar o valor sem a influência da decisão judicial/administrativa.
     * <p>Tag {@code vItem}.</p>
     */
    public void setValorItem(final BigDecimal valorItem) {
        this.valorItem = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorItem, "Valor unitário do item");
    }

    public String getQuantidadeFaturada() {
        return this.quantidadeFaturada;
    }

    /**
     * Quantidade Faturada Informar a quantidade de comercialização do produto .
     * <p>Tag {@code qFaturada}.</p>
     */
    public void setQuantidadeFaturada(final BigDecimal quantidadeFaturada) {
        this.quantidadeFaturada = DFBigDecimalValidador.tamanho11ComDe2Ate4CasasDecimais(quantidadeFaturada, "Quantidade Faturada");
    }

    public String getValorProduto() {
        return this.valorProduto;
    }

    /**
     * Valor total do item
     * <p>Tag {@code vProd}.</p>
     */
    public void setValorProduto(final BigDecimal valorProduto) {
        this.valorProduto = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorProduto, "Valor total do item");
    }

    public String getValorDesconto() {
        return this.valorDesconto;
    }

    /**
     * Valor do Desconto
     * <p>Tag {@code vDesc}.</p>
     */
    public void setValorDesconto(final BigDecimal valorDesconto) {
        this.valorDesconto = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDesconto, "Valor do Desconto");
    }

    public String getValorOutros() {
        return this.valorOutros;
    }

    /**
     * Outras despesas acessórias
     * <p>Tag {@code vOutro}.</p>
     */
    public void setValorOutros(final BigDecimal valorOutros) {
        this.valorOutros = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorOutros, "Outras despesas acessórias");
    }

    public String getIndicadorDevolucao() {
        return this.indicadorDevolucao;
    }

    /**
     * Indicador de devolução do valor do item 1 – Devolução do valor do item
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indDevolucao}.</p>
     */
    public void setIndicadorDevolucao(final String indicadorDevolucao) {
        if (indicadorDevolucao != null) {
            DFStringValidador.equals("1", indicadorDevolucao);
        }
        this.indicadorDevolucao = indicadorDevolucao;
    }

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor da BC do ICMS
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do ICMS");
    }

    public String getAliquotaICMS() {
        return this.aliquotaICMS;
    }

    /**
     * Alíquota do ICMS
     * <p>Tag {@code pICMS}.</p>
     */
    public void setAliquotaICMS(final BigDecimal aliquotaICMS) {
        this.aliquotaICMS = DFBigDecimalValidador.tamanho5Com2CasasDecimais(aliquotaICMS, "Alíquota do ICMS");
    }

    public String getValorICMS() {
        return this.valorICMS;
    }

    /**
     * Valor do ICMS
     * <p>Tag {@code vICMS}.</p>
     */
    public void setValorICMS(final BigDecimal valorICMS) {
        this.valorICMS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMS, "Valor do ICMS");
    }

    public String getValorPIS() {
        return this.valorPIS;
    }

    /**
     * Valor do PIS
     * <p>Tag {@code vPIS}.</p>
     */
    public void setValorPIS(final BigDecimal valorPIS) {
        this.valorPIS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorPIS, "Valor do PIS");
    }

    public String getValorCOFINS() {
        return this.valorCOFINS;
    }

    /**
     * Valor do COFINS
     * <p>Tag {@code vCOFINS}.</p>
     */
    public void setValorCOFINS(final BigDecimal valorCOFINS) {
        this.valorCOFINS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCOFINS, "Valor do COFINS");
    }

    public String getValorFundoCombatePobreza() {
        return this.valorFundoCombatePobreza;
    }

    /**
     * Valor do Fundo de Combate à Pobreza (FCP).
     * <p>Tag {@code vFCP}.</p>
     */
    public void setValorFundoCombatePobreza(final BigDecimal valorFundoCombatePobreza) {
        this.valorFundoCombatePobreza = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorFundoCombatePobreza, "Valor do Fundo de Combate à Pobreza (FCP)");
    }

    public NFComInfoItemProcessoReferenciadoIBSCBS getIbsCbs() {
        return this.ibsCbs;
    }

    /**
     * Grupo de informações do IBS e CBS a serem considerados sem a aplicação do processo judicial
     * <p>Tag {@code gIBSCBS}.</p>
     */
    public void setIbsCbs(final NFComInfoItemProcessoReferenciadoIBSCBS ibsCbs) {
        this.ibsCbs = ibsCbs;
    }

    public List<NFComInfoItemProcesso> getProcessos() {
        return this.processos;
    }

    /**
     * Grupo identificador do Processo
     * Maximo de 10 ocorrencias.
     * <p>Tag {@code gProc}.</p>
     */
    public void setProcessos(final List<NFComInfoItemProcesso> processos) {
        this.processos = DFListValidador.validaListaObrigatoria(processos, 10, "Processos");
    }

}
