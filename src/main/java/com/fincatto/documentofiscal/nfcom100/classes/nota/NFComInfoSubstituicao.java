package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComMotivoSubstituicao;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações da substituição</h1>
 * Grupo {@code gSub} da NFCom.
 */
@Root(name = "gSub")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoSubstituicao extends DFBase {

    private static final long serialVersionUID = 2974001178174894735L;

    @Element(name = "chNFCom", required = false)
    private String chaveNFCom; // chNFCom

    @Element(name = "gNF", required = false)
    private NFComInfoNotaReferenciada notaReferenciada; // gNF

    @Element(name = "motSub")
    private NFComMotivoSubstituicao motivoSubstituicao; // motSub

    public String getChaveNFCom() {
        return this.chaveNFCom;
    }

    /**
     * Chave de acesso da NFCom original
     * <p>Tag {@code chNFCom}.</p>
     */
    public void setChaveNFCom(final String chaveNFCom) {
        DFStringValidador.validaIntervalo(chaveNFCom, 44, 44, "Chave de acesso da NFCom original");
        this.chaveNFCom = chaveNFCom;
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

    public NFComMotivoSubstituicao getMotivoSubstituicao() {
        return this.motivoSubstituicao;
    }

    /**
     * Motivo da substituição 01 – Erro de Preço 02 – Erro Cadastral 03 – Decisão Judicial 04 - Erro de Tributação 05
     * - Descontinuidade do Serviço 06 - Regime Especial
     * <p>Tag {@code motSub}.</p>
     */
    public void setMotivoSubstituicao(final NFComMotivoSubstituicao motivoSubstituicao) {
        this.motivoSubstituicao = motivoSubstituicao;
    }

}
