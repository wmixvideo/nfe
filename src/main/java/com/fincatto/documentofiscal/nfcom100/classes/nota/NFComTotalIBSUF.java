package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Totalização do IBS de competência da UF</h1>
 * Grupo {@code gIBSUF} da NFCom.
 */
@Root(name = "gIBSUF")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComTotalIBSUF extends DFBase {

    private static final long serialVersionUID = -4106605018147042668L;

    @Element(name = "vDif")
    private String valorDiferimento; // vDif

    @Element(name = "vDevTrib")
    private String valorDevolucaoTributo; // vDevTrib

    @Element(name = "vIBSUF")
    private String valorIBSUF; // vIBSUF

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

    public String getValorIBSUF() {
        return this.valorIBSUF;
    }

    /**
     * Valor total do IBS Estadual
     * <p>Tag {@code vIBSUF}.</p>
     */
    public void setValorIBSUF(final BigDecimal valorIBSUF) {
        this.valorIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSUF, "Valor total do IBS Estadual");
    }

}
