package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

/**
 * UB12
 *
 * @author Edivaldo Mero Stens
 */
public class NFNotaInfoItemImpostoIBSCBS extends DFBase {

    private static final long serialVersionUID = -366528394939416671L;

	@Element(name = "CST", required = true)
	private NFNotaInfoImpostoTributacaoIBSCBS cst; // UB13

	@Element(required = true)
	private String cClassTrib; // UB14

    /**
     * UB14a - Indica a natureza da operação de doação, orientando a apuração e a geração de débitos ou estornos
     * conforme o cenário
     */
    @Element(name = "indDoacao", required = false)
    private String indicadorNaturezaOperacaoDoacao;

    // UB14a -x- Sequencia XML. Ordem dos campos segue a sequência do XSD (TTribNFe).
    // xs:choice: gIBSCBS, gIBSCBSMono, gTransfCred e gAjusteCompet são mutuamente exclusivos; informe apenas um.
    @Element(required = false)
    private NFNotaInfoItemImpostoIBSCBSTIBS gIBSCBS; // UB15

    @Element(required = false)
    private NFNotaInfoItemImpostoIBSCBSMonofasia gIBSCBSMono; // UB84

    @Element(required = false)
    private NFNotaInfoItemImpostoIBSCBSTransfCred gTransfCred; // UB106

    /**
     * UB112 - Ajuste competência - apenas requerido quando ind_gAjusteCompet = 1
     */
    @Element(name = "gAjusteCompet", required = false)
    private GrupoAjusteCompetencia grupoAjusteCompetencia;

    /**
     * UB115a - Grupo de informações do IBS e da CBS para o Simples Nacional (NT 2026.005)
     */
    @Element(name = "gTribSN", required = false)
    private NFNotaInfoItemImpostoIBSCBSTribSN grupoTributacaoSimplesNacional;

    /**
     * UB116 - Estorno de crédito
     */
    @Element(name = "gEstornoCred", required = false)
    private NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito grupoEstornoCredito;

    // xs:choice: gCredPresOper e gCredPresIBSZFM são mutuamente exclusivos; informe apenas um.
    /**
     * UB120 - Crédito Presumido da Operação
     */
    @Element(name = "gCredPresOper", required = false)
    private NFNotaInfoItemImpostoIBSCBSGCredPresOper grupoCreditoPresumidoOperacao;

    /**
     * UB131 - Grupo para apropriação de crédito presumido de IBS sobre o saldo devedor na ZFM (art. 450, § 1º, LC 214/25)
     */
    @Element(required = false)
    private NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM gCredPresIBSZFM;

    public NFNotaInfoImpostoTributacaoIBSCBS getCst() {
        return cst;
    }

    public void setCst(NFNotaInfoImpostoTributacaoIBSCBS cst) {
        this.cst = cst;
    }

    public String getcClassTrib() {
        return cClassTrib;
    }

    public void setcClassTrib(String cClassTrib) {
        this.cClassTrib = cClassTrib;
    }

    public NFNotaInfoItemImpostoIBSCBSTIBS getGIBSCBS() {
        return gIBSCBS;
    }

    public void setGIBSCBS(NFNotaInfoItemImpostoIBSCBSTIBS gIBSCBS) {
        this.gIBSCBS = gIBSCBS;
    }

    public NFNotaInfoItemImpostoIBSCBSMonofasia getGIBSCBSMono() {
        return gIBSCBSMono;
    }

    public void setGIBSCBSMono(NFNotaInfoItemImpostoIBSCBSMonofasia gIBSCBSMono) {
        this.gIBSCBSMono = gIBSCBSMono;
    }

    public NFNotaInfoItemImpostoIBSCBSTransfCred getGTransfCred() {
        return gTransfCred;
    }

    public void setGTransfCred(NFNotaInfoItemImpostoIBSCBSTransfCred gTransfCred) {
        this.gTransfCred = gTransfCred;
    }

