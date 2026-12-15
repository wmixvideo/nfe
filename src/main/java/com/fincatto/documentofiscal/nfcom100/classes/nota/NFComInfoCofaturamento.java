package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Informações do Cofaturamento</h1>
 * Grupo {@code gCofat} da NFCom.
 */
@Root(name = "gCofat")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoCofaturamento extends DFBase {

    private static final long serialVersionUID = 3810464090168421201L;

    @Element(name = "chNFComLocal", required = false)
    private String chaveNFComLocal; // chNFComLocal

    @Element(name = "gNF", required = false)
    private NFComInfoNotaReferenciada notaReferenciada; // gNF

    public String getChaveNFComLocal() {
        return this.chaveNFComLocal;
    }

    /**
     * Chave de acesso da NFCom emitida pela Operadora Local
     * <p>Tag {@code chNFComLocal}.</p>
     */
    public void setChaveNFComLocal(final String chaveNFComLocal) {
        DFStringValidador.validaIntervalo(chaveNFComLocal, 44, 44, "Chave de acesso da NFCom emitida pela Operadora Local");
        this.chaveNFComLocal = chaveNFComLocal;
    }

    public NFComInfoNotaReferenciada getNotaReferenciada() {
        return this.notaReferenciada;
    }

    /**
     * Informação da NF modelo 21/22 referenciada
     * <p>Tag {@code gNF}.</p>
     */
    public void setNotaReferenciada(final NFComInfoNotaReferenciada notaReferenciada) {
        this.notaReferenciada = notaReferenciada;
    }

}
