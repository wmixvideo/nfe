package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorTributoEstornoPerda;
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
    private NFIndicadorTributoEstornoPerda indicadorTributoEstornoPerda;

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

    public NFIndicadorTributoEstornoPerda getIndicadorTributoEstornoPerda() {
        return indicadorTributoEstornoPerda;
    }

    public void setIndicadorTributoEstornoPerda(NFIndicadorTributoEstornoPerda indicadorTributoEstornoPerda) {
        this.indicadorTributoEstornoPerda = indicadorTributoEstornoPerda;
    }

}
