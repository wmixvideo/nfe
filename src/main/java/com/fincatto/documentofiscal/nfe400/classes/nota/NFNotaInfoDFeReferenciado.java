package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorReferenciaPerda;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

/**
 * VC01
 *
 * @author Edivaldo Merlo Stens
 */
public class NFNotaInfoDFeReferenciado extends DFBase {

    private static final long serialVersionUID = -2776137091542174568L;

    @Element(required = true)
    private String chaveAcesso; // VC02

    @Element(required = false)
    private Integer nItem; // VC03

    @Element(name = "indRefPerda", required = false)
    private NFIndicadorReferenciaPerda indicadorReferenciaPerda; // VC04

    public String getChaveAcesso() {
        return chaveAcesso;
    }

    public void setChaveAcesso(String chaveAcesso) {
        DFStringValidador.exatamente44(chaveAcesso, "Chave de Acesso");
        this.chaveAcesso = chaveAcesso;
    }

    public Integer getNItem() {
        return nItem;
    }

    public void setNItem(Integer nItem) {
        this.nItem = nItem;
    }

    public NFIndicadorReferenciaPerda getIndicadorReferenciaPerda() {
        return indicadorReferenciaPerda;
    }

    /**
     * VC04 - Indicador do tributo a ser estornado do DF-e referenciado (NT 2025.002 v1.60).
     */
    public void setIndicadorReferenciaPerda(NFIndicadorReferenciaPerda indicadorReferenciaPerda) {
        this.indicadorReferenciaPerda = indicadorReferenciaPerda;
    }

}
