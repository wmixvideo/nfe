package com.fincatto.documentofiscal.nfe400.classes;

/**
 * VC04 - indRefPerda - Indicador do tributo a ser estornado do DF-e referenciado (NT 2025.002 v1.60).
 */
public enum NFIndicadorReferenciaPerda {

  IBS_CBS("1", "IBS/CBS"),
  ICMS("2", "ICMS"),
  IBS_CBS_E_ICMS("3", "IBS/CBS e ICMS");

  private final String codigo;
  private final String descricao;

  NFIndicadorReferenciaPerda(final String codigo, final String descricao) {
    this.codigo = codigo;
    this.descricao = descricao;
  }

  public String getCodigo() {
    return this.codigo;
  }

  public String getDescricao() {
    return this.descricao;
  }

  public static NFIndicadorReferenciaPerda valueOfCodigo(final String codigo) {
    for (final NFIndicadorReferenciaPerda indicador : NFIndicadorReferenciaPerda.values()) {
      if (indicador.getCodigo().equals(codigo)) {
        return indicador;
      }
    }
    return null;
  }

  @Override
  public String toString() {
    return codigo + " - " + descricao;
  }
}
