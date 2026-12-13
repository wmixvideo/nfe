package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoProcesso;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo identificador do Processo</h1>
 * Grupo {@code gProc} da NFCom.
 */
@Root(name = "gProc")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemProcesso extends DFBase {

    private static final long serialVersionUID = -1399667394179590890L;

    @Element(name = "tpProc")
    private NFComTipoProcesso tipoProcesso; // tpProc

    @Element(name = "nProcesso")
    private String numeroProcesso; // nProcesso

    public NFComTipoProcesso getTipoProcesso() {
        return this.tipoProcesso;
    }

    /**
     * Tipo de Processo 0 - SEFAZ; 1 - Justiça Federal; 2 - Justiça Estadual
     * <p>Tag {@code tpProc}.</p>
     */
    public void setTipoProcesso(final NFComTipoProcesso tipoProcesso) {
        this.tipoProcesso = tipoProcesso;
    }

    public String getNumeroProcesso() {
        return this.numeroProcesso;
    }

    /**
     * Número do Processo
     * <p>Tag {@code nProcesso}.</p>
     */
    public void setNumeroProcesso(final String numeroProcesso) {
        DFStringValidador.validaIntervalo(numeroProcesso, 1, 60, "Número do Processo");
        this.numeroProcesso = numeroProcesso;
    }

}
