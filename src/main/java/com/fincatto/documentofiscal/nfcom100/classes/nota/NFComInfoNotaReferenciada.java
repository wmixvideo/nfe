package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComModeloNotaReferenciada;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informação da NF modelo 21/22 referenciada</h1>
 * Grupo {@code gNF} da NFCom.
 */
@Root(name = "gNF")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoNotaReferenciada extends DFBase {

    private static final long serialVersionUID = 115712177671642255L;

    @Element(name = "CNPJ")
    private String cnpj; // CNPJ

    @Element(name = "mod")
    private NFComModeloNotaReferenciada modelo; // mod

    @Element(name = "serie")
    private String serie; // serie

    @Element(name = "nNF")
    private String numero; // nNF

    @Element(name = "CompetEmis")
    private String competenciaEmissao; // CompetEmis

    @Element(name = "hash115", required = false)
    private String hashConvenio115; // hash115

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ do Emitente Informar o CNPJ do emitente do Documento Fiscal
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do Emitente");
        this.cnpj = cnpj;
    }

    public NFComModeloNotaReferenciada getModelo() {
        return this.modelo;
    }

    /**
     * Modelo do documento 21 ou 22
     * <p>Tag {@code mod}.</p>
     */
    public void setModelo(final NFComModeloNotaReferenciada modelo) {
        this.modelo = modelo;
    }

    public String getSerie() {
        return this.serie;
    }

    /**
     * Serie do documento fiscal
     * <p>Tag {@code serie}.</p>
     */
    public void setSerie(final String serie) {
        DFStringValidador.validaIntervalo(serie, 3, 3, "Serie do documento fiscal");
        this.serie = serie;
    }

    public String getNumero() {
        return this.numero;
    }

    /**
     * Número do documento fiscal
     * <p>Tag {@code nNF}.</p>
     */
    public void setNumero(final String numero) {
        DFStringValidador.validaIntervalo(numero, 1, 9, "Número do documento fiscal", true);
        if (numero != null && !numero.matches("[1-9][0-9]{0,8}")) {
            throw new IllegalStateException(String.format("Número do documento fiscal (%s) fora do padrao do XSD", numero));
        }
        this.numero = numero;
    }

    public String getCompetenciaEmissao() {
        return this.competenciaEmissao;
    }

    /**
     * Ano e mês da emissão da NF (AAAAMM)
     * <p>Tag {@code CompetEmis}.</p>
     */
    public void setCompetenciaEmissao(final String competenciaEmissao) {
        DFStringValidador.exatamente6N(competenciaEmissao, "Ano e mês da emissão da NF (AAAAMM)");
        this.competenciaEmissao = competenciaEmissao;
    }

    public String getHashConvenio115() {
        return this.hashConvenio115;
    }

    /**
     * Hash do registro no arquivo do convênio 115 Campo poderá ser exigido a critério da UF – campo 36 do arquivo
     * MESTRE DE DOCUMENTO FISCAL (Anexo Único, item 5 do Conv. 115/03)
     * <p>Tag {@code hash115}.</p>
     */
    public void setHashConvenio115(final String hashConvenio115) {
        DFStringValidador.isBase64(hashConvenio115, "Hash do registro do Convênio 115");
        this.hashConvenio115 = hashConvenio115;
    }

}
