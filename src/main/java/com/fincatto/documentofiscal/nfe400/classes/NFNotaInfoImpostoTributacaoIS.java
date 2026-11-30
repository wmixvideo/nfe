package com.fincatto.documentofiscal.nfe400.classes;

public enum NFNotaInfoImpostoTributacaoIS {

  TRIBUTADO("000", "Tributado com Imposto Seletivo"),
  IMUNIDADE("100", "Imunidade"),
  NAO_OCORRENCIA_FATO_GERADOR("200", "Não ocorrência do Fato Gerador"),
  DEVOLUCAO("300", "Devolução"),
  SUSPENSAO("400", "Suspensão"),
  ALIQUOTA_ZERO("500", "Alíquota Zero"),
  ISENCAO("600", "Isenção");

  private final String codigo;
  private final String descricao;

  NFNotaInfoImpostoTributacaoIS(final String codigo, final String descricao) {
    this.codigo = codigo;
    this.descricao = descricao;
  }

  public String getCodigo() {
    return this.codigo;
  }

  public String getDescricao() {
    return this.descricao;
  }

  public static NFNotaInfoImpostoTributacaoIS valueOfCodigo(final String codigoICMS) {
    for (final NFNotaInfoImpostoTributacaoIS icms : NFNotaInfoImpostoTributacaoIS.values()) {
      if (icms.getCodigo().equals(codigoICMS)) {
        return icms;
      }
    }
    return null;
  }

  @Override
  public String toString() {
    return codigo + " - " + descricao;
  }
}
