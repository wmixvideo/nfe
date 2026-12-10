package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import java.time.YearMonth;
import org.simpleframework.xml.Element;

/**
 * UB106
 *
 * @author Edivaldo Merlo Stens
 */
public class NFNotaInfoItemImpostoIBSCBSTransfCred extends DFBase {

  private static final long serialVersionUID = -366528394939245967L;

  /**
   * UB106a - Ano e mês referência do período de apuração (AAAA-MM).
   * Obrigatório na NT 2025.002 v1.60; opcional aqui para manter a leitura de XML do leiaute anterior.
   */
  @Element(name = "competApur", required = false)
  private YearMonth competenciaApuracao;

  @Element(required = true)
  private String vIBS; // UB107

  @Element(required = true)
  private String vCBS; // UB108

  public YearMonth getCompetenciaApuracao() {
    return competenciaApuracao;
  }

  public void setCompetenciaApuracao(YearMonth competenciaApuracao) {
    this.competenciaApuracao = competenciaApuracao;
  }

  public String getVIBS() {
    return vIBS;
  }

  public void setVIBS(BigDecimal vIBS) {
    this.vIBS = DFBigDecimalValidador.tamanho13Com2CasasDecimais(vIBS, "Valor do IBS a ser transferido");
  }

  public String getVCBS() {
    return vCBS;
  }

  public void setVCBS(BigDecimal vCBS) {
    this.vCBS = DFBigDecimalValidador.tamanho13Com2CasasDecimais(vCBS, "Valor da CBS a ser transferida");
  }

}
