package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

/**
 * gIdentificacaoAdicional - Grupo de Identificação Adicional (emitente e destinatário).
 * Informar CPF ou CNPJ, nunca os dois.
 */
public class NFNotaInfoIdentificacaoAdicional extends DFBase {

    private static final long serialVersionUID = 4730268914356318221L;

    @Element(name = "CPFAdicional", required = false)
    private String cpf;

    @Element(name = "CNPJAdicional", required = false)
    private String cnpj;

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(final String cpf) {
        if (this.cnpj != null && cpf != null) {
            throw new IllegalStateException("Nao pode setar CPF adicional caso CNPJ adicional esteja setado");
        }
        DFStringValidador.cpf(cpf);
        this.cpf = cpf;
    }

    public String getCnpj() {
        return this.cnpj;
    }

    public void setCnpj(final String cnpj) {
        if (this.cpf != null && cnpj != null) {
            throw new IllegalStateException("Nao pode setar CNPJ adicional caso CPF adicional esteja setado");
        }
        DFStringValidador.cnpj(cnpj);
        this.cnpj = cnpj;
    }
}
