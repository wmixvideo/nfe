package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComRegimeIBSCBS;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComRegimeTributario;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Identificação do Emitente do documento fiscal</h1>
 * Grupo {@code emit} da NFCom.
 */
@Root(name = "emit")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoEmitente extends DFBase {

    private static final long serialVersionUID = -2385618571018993363L;

    @Element(name = "CNPJ")
    private String cnpj; // CNPJ

    @Element(name = "IE")
    private String inscricaoEstadual; // IE

    @Element(name = "IEUFDest", required = false)
    private String inscricaoEstadualUFDestino; // IEUFDest

    @Element(name = "CRT")
    private NFComRegimeTributario regimeTributario; // CRT

    @Element(name = "xNome")
    private String razaoSocial; // xNome

    @Element(name = "xFant", required = false)
    private String nomeFantasia; // xFant

    @Element(name = "enderEmit")
    private NFComEndereco endereco; // enderEmit

    @Element(name = "ISUFEmit", required = false)
    private String inscricaoSuframa; // ISUFEmit

    @Element(name = "tpRegimeIBSCBS", required = false)
    private NFComRegimeIBSCBS tipoRegimeIBSCBS; // tpRegimeIBSCBS

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ do emitente Informar zeros não significativos
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do emitente");
        this.cnpj = cnpj;
    }

    public String getInscricaoEstadual() {
        return this.inscricaoEstadual;
    }

    /**
     * Inscrição Estadual do emitente
     * <p>Tag {@code IE}.</p>
     */
    public void setInscricaoEstadual(final String inscricaoEstadual) {
        DFStringValidador.validaIntervalo(inscricaoEstadual, 2, 14, "Inscrição Estadual do emitente", true);
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getInscricaoEstadualUFDestino() {
        return this.inscricaoEstadualUFDestino;
    }

    /**
     * Inscrição Estadual Virtual do emitente na UF de Destino da partilha (IE Virtual)
     * <p>Tag {@code IEUFDest}.</p>
     */
    public void setInscricaoEstadualUFDestino(final String inscricaoEstadualUFDestino) {
        DFStringValidador.validaIntervalo(inscricaoEstadualUFDestino, 2, 14, "Inscrição Estadual Virtual do emitente na UF de Destino da partilha (IE Virtual)", true);
        this.inscricaoEstadualUFDestino = inscricaoEstadualUFDestino;
    }

    public NFComRegimeTributario getRegimeTributario() {
        return this.regimeTributario;
    }

    /**
     * Código do Regime Tributário Informar: 1=Simples Nacional; 2=Simples Nacional, excesso sublimite de receita
     * bruta; 3=Regime Normal.
     * <p>Tag {@code CRT}.</p>
     */
    public void setRegimeTributario(final NFComRegimeTributario regimeTributario) {
        this.regimeTributario = regimeTributario;
    }

    public String getRazaoSocial() {
        return this.razaoSocial;
    }

    /**
     * Razão social ou Nome do emitente
     * <p>Tag {@code xNome}.</p>
     */
    public void setRazaoSocial(final String razaoSocial) {
        DFStringValidador.validaIntervalo(razaoSocial, 2, 60, "Razão social ou Nome do emitente");
        this.razaoSocial = razaoSocial;
    }

    public String getNomeFantasia() {
        return this.nomeFantasia;
    }

    /**
     * Nome fantasia do emitente
     * <p>Tag {@code xFant}.</p>
     */
    public void setNomeFantasia(final String nomeFantasia) {
        DFStringValidador.validaIntervalo(nomeFantasia, 1, 60, "Nome fantasia do emitente");
        this.nomeFantasia = nomeFantasia;
    }

    public NFComEndereco getEndereco() {
        return this.endereco;
    }

    /**
     * Endereço do emitente
     * <p>Tag {@code enderEmit}.</p>
     */
    public void setEndereco(final NFComEndereco endereco) {
        this.endereco = endereco;
    }

    public String getInscricaoSuframa() {
        return this.inscricaoSuframa;
    }

    /**
     * Inscrição do emitente da Suframa Informar o número do Cadastro do emitente na Suframa. Campo obrigatório nas
     * operações que se beneficiam de incentivos fiscais existentes nas áreas sob controle da SUFRAMA com alíquota
     * zero da CBS referente aos arts. 451 e 466 da LC 214/25
     * <p>Tag {@code ISUFEmit}.</p>
     */
    public void setInscricaoSuframa(final String inscricaoSuframa) {
        DFStringValidador.validaIntervalo(inscricaoSuframa, 8, 9, "Inscrição do emitente da Suframa");
        this.inscricaoSuframa = inscricaoSuframa;
    }

    public NFComRegimeIBSCBS getTipoRegimeIBSCBS() {
        return this.tipoRegimeIBSCBS;
    }

    /**
     * Tipo de Regime de Apuração do IBS e da CBS 1 - Contribuinte do Simples Nacional (CRT=1 ou 2) com opção pelo
     * regime regular do IBS e da CBS; 2 - Contribuinte do Regime Normal (CRT=3) com opção pendente pelo CRT=”1 -
     * Simples Nacional” sem regime regular do IBS e da CBS; 3 - Contribuinte do Regime Normal (CRT=3) com opção
     * pendente pelo CRT=”2-Simples Nacional, excesso sublimite de receita bruta” sem regime regular do IBS e da CBS;
     * 4 - Contribuinte do Regime Normal (CRT=3) com opção pendente pelo Simples Nacional (CRT=1 ou 2), com regime
     * regular do IBS e da CBS.
     * <p>Tag {@code tpRegimeIBSCBS}.</p>
     */
    public void setTipoRegimeIBSCBS(final NFComRegimeIBSCBS tipoRegimeIBSCBS) {
        this.tipoRegimeIBSCBS = tipoRegimeIBSCBS;
    }

}
