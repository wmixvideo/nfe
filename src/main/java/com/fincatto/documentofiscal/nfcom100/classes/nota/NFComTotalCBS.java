package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totalização da CBS</h1>
 * Grupo {@code gCBS} da NFCom.
 */
@Root(name = "gCBS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalCBS extends DFBase {

    private static final long serialVersionUID = -2493437563167912143L;

    @Element(name = "vDif")
    private String valorDiferimento; // vDif

    @Element(name = "vDevTrib")
    private String valorDevolucaoTributo; // vDevTrib

    @Element(name = "vCBS")
    private String valorCBS; // vCBS

    public String getValorDiferimento() {
        return this.valorDiferimento;
    }

    /**
     * Total do Diferimento
     * <p>Tag {@code vDif}.</p>
     */
    public void setValorDiferimento(final BigDecimal valorDiferimento) {
        this.valorDiferimento = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDiferimento, "Total do Diferimento");
    }

    public String getValorDevolucaoTributo() {
        return this.valorDevolucaoTributo;
    }

    /**
     * Total de devoluções de tributos
     * <p>Tag {@code vDevTrib}.</p>
     */
    public void setValorDevolucaoTributo(final BigDecimal valorDevolucaoTributo) {
        this.valorDevolucaoTributo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDevolucaoTributo, "Total de devoluções de tributos");
    }

    public String getValorCBS() {
        return this.valorCBS;
    }

    /**
     * Valor total da CBS
     * <p>Tag {@code vCBS}.</p>
     */
    public void setValorCBS(final BigDecimal valorCBS) {
        this.valorCBS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBS, "Valor total da CBS");
    }

}
