package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Endereço do destinatário / assinante</h1>
 * Grupo {@code enderDest} da NFCom.
 */
@Root(name = "enderDest")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComEnderecoDestinatario extends DFBase {

    private static final long serialVersionUID = 3368699741657368103L;

    @Element(name = "xLgr")
    private String logradouro; // xLgr

    @Element(name = "nro")
    private String numero; // nro

    @Element(name = "xCpl", required = false)
    private String complemento; // xCpl

    @Element(name = "xBairro")
    private String bairro; // xBairro

    @Element(name = "cMun")
    private String codigoMunicipio; // cMun

    @Element(name = "xMun")
    private String descricaoMunicipio; // xMun

    @Element(name = "CEP")
    private String cep; // CEP

    @Element(name = "UF")
    private String uf; // UF

    @Element(name = "cPais", required = false)
    private String codigoPais; // cPais

    @Element(name = "xPais", required = false)
    private String descricaoPais; // xPais

    @Element(name = "fone", required = false)
    private String telefone; // fone

    @Element(name = "email", required = false)
    private String email; // email

    public String getLogradouro() {
        return this.logradouro;
    }

    /**
     * Logradouro
     * <p>Tag {@code xLgr}.</p>
     */
    public void setLogradouro(final String logradouro) {
        DFStringValidador.validaIntervalo(logradouro, 2, 60, "Logradouro");
        this.logradouro = logradouro;
    }

    public String getNumero() {
        return this.numero;
    }

    /**
     * Número
     * <p>Tag {@code nro}.</p>
     */
    public void setNumero(final String numero) {
        DFStringValidador.validaIntervalo(numero, 1, 60, "Número");
        this.numero = numero;
    }

    public String getComplemento() {
        return this.complemento;
    }

    /**
     * Complemento
     * <p>Tag {@code xCpl}.</p>
     */
    public void setComplemento(final String complemento) {
        DFStringValidador.validaIntervalo(complemento, 1, 60, "Complemento");
        this.complemento = complemento;
    }

    public String getBairro() {
        return this.bairro;
    }

    /**
     * Bairro
     * <p>Tag {@code xBairro}.</p>
     */
    public void setBairro(final String bairro) {
        DFStringValidador.validaIntervalo(bairro, 2, 60, "Bairro");
        this.bairro = bairro;
    }

    public String getCodigoMunicipio() {
        return this.codigoMunicipio;
    }

    /**
     * Código do município (utilizar a tabela do IBGE)
     * <p>Tag {@code cMun}.</p>
     */
    public void setCodigoMunicipio(final String codigoMunicipio) {
        DFStringValidador.validaIntervalo(codigoMunicipio, 7, 7, "Código do município (utilizar a tabela do IBGE)", true);
        this.codigoMunicipio = codigoMunicipio;
    }

    public String getDescricaoMunicipio() {
        return this.descricaoMunicipio;
    }

    /**
     * Nome do município
     * <p>Tag {@code xMun}.</p>
     */
    public void setDescricaoMunicipio(final String descricaoMunicipio) {
        DFStringValidador.validaIntervalo(descricaoMunicipio, 2, 60, "Nome do município");
        this.descricaoMunicipio = descricaoMunicipio;
    }

    public String getCep() {
        return this.cep;
    }

    /**
     * CEP Informar zeros não significativos
     * <p>Tag {@code CEP}.</p>
     */
    public void setCep(final String cep) {
        DFStringValidador.validaIntervalo(cep, 8, 8, "CEP", true);
        this.cep = cep;
    }

    public String getUf() {
        return this.uf;
    }

    /**
     * Sigla da UF
     * Valores aceitos pelo XSD: AC, AL, AM, AP, BA, CE, DF, ES, GO, MA, MG, MS, MT, PA, PB, PE, PI, PR, RJ, RN, RO, RR, RS, SC, SE, SP, TO, EX
     * <p>Tag {@code UF}.</p>
     */
    public void setUf(final String uf) {
        DFStringValidador.validaIntervalo(uf, 2, 2, "Sigla da UF");
        this.uf = uf;
    }

    public String getCodigoPais() {
        return this.codigoPais;
    }

    /**
     * Código do país Utilizar a tabela do BACEN
     * <p>Tag {@code cPais}.</p>
     */
    public void setCodigoPais(final String codigoPais) {
        DFStringValidador.validaIntervalo(codigoPais, 1, 4, "Código do país", true);
        this.codigoPais = codigoPais;
    }

    public String getDescricaoPais() {
        return this.descricaoPais;
    }

    /**
     * Nome do país
     * <p>Tag {@code xPais}.</p>
     */
    public void setDescricaoPais(final String descricaoPais) {
        DFStringValidador.validaIntervalo(descricaoPais, 2, 60, "Nome do país");
        this.descricaoPais = descricaoPais;
    }

    public String getTelefone() {
        return this.telefone;
    }

    /**
     * Telefone
     * <p>Tag {@code fone}.</p>
     */
    public void setTelefone(final String telefone) {
        DFStringValidador.validaIntervalo(telefone, 7, 12, "Telefone", true);
        this.telefone = DFStringValidador.telefone(telefone, "Telefone");
    }

    public String getEmail() {
        return this.email;
    }

    /**
     * Endereço de E-mail
     * <p>Tag {@code email}.</p>
     */
    public void setEmail(final String email) {
        DFStringValidador.validaIntervalo(email, 1, 60, "Endereço de E-mail");
        this.email = DFStringValidador.email(email, "Endereço de E-mail");
    }

}
