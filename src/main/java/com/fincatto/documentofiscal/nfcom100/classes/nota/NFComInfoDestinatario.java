package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComIndicadorIEDestinatario;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Identificação do destinatário / assinante</h1>
 * Grupo {@code dest} da NFCom.
 */
@Root(name = "dest")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoDestinatario extends DFBase {

    private static final long serialVersionUID = 762994780787819945L;

    @Element(name = "xNome")
    private String razaoSocial; // xNome

    @Element(name = "CNPJ", required = false)
    private String cnpj; // CNPJ

    @Element(name = "CPF", required = false)
    private String cpf; // CPF

    @Element(name = "idOutros", required = false)
    private String identificacaoOutros; // idOutros

    @Element(name = "indIEDest")
    private NFComIndicadorIEDestinatario indicadorIEDestinatario; // indIEDest

    @Element(name = "IE", required = false)
    private String inscricaoEstadual; // IE

    @Element(name = "IM", required = false)
    private String inscricaoMunicipal; // IM

    @Element(name = "enderDest")
    private NFComEnderecoDestinatario endereco; // enderDest

    public String getRazaoSocial() {
        return this.razaoSocial;
    }

    /**
     * Razão social ou Nome do destinatário
     * <p>Tag {@code xNome}.</p>
     */
    public void setRazaoSocial(final String razaoSocial) {
        DFStringValidador.validaIntervalo(razaoSocial, 2, 60, "Razão social ou Nome do destinatário");
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * Número do CNPJ Informar os zeros não significativos.
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "Número do CNPJ");
        this.cnpj = cnpj;
    }

    public String getCpf() {
        return this.cpf;
    }

    /**
     * Número do CPF Informar os zeros não significativos.
     * <p>Tag {@code CPF}.</p>
     */
    public void setCpf(final String cpf) {
        DFStringValidador.cpf(cpf, "Número do CPF");
        this.cpf = cpf;
    }

    public String getIdentificacaoOutros() {
        return this.identificacaoOutros;
    }

    /**
     * Identificação do destinatário outros Identificação do destinatário não obrigado a inscrição do CPF tais como
     * estrangeiro, indígena e quilombola; Em caso de não contar CPF do assinante, informar o RG
     * <p>Tag {@code idOutros}.</p>
     */
    public void setIdentificacaoOutros(final String identificacaoOutros) {
        DFStringValidador.validaIntervalo(identificacaoOutros, 2, 20, "Identificação do destinatário outros");
        this.identificacaoOutros = identificacaoOutros;
    }

    public NFComIndicadorIEDestinatario getIndicadorIEDestinatario() {
        return this.indicadorIEDestinatario;
    }

    /**
     * Indicador da IE do Destinatário 1 - Contribuinte ICMS (informar a IE do destinatário); 2 - Contribuinte isento
     * de Inscrição no cadastro de Contribuintes do ICMS; 9 - Não Contribuinte, que pode ou não possuir Inscrição
     * Estadual no Cadastro de Contribuintes do ICMS. Nota: No caso de Contribuinte Isento de Inscrição (indIEDest=2)
     * informar a tag IE do destinatário com o literal ISENTO.
     * <p>Tag {@code indIEDest}.</p>
     */
    public void setIndicadorIEDestinatario(final NFComIndicadorIEDestinatario indicadorIEDestinatario) {
        this.indicadorIEDestinatario = indicadorIEDestinatario;
    }

    public String getInscricaoEstadual() {
        return this.inscricaoEstadual;
    }

    /**
     * Inscrição Estadual do destinatário
     * <p>Tag {@code IE}.</p>
     */
    public void setInscricaoEstadual(final String inscricaoEstadual) {
        DFStringValidador.validaIntervalo(inscricaoEstadual, 1, 14, "Inscrição Estadual do destinatário");
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getInscricaoMunicipal() {
        return this.inscricaoMunicipal;
    }

    /**
     * Inscrição Municipal
     * <p>Tag {@code IM}.</p>
     */
    public void setInscricaoMunicipal(final String inscricaoMunicipal) {
        DFStringValidador.validaIntervalo(inscricaoMunicipal, 1, 15, "Inscrição Municipal");
        this.inscricaoMunicipal = inscricaoMunicipal;
    }

    public NFComEnderecoDestinatario getEndereco() {
        return this.endereco;
    }

    /**
     * Endereço do destinatário / assinante
     * <p>Tag {@code enderDest}.</p>
     */
    public void setEndereco(final NFComEnderecoDestinatario endereco) {
        this.endereco = endereco;
    }

}
