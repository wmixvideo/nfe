package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

public class NFNotaInfoItem extends DFBase {

  private static final long serialVersionUID = 362646693945373643L;

  @Attribute(name = "nItem")
  private Integer numeroItem;

  @Element(name = "prod")
  private NFNotaInfoItemProduto produto;

  @Element(name = "imposto")
  private NFNotaInfoItemImposto imposto;

  @Element(name = "impostoDevol", required = false)
  private NFImpostoDevolvido impostoDevolvido;

  @Element(name = "infAdProd", required = false)
  private String informacoesAdicionais;

  @Element(name = "obsItem", required = false)
  private NFNotaInfoItemObservacao itemObservacao;

  @Element(name = "vItem", required = false)
  private String vItem; // VB01

  @ElementList(entry = "DFeReferenciado", inline = true, required = false)
  private List<NFNotaInfoDFeReferenciado> dfeReferenciados; // VC01

  @Element(name = "gPagAntecipado", required = false)
  private NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado; // VD01

  public void setNumeroItem(final Integer numeroItem) {
    DFIntegerValidador.tamanho3maximo990(numeroItem, "Numero do Item");
    this.numeroItem = numeroItem;
  }

  public void setInformacoesAdicionais(final String informacoesAdicionais) {
    DFStringValidador.tamanho500(informacoesAdicionais, "Informacoes Adicionais do Item");
    this.informacoesAdicionais = informacoesAdicionais;
  }

  public void setProduto(final NFNotaInfoItemProduto produto) {
    this.produto = produto;
  }

  public void setImposto(final NFNotaInfoItemImposto imposto) {
    this.imposto = imposto;
  }

  public Integer getNumeroItem() {
    return this.numeroItem;
  }

  public NFNotaInfoItemProduto getProduto() {
    return this.produto;
  }

  public NFNotaInfoItemImposto getImposto() {
    return this.imposto;
  }

  public String getInformacoesAdicionais() {
    return this.informacoesAdicionais;
  }

  public NFImpostoDevolvido getImpostoDevolvido() {
    return this.impostoDevolvido;
  }

  public void setImpostoDevolvido(final NFImpostoDevolvido impostoDevolvido) {
    this.impostoDevolvido = impostoDevolvido;
  }

  public NFNotaInfoItemObservacao getItemObservacao() {
    return itemObservacao;
  }

  public void setItemObservacao(
      final NFNotaInfoItemObservacao itemObservacao) {
    this.itemObservacao = itemObservacao;
  }

  public String getVItem() {
    return vItem;
  }

  public void setVItem(BigDecimal vItem) {
    this.vItem = DFBigDecimalValidador.tamanho13Com2CasasDecimais(vItem, "Valor do Item do DFe Referenciado");
  }

  public List<NFNotaInfoDFeReferenciado> getDFeReferenciados() {
    return dfeReferenciados;
  }

  /**
   * VC01 - DF-e referenciados no item (0-99, NT 2025.002 v1.60).
   */
  public void setDFeReferenciados(List<NFNotaInfoDFeReferenciado> dfeReferenciados) {
    DFListValidador.tamanho99(dfeReferenciados, "DF-e Referenciado");
    this.dfeReferenciados = dfeReferenciados;
  }

  /**
   * @return o primeiro DF-e referenciado, ou {@code null}.
   * @deprecated a NT 2025.002 v1.60 permite até 99 DFeReferenciado no item.
   * @see #getDFeReferenciados()
   */
  @Deprecated
  public NFNotaInfoDFeReferenciado getDFeReferenciado() {
    return dfeReferenciados == null || dfeReferenciados.isEmpty() ? null : dfeReferenciados.get(0);
  }

  /**
   * @deprecated a NT 2025.002 v1.60 permite até 99 DFeReferenciado no item.
   * @see #setDFeReferenciados(List)
   */
  @Deprecated
  public void setDFeReferenciado(NFNotaInfoDFeReferenciado dFeReferenciado) {
    this.dfeReferenciados = dFeReferenciado == null ? null : new ArrayList<>(Collections.singletonList(dFeReferenciado));
  }

  public NFNotaInfoItemPagamentoAntecipado getPagamentoAntecipado() {
    return pagamentoAntecipado;
  }

  /**
   * VD01 - Grupo de notas de antecipação de pagamento do item (NT 2025.002 v1.60).
   */
  public void setPagamentoAntecipado(NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado) {
    this.pagamentoAntecipado = pagamentoAntecipado;
  }

}
