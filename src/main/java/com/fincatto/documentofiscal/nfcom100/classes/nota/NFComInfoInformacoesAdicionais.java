package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.util.List;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informações Adicionais</h1>
 * Grupo {@code infAdic} da NFCom.
 */
@Root(name = "infAdic")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoInformacoesAdicionais extends DFBase {

    private static final long serialVersionUID = 2150428238520404600L;

    @Element(name = "infAdFisco", required = false)
    private String informacoesAdicionaisFisco; // infAdFisco

    @ElementList(entry = "infCpl", inline = true, required = false)
    private List<String> informacoesComplementares; // infCpl

    public String getInformacoesAdicionaisFisco() {
        return this.informacoesAdicionaisFisco;
    }

    /**
     * Informações adicionais de interesse do Fisco Norma referenciada, informações complementares, etc
     * <p>Tag {@code infAdFisco}.</p>
     */
    public void setInformacoesAdicionaisFisco(final String informacoesAdicionaisFisco) {
        DFStringValidador.validaIntervalo(informacoesAdicionaisFisco, 1, 2000, "Informações adicionais de interesse do Fisco");
        this.informacoesAdicionaisFisco = informacoesAdicionaisFisco;
    }

    public List<String> getInformacoesComplementares() {
        return this.informacoesComplementares;
    }

    /**
     * Informações complementares de interesse do Contribuinte
     * Maximo de 5 ocorrencias.
     * <p>Tag {@code infCpl}.</p>
     */
    public void setInformacoesComplementares(final List<String> informacoesComplementares) {
        this.informacoesComplementares = DFListValidador.validaListaNaoObrigatoria(informacoesComplementares, 5, "Informações complementares");
    }

}
