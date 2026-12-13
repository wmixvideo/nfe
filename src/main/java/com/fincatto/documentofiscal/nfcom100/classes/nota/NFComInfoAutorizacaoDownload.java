package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Autorizados para download do XML do DF-e Informar CNPJ ou CPF. Preencher os zeros não significativos.</h1>
 * Grupo {@code autXML} da NFCom.
 */
@Root(name = "autXML")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoAutorizacaoDownload extends DFBase {

    private static final long serialVersionUID = 2873603700183875722L;

    @Element(name = "CNPJ", required = false)
    private String cnpj; // CNPJ

    @Element(name = "CPF", required = false)
    private String cpf; // CPF

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ do autorizado Informar zeros não significativos
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do autorizado");
        this.cnpj = cnpj;
    }

    public String getCpf() {
        return this.cpf;
    }

    /**
     * CPF do autorizado Informar zeros não significativos
     * <p>Tag {@code CPF}.</p>
     */
    public void setCpf(final String cpf) {
        DFStringValidador.cpf(cpf, "CPF do autorizado");
        this.cpf = cpf;
    }

}
