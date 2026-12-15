package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Tributação da CBS</h1>
 * Grupo {@code gCBS} da NFCom.
 */
@Root(name = "gCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"pCBS", "gDif", "gDevTrib", "gRed", "gALCZFMCBS", "vCBS"})
public class NFComCBS extends AbstractNFComTributoIBSCBS {

    private static final long serialVersionUID = -2057971453186989449L;

    @Element(name = "pCBS")
    private String aliquotaCBS; // pCBS

    @Element(name = "gALCZFMCBS", required = false)
    private NFComCBSZonaFrancaManaus cbsZonaFrancaManaus; // gALCZFMCBS

    @Element(name = "vCBS")
    private String valorCBS; // vCBS

    public String getAliquotaCBS() {
        return this.aliquotaCBS;
    }

    /**
     * Aliquota da CBS (em percentual)
     * <p>Tag {@code pCBS}.</p>
     */
    public void setAliquotaCBS(final BigDecimal aliquotaCBS) {
        this.aliquotaCBS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaCBS, "Aliquota da CBS (em percentual)");
    }

    public NFComCBSZonaFrancaManaus getCbsZonaFrancaManaus() {
        return this.cbsZonaFrancaManaus;
    }

    /**
     * Grupo de operações em áreas incentivadas (ALC/ZFM) - CBS (alíquota zero) Grupo de informações para
     * identificação de operações em áreas incentivadas (ALC/ZFM) com alíquota zero da CBS, conforme arts. 451 e 466
     * da LC 214/2025, quando fornecedor e destinatário estiverem nessas áreas, distinguindo a existência de processo
     * aprovado na Suframa.
     * <p>Tag {@code gALCZFMCBS}.</p>
     */
    public void setCbsZonaFrancaManaus(final NFComCBSZonaFrancaManaus cbsZonaFrancaManaus) {
        this.cbsZonaFrancaManaus = cbsZonaFrancaManaus;
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor da CBS
     * <p>Tag {@code vCBS}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor da CBS");
    }

}
