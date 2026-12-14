package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do IBS e CBS</h1>
 * Grupo {@code IBSCBS} da NFCom.
 */
@Root(name = "IBSCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTributacaoIBSCBS extends DFBase {

    private static final long serialVersionUID = -789440435168069278L;

    @Element(name = "CST")
    private NFNotaInfoImpostoTributacaoIBSCBS situacaoTributaria; // CST

    @Element(name = "cClassTrib")
    private String classificacaoTributaria; // cClassTrib

    @Element(name = "indDoacao", required = false)
    private String indicadorDoacao; // indDoacao

    @Element(name = "gIBSCBS", required = false)
    private NFComIBSCBS ibsCbs; // gIBSCBS

    @Element(name = "gTribSN", required = false)
    private NFComTributacaoSimplesNacional simplesNacional; // gTribSN

    @Element(name = "gEstornoCred", required = false)
    private NFComEstornoCredito estornoCredito; // gEstornoCred

    public NFNotaInfoImpostoTributacaoIBSCBS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * Código Situação Tributária do IBS/CBS
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFNotaInfoImpostoTributacaoIBSCBS situacaoTributaria) {
        this.situacaoTributaria = situacaoTributaria;
    }

    public String getClassificacaoTributaria() {
        return this.classificacaoTributaria;
    }

    /**
     * Código de Classificação Tributária do IBS e da CBS
     * <p>Tag {@code cClassTrib}.</p>
     */
    public void setClassificacaoTributaria(final String classificacaoTributaria) {
        DFStringValidador.validaIntervalo(classificacaoTributaria, 6, 6, "Código de Classificação Tributária do IBS e CBS", true);
        this.classificacaoTributaria = classificacaoTributaria;
    }

    public String getIndicadorDoacao() {
        return this.indicadorDoacao;
    }

    /**
     * Indica se a operação é de doação
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indDoacao}.</p>
     */
    public void setIndicadorDoacao(final String indicadorDoacao) {
        if (indicadorDoacao != null) {
            DFStringValidador.equals("1", indicadorDoacao);
        }
        this.indicadorDoacao = indicadorDoacao;
    }

    public NFComIBSCBS getIbsCbs() {
        return this.ibsCbs;
    }

    /**
     * Grupo de informações do IBS e da CBS
     * <p>Tag {@code gIBSCBS}.</p>
     */
    public void setIbsCbs(final NFComIBSCBS ibsCbs) {
        this.ibsCbs = ibsCbs;
    }

    public NFComTributacaoSimplesNacional getSimplesNacional() {
        return this.simplesNacional;
    }

    /**
     * Grupo de informações do IBS e da CBS para o Simples Nacional
     * <p>Tag {@code gTribSN}.</p>
     */
    public void setSimplesNacional(final NFComTributacaoSimplesNacional simplesNacional) {
        this.simplesNacional = simplesNacional;
    }

    public NFComEstornoCredito getEstornoCredito() {
        return this.estornoCredito;
    }

    /**
     * Informado conforme indicador no cClassTrib
     * <p>Tag {@code gEstornoCred}.</p>
     */
    public void setEstornoCredito(final NFComEstornoCredito estornoCredito) {
        this.estornoCredito = estornoCredito;
    }

}
