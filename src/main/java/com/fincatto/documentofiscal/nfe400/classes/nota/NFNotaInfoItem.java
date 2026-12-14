package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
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
  private NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado;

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

  /**
   * @deprecated o leiaute permite ate 99 ocorrencias; use {@link #getDFeReferenciados()}. Retorna a primeira.
   */
  @Deprecated
  public NFNotaInfoDFeReferenciado getDFeReferenciado() {
    return dfeReferenciados == null || dfeReferenciados.isEmpty() ? null : dfeReferenciados.get(0);
  }

  /**
   * @deprecated o leiaute permite ate 99 ocorrencias; use {@link #setDFeReferenciados(List)}.
   */
  @Deprecated
  public void setDFeReferenciado(NFNotaInfoDFeReferenciado dFeReferenciado) {
    this.dfeReferenciados = dFeReferenciado == null ? null : Collections.singletonList(dFeReferenciado);
  }

  public List<NFNotaInfoDFeReferenciado> getDFeReferenciados() {
    return dfeReferenciados;
  }

  public void setDFeReferenciados(List<NFNotaInfoDFeReferenciado> dfeReferenciados) {
    DFListValidador.validaListaNaoObrigatoria(dfeReferenciados, 99, "DFe Referenciados do Item");
    this.dfeReferenciados = dfeReferenciados;
  }

  public NFNotaInfoItemPagamentoAntecipado getPagamentoAntecipado() {
    return pagamentoAntecipado;
  }

  public void setPagamentoAntecipado(NFNotaInfoItemPagamentoAntecipado pagamentoAntecipado) {
    this.pagamentoAntecipado = pagamentoAntecipado;
  }

}
