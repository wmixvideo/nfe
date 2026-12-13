package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do Faturamento Centralizado</h1>
 * Grupo {@code gFatCentral} da NFCom.
 */
@Root(name = "gFatCentral")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoFaturamentoCentralizado extends DFBase {

    private static final long serialVersionUID = -2471422249202095083L;

    @Element(name = "CNPJ")
    private String cnpj; // CNPJ

    @Element(name = "cUF")
    private DFUnidadeFederativa codigoUF; // cUF

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ do Emitente centralizador Informar o CNPJ do emitente do Documento Fiscal
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do Emitente centralizador");
        this.cnpj = cnpj;
    }

    public DFUnidadeFederativa getCodigoUF() {
        return this.codigoUF;
    }

    /**
     * Código da UF do emitente centralizador Código da UF do emitente do Documento Fiscal. Utilizar a Tabela do IBGE
     * de código de unidades da federação.
     * <p>Tag {@code cUF}.</p>
     */
    public void setCodigoUF(final DFUnidadeFederativa codigoUF) {
        this.codigoUF = codigoUF;
    }

}
