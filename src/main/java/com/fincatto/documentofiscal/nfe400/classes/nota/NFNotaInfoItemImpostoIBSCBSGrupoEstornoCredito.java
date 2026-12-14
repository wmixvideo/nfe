package com.fincatto.documentofiscal.nfe400.classes.nota;

import org.simpleframework.xml.Element;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * UB116 - gEstornoCred - Estorno de crédito do item (tipo TEstornoCred_NFe).
 * Acrescenta o dPerda, que só existe no grupo do item; o grupo de totais (W59e) usa {@link NFNotaInfoIBSCBSGrupoEstornoCredito}.
 */
public class NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito extends NFNotaInfoIBSCBSGrupoEstornoCredito {

    private static final long serialVersionUID = 7139542180635427781L;

    /**
     * dPerda - Data (atual ou retroativa) da ocorrência do perecimento, perda, roubo ou furto (AAAA-MM-DD)
     */
    @Element(name = "dPerda", required = false)
    private LocalDate dataPerda;

    public LocalDate getDataPerda() {
        return this.dataPerda;
    }

    public void setDataPerda(final LocalDate dataPerda) {
        this.dataPerda = dataPerda;
    }

    static NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito de(final NFNotaInfoIBSCBSGrupoEstornoCredito grupo) {
        if (grupo == null || grupo instanceof NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito) {
            return (NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito) grupo;
        }
        final NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito item = new NFNotaInfoItemImpostoIBSCBSGrupoEstornoCredito();
        if (grupo.getValorIbsEstornado() != null) {
            item.setValorIbsEstornado(new BigDecimal(grupo.getValorIbsEstornado()));
        }
        if (grupo.getValorCbsEstornado() != null) {
            item.setValorCbsEstornado(new BigDecimal(grupo.getValorCbsEstornado()));
        }
        return item;
    }
}
