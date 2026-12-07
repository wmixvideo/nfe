package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

import java.util.List;

/**
 * gPagAntecipado - Grupo de notas de antecipação de pagamento.
 */
public class NFNotaInfoItemPagamentoAntecipado extends DFBase {

    private static final long serialVersionUID = -4520937710846253318L;

    @ElementList(entry = "gRefNFe", inline = true)
    private List<ReferenciaNFe> referencias;

    public List<ReferenciaNFe> getReferencias() {
        return this.referencias;
    }

    public void setReferencias(final List<ReferenciaNFe> referencias) {
        DFListValidador.validaListaObrigatoria(referencias, 99, "Referencias de NF-e de Antecipacao de Pagamento");
        this.referencias = referencias;
    }

    /**
     * gRefNFe - Referência de nota de antecipação de pagamento.
     */
    public static class ReferenciaNFe extends DFBase {

        private static final long serialVersionUID = 6624013581793465046L;

        @Element(name = "refNFe")
        private String chaveAcesso;

        public ReferenciaNFe() {
        }

        public ReferenciaNFe(final String chaveAcesso) {
            this.setChaveAcesso(chaveAcesso);
        }

        public String getChaveAcesso() {
            return this.chaveAcesso;
        }

        public void setChaveAcesso(final String chaveAcesso) {
            DFStringValidador.exatamente44N(chaveAcesso, "Chave de Acesso da NF-e de Antecipacao de Pagamento");
            this.chaveAcesso = chaveAcesso;
        }
    }
}
