package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

/**
 * Base dos grupos identificados por CNPJ ou CPF ({@code dest} e {@code autXML}).
 */
public abstract class AbstractNFComCnpjCpf extends DFBase {

    private static final long serialVersionUID = -1290485932619317620L;

    @Element(name = "CNPJ", required = false)
    private String cnpj; // CNPJ

    @Element(name = "CPF", required = false)
    private String cpf; // CPF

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
}
