package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.time.LocalDate;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações de controle da Fatura</h1>
 * Grupo {@code gFat} da NFCom.
 */
@Root(name = "gFat")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoFatura extends DFBase {

    private static final long serialVersionUID = 2945026337569196655L;

    @Element(name = "CompetFat")
    private String competencia; // CompetFat

    @Element(name = "dVencFat")
    private LocalDate dataVencimento; // dVencFat

    @Element(name = "dPerUsoIni", required = false)
    private LocalDate dataInicioPeriodoUso; // dPerUsoIni

    @Element(name = "dPerUsoFim", required = false)
    private LocalDate dataFimPeriodoUso; // dPerUsoFim

    @Element(name = "codBarras")
    private String codigoBarras; // codBarras

    @Element(name = "codDebAuto", required = false)
    private String codigoDebitoAutomatico; // codDebAuto

    @Element(name = "codBanco", required = false)
    private String codigoBanco; // codBanco

    @Element(name = "codAgencia", required = false)
    private String codigoAgencia; // codAgencia

    @Element(name = "enderCorresp", required = false)
    private NFComEndereco enderecoCorrespondencia; // enderCorresp

    @Element(name = "gPIX", required = false)
    private NFComInfoFaturaPIX pix; // gPIX

    public String getCompetencia() {
        return this.competencia;
    }

    /**
     * Ano e mês referência do faturamento (AAAAMM)
     * <p>Tag {@code CompetFat}.</p>
     */
    public void setCompetencia(final String competencia) {
        DFStringValidador.validaIntervalo(competencia, 1, 6, "Ano e mês referência do faturamento (AAAAMM)", true);
        this.competencia = competencia;
    }

    public LocalDate getDataVencimento() {
        return this.dataVencimento;
    }

    /**
     * Data de vencimento da fatura Formato AAAA-MM-DD
     * <p>Tag {@code dVencFat}.</p>
     */
    public void setDataVencimento(final LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public LocalDate getDataInicioPeriodoUso() {
        return this.dataInicioPeriodoUso;
    }

    /**
     * Período de uso inicial Formato AAAA-MM-DD.
     * <p>Tag {@code dPerUsoIni}.</p>
     */
    public void setDataInicioPeriodoUso(final LocalDate dataInicioPeriodoUso) {
        this.dataInicioPeriodoUso = dataInicioPeriodoUso;
    }

    public LocalDate getDataFimPeriodoUso() {
        return this.dataFimPeriodoUso;
    }

    /**
     * Período de uso final Formato AAAA-MM-DD.
     * <p>Tag {@code dPerUsoFim}.</p>
     */
    public void setDataFimPeriodoUso(final LocalDate dataFimPeriodoUso) {
        this.dataFimPeriodoUso = dataFimPeriodoUso;
    }

    public String getCodigoBarras() {
        return this.codigoBarras;
    }

    /**
     * Linha digitável do código de barras
     * <p>Tag {@code codBarras}.</p>
     */
    public void setCodigoBarras(final String codigoBarras) {
        DFStringValidador.validaIntervalo(codigoBarras, 1, 48, "Linha digitável do código de barras", true);
        this.codigoBarras = codigoBarras;
    }

    public String getCodigoDebitoAutomatico() {
        return this.codigoDebitoAutomatico;
    }

    /**
     * Código de autorização débito em conta
     * <p>Tag {@code codDebAuto}.</p>
     */
    public void setCodigoDebitoAutomatico(final String codigoDebitoAutomatico) {
        DFStringValidador.validaIntervalo(codigoDebitoAutomatico, 1, 20, "Código de autorização débito em conta", true);
        this.codigoDebitoAutomatico = codigoDebitoAutomatico;
    }

    public String getCodigoBanco() {
        return this.codigoBanco;
    }

    /**
     * Número do banco para débito em conta
     * <p>Tag {@code codBanco}.</p>
     */
    public void setCodigoBanco(final String codigoBanco) {
        DFStringValidador.validaIntervalo(codigoBanco, 3, 5, "Número do banco para débito em conta");
        this.codigoBanco = codigoBanco;
    }

    public String getCodigoAgencia() {
        return this.codigoAgencia;
    }

    /**
     * Número da agência bancária para débito em conta
     * <p>Tag {@code codAgencia}.</p>
     */
    public void setCodigoAgencia(final String codigoAgencia) {
        DFStringValidador.validaIntervalo(codigoAgencia, 1, 10, "Número da agência bancária para débito em conta");
        this.codigoAgencia = codigoAgencia;
    }

    public NFComEndereco getEnderecoCorrespondencia() {
        return this.enderecoCorrespondencia;
    }

    /**
     * Endereço de entrega da fatura. Informar se diferente do endereço do destinatário
     * <p>Tag {@code enderCorresp}.</p>
     */
    public void setEnderecoCorrespondencia(final NFComEndereco enderecoCorrespondencia) {
        this.enderecoCorrespondencia = enderecoCorrespondencia;
    }

    public NFComInfoFaturaPIX getPix() {
        return this.pix;
    }

    /**
     * Grupo de informações do PIX
     * <p>Tag {@code gPIX}.</p>
     */
    public void setPix(final NFComInfoFaturaPIX pix) {
        this.pix = pix;
    }

}
