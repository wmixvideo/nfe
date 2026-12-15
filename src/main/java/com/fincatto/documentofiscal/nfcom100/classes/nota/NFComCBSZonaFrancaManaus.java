package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de operações em áreas incentivadas (ALC/ZFM) - CBS (alíquota zero) Grupo de informações para identificação de operações em áreas incentivadas (ALC/ZFM) com alíquota zero da CBS, conforme arts. 451 e 466 da LC 214/2025, quando fornecedor e destinatário estiverem nessas áreas, distinguindo a existência de processo aprovado na Suframa.</h1>
 * Grupo {@code gALCZFMCBS} da NFCom.
 */
@Root(name = "gALCZFMCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComCBSZonaFrancaManaus extends DFBase {

    private static final long serialVersionUID = -639850805346230416L;

    @Element(name = "pAliqEfetRegCBS")
    private String aliquotaEfetivaRegularCBS; // pAliqEfetRegCBS

    @Element(name = "vTribRegCBS")
    private String valorTributoRegularCBS; // vTribRegCBS

    public String getAliquotaEfetivaRegularCBS() {
        return this.aliquotaEfetivaRegularCBS;
    }

    /**
     * Percentual efetivo sem a redução Alíquota efetiva de referência da CBS aplicável à operação fora de áreas ou
     * regimes incentivados.
     * <p>Tag {@code pAliqEfetRegCBS}.</p>
     */
    public void setAliquotaEfetivaRegularCBS(final BigDecimal aliquotaEfetivaRegularCBS) {
        this.aliquotaEfetivaRegularCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaEfetivaRegularCBS, "Percentual efetivo sem a redução");
    }

    public String getValorTributoRegularCBS() {
        return this.valorTributoRegularCBS;
    }

    /**
     * Valor efetivo sem a redução Valor da CBS calculado para a operação fora de áreas ou regimes incentivado
     * <p>Tag {@code vTribRegCBS}.</p>
     */
    public void setValorTributoRegularCBS(final BigDecimal valorTributoRegularCBS) {
        this.valorTributoRegularCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorTributoRegularCBS, "Valor efetivo sem a redução");
    }

}
