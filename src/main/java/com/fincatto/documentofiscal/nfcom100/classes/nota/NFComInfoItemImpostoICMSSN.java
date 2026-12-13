package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Simples Nacional</h1>
 * Grupo {@code ICMSSN} da NFCom.
 */
@Root(name = "ICMSSN")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMSSN extends DFBase {

    private static final long serialVersionUID = -3553337822875757574L;

    @Element(name = "CST")
    private NFComSituacaoTributariaICMS situacaoTributaria; // CST

    @Element(name = "indSN")
    private String indicadorSimplesNacional; // indSN

    public NFComSituacaoTributariaICMS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * Classificação Tributária do Serviço 90 - Outros SN
     * Valores aceitos pelo XSD: 90
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (!NFComSituacaoTributariaICMS.CST_90.equals(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo ICMSSN: " + situacaoTributaria);
        }
        this.situacaoTributaria = situacaoTributaria;
    }

    public String getIndicadorSimplesNacional() {
        return this.indicadorSimplesNacional;
    }

    /**
     * Indica se o contribuinte é Simples Nacional 1=Sim
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indSN}.</p>
     */
    public void setIndicadorSimplesNacional(final String indicadorSimplesNacional) {
        DFStringValidador.validaIntervalo(indicadorSimplesNacional, 1, 1, "Indica se o contribuinte é Simples Nacional 1=Sim");
        this.indicadorSimplesNacional = indicadorSimplesNacional;
    }

}
