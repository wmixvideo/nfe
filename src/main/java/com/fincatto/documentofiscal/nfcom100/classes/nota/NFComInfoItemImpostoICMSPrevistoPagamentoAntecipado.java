package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo utilizado exclusivamente na determinação da BC de IBS e CBS em cenários específicos de pagamento antecipado informar nas hipóteses: - tpPagAnt = 1 - Pagamento Antecipado - tpOperGov = 4-Recebimento do pagamento com fornecimento posterior.</h1>
 * Grupo {@code gICMSPrevistoPagtoAntecip} da NFCom.
 */
@Root(name = "gICMSPrevistoPagtoAntecip")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado extends DFBase {

    private static final long serialVersionUID = 2456876511893661038L;

    @Element(name = "vICMSPrevisto")
    private String valorICMSPrevisto; // vICMSPrevisto

    public String getValorICMSPrevisto() {
        return this.valorICMSPrevisto;
    }

    /**
     * Valor do ICMS a incidir no momento do fornecimento futuro. Observação: Em cenários onde não há valor de ICMS
     * devido, informar 0.
     * <p>Tag {@code vICMSPrevisto}.</p>
     */
    public void setValorICMSPrevisto(final BigDecimal valorICMSPrevisto) {
        this.valorICMSPrevisto = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMSPrevisto, "Valor do ICMS");
    }

}
