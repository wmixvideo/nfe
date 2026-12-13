package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informações do Responsável Técnico pela emissão do DF-e</h1>
 * Grupo {@code gRespTec} da NFCom.
 */
@Root(name = "gRespTec")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComResponsavelTecnico extends DFBase {

    private static final long serialVersionUID = -2103352469004227937L;

    @Element(name = "CNPJ")
    private String cnpj; // CNPJ

    @Element(name = "xContato")
    private String contatoNome; // xContato

    @Element(name = "email")
    private String email; // email

    @Element(name = "fone")
    private String telefone; // fone

    @Element(name = "idCSRT", required = false)
    private String identificadorCSRT; // idCSRT

    @Element(name = "hashCSRT", required = false)
    private String hashCSRT; // hashCSRT

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ da pessoa jurídica responsável técnica pelo sistema utilizado na emissão do documento fiscal eletrônico
     * Informar o CNPJ da pessoa jurídica desenvolvedora do sistema utilizado na emissão do documento fiscal
     * eletrônico.
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do responsável técnico");
        this.cnpj = cnpj;
    }

    public String getContatoNome() {
        return this.contatoNome;
    }

    /**
     * Nome da pessoa a ser contatada Informar o nome da pessoa a ser contatada na empresa desenvolvedora do sistema
     * utilizado na emissão do documento fiscal eletrônico. No caso de pessoa física, informar o respectivo nome.
     * <p>Tag {@code xContato}.</p>
     */
    public void setContatoNome(final String contatoNome) {
        DFStringValidador.validaIntervalo(contatoNome, 2, 60, "Nome da pessoa a ser contatada");
        this.contatoNome = contatoNome;
    }

    public String getEmail() {
        return this.email;
    }

    /**
     * Email da pessoa jurídica a ser contatada
     * <p>Tag {@code email}.</p>
     */
    public void setEmail(final String email) {
        DFStringValidador.validaIntervalo(email, 1, 60, "Email da pessoa jurídica a ser contatada");
        this.email = DFStringValidador.email(email, "Email da pessoa jurídica a ser contatada");
    }

    public String getTelefone() {
        return this.telefone;
    }

    /**
     * Telefone da pessoa jurídica a ser contatada Preencher com o Código DDD + número do telefone.
     * <p>Tag {@code fone}.</p>
     */
    public void setTelefone(final String telefone) {
        DFStringValidador.validaIntervalo(telefone, 7, 12, "Telefone da pessoa jurídica a ser contatada", true);
        this.telefone = DFStringValidador.telefone(telefone, "Telefone da pessoa jurídica a ser contatada");
    }

    public String getIdentificadorCSRT() {
        return this.identificadorCSRT;
    }

    /**
     * Identificador do código de segurança do responsável técnico Identificador do CSRT utilizado para geração do
     * hash
     * <p>Tag {@code idCSRT}.</p>
     */
    public void setIdentificadorCSRT(final String identificadorCSRT) {
        DFStringValidador.validaIntervalo(identificadorCSRT, 3, 3, "Identificador do código de segurança do responsável técnico", true);
        this.identificadorCSRT = identificadorCSRT;
    }

    public String getHashCSRT() {
        return this.hashCSRT;
    }

    /**
     * Hash do token do código de segurança do responsável técnico O hashCSRT é o resultado das funções SHA-1 e
     * base64 do token CSRT fornecido pelo fisco + chave de acesso do DF-e. (Implementação em futura NT) Observação:
     * 28 caracteres são representados no schema como 20 bytes do tipo base64Binary
     * <p>Tag {@code hashCSRT}.</p>
     */
    public void setHashCSRT(final String hashCSRT) {
        DFStringValidador.isBase64(hashCSRT, "HASH CSRT em Responsavel tecnico");
        this.hashCSRT = hashCSRT;
    }

}