    public NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM getGCredPresIBSZFM() {
        return gCredPresIBSZFM;
    }

    public void setGCredPresIBSZFM(NFNotaInfoItemImpostoIBSCBSCredPresIBSZFM gCredPresIBSZFM) {
        this.gCredPresIBSZFM = gCredPresIBSZFM;
    }

    public String getIndicadorNaturezaOperacaoDoacao() {
        return indicadorNaturezaOperacaoDoacao;
    }

    public void setIndicadorNaturezaOperacaoDoacao(String indicadorNaturezaOperacaoDoacao) {
        DFStringValidador.tamanho1N(indicadorNaturezaOperacaoDoacao, "Indicador Natureza Operação Doação");
        this.indicadorNaturezaOperacaoDoacao = indicadorNaturezaOperacaoDoacao;
    }

    public NFNotaInfoItemImpostoIBSCBSGCredPresOper getGrupoCreditoPresumidoOperacao() {
        return grupoCreditoPresumidoOperacao;
    }

    public void setGrupoCreditoPresumidoOperacao(NFNotaInfoItemImpostoIBSCBSGCredPresOper grupoCreditoPresumidoOperacao) {
        this.grupoCreditoPresumidoOperacao = grupoCreditoPresumidoOperacao;
    }

    public NFNotaInfoIBSCBSGrupoEstornoCredito getGrupoEstornoCredito() {
        return grupoEstornoCredito;
    }

    /**
     * Para informar o dPerda, passe um {@link NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito}; outra instância tem os valores copiados para ele.
     */
    public void setGrupoEstornoCredito(NFNotaInfoIBSCBSGrupoEstornoCredito grupoEstornoCredito) {
        this.grupoEstornoCredito = NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito.de(grupoEstornoCredito);
    }

    public NFNotaInfoItemImpostoIBSCBSTribSN getGrupoTributacaoSimplesNacional() {
        return grupoTributacaoSimplesNacional;
    }

    public void setGrupoTributacaoSimplesNacional(NFNotaInfoItemImpostoIBSCBSTribSN grupoTributacaoSimplesNacional) {
        this.grupoTributacaoSimplesNacional = grupoTributacaoSimplesNacional;
    }

    public GrupoAjusteCompetencia getGrupoAjusteCompetencia() {
        return grupoAjusteCompetencia;
    }

    public void setGrupoAjusteCompetencia(GrupoAjusteCompetencia grupoAjusteCompetencia) {
        this.grupoAjusteCompetencia = grupoAjusteCompetencia;
    }

    /**
     * UB112 - gAjusteCompet - Ajuste de competência
     */
    public static class GrupoAjusteCompetencia extends DFBase {

        /**
         * UB113 - Ano e mês referência da apuração no formato AAAA-MM
         */
        @Element(name = "competApur", required = true)
        private YearMonth dataCompetenciaApuracao;

        /**
         * UB114 - Valor do IBS
         */
        @Element(name = "vIBS")
        private String valorIBS;

        /**
         * UB115 - Valor do CBS
         */
        @Element(name = "vCBS")
        private String valorCBS;

        public YearMonth getDataCompetenciaApuracao() {
            return dataCompetenciaApuracao;
        }

        public void setDataCompetenciaApuracao(YearMonth dataCompetenciaApuracao) {
            this.dataCompetenciaApuracao = dataCompetenciaApuracao;
        }

        public String getValorIBS() {
            return valorIBS;
        }

        public void setValorIBS(BigDecimal valorIBS) {
            this.valorIBS = DFBigDecimalValidador.tamanho13Com2CasasDecimais(valorIBS, "Valor do IBS");;
        }

        public String getValorCBS() {
            return valorCBS;
        }

        public void setValorCBS(BigDecimal valorCBS) {
            this.valorCBS = DFBigDecimalValidador.tamanho13Com2CasasDecimais(valorCBS, "Valor do CBS");;
        }
    }
}