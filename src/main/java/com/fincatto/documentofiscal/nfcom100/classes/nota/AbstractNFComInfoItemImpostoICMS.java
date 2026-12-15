package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import org.simpleframework.xml.Element;

import java.util.Arrays;

/**
 * Base dos grupos de ICMS do item da NFCom: o CST, restrito aos valores que o XSD aceita em cada grupo.
 */
public abstract class AbstractNFComInfoItemImpostoICMS extends DFBase {

    private static final long serialVersionUID = -5268316604938409367L;

    private final String grupo;
    private final NFComSituacaoTributariaICMS[] situacoesTributariasAceitas;

    @Element(name = "CST")
    private NFComSituacaoTributariaICMS situacaoTributaria; // CST

    protected AbstractNFComInfoItemImpostoICMS(final String grupo, final NFComSituacaoTributariaICMS... situacoesTributariasAceitas) {
        this.grupo = grupo;
        this.situacoesTributariasAceitas = situacoesTributariasAceitas;
    }

    public NFComSituacaoTributariaICMS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * Classificação Tributária do serviço. Os valores aceitos dependem do grupo (ver a classe de cada grupo).
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaICMS situacaoTributaria) {
        if (situacaoTributaria == null || !Arrays.asList(this.situacoesTributariasAceitas).contains(situacaoTributaria)) {
            throw new IllegalStateException("Situacao tributaria invalida no grupo " + this.grupo + ": " + situacaoTributaria);
        }
        this.situacaoTributaria = situacaoTributaria;
    }
}
