package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Endereço do destinatário / assinante</h1>
 * Grupo {@code enderDest} da NFCom: os campos do {@link NFComEndereco} mais o país.
 */
@Root(name = "enderDest")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"xLgr", "nro", "xCpl", "xBairro", "cMun", "xMun", "CEP", "UF", "cPais", "xPais", "fone", "email"})
public class NFComEnderecoDestinatario extends NFComEndereco {

    private static final long serialVersionUID = 3368699741657368103L;

    @Element(name = "cPais", required = false)
    private String codigoPais; // cPais

    @Element(name = "xPais", required = false)
    private String descricaoPais; // xPais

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
}
