package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totalização do IBS de competência Municipal</h1>
 * Grupo {@code gIBSMun} da NFCom.
 */
@Root(name = "gIBSMun")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalIBSMunicipio extends DFBase {

    private static final long serialVersionUID = -5897027161173567L;

    @Element(name = "vDif")
    private String valorDiferimento; // vDif

    @Element(name = "vDevTrib")
    private String valorDevolucaoTributo; // vDevTrib

    @Element(name = "vIBSMun")
    private String valorIBSMunicipio; // vIBSMun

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

    public String getValorIBSMunicipio() {
        return this.valorIBSMunicipio;
    }

    /**
     * Valor total do IBS Municipal
     * <p>Tag {@code vIBSMun}.</p>
     */
    public void setValorIBSMunicipio(final BigDecimal valorIBSMunicipio) {
        this.valorIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSMunicipio, "Valor total do IBS Municipal");
    }

}
