package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informações do ICMS de partilha com a UF destinatária</h1>
 * Grupo {@code ICMSUFDest} da NFCom.
 */
@Root(name = "ICMSUFDest")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoICMSUFDestino extends DFBase {

    private static final long serialVersionUID = -863169951017072769L;

    @Element(name = "vBCUFDest")
    private String valorBaseCalculoDestino; // vBCUFDest

    @Element(name = "pFCPUFDest")
    private String percentualFundoCombatePobrezaDestino; // pFCPUFDest

    @Element(name = "pICMSUFDest")
    private String aliquotaInternaDestino; // pICMSUFDest

    @Element(name = "vFCPUFDest")
    private String valorFundoCombatePobrezaDestino; // vFCPUFDest

    @Element(name = "vICMSUFDest")
    private String valorICMSDestino; // vICMSUFDest

    @Element(name = "vICMSUFEmi")
    private String valorICMSEmitente; // vICMSUFEmi

    @Element(name = "cBenefUFDest", required = false)
    private String codigoBeneficioFiscalDestino; // cBenefUFDest

    @Attribute(name = "cUFDest")
    private DFUnidadeFederativa codigoUFDestino; // cUFDest

    public String getValorBaseCalculoDestino() {
        return this.valorBaseCalculoDestino;
    }

    /**
     * Valor da BC do ICMS na UF de destino
     * <p>Tag {@code vBCUFDest}.</p>
     */
    public void setValorBaseCalculoDestino(final BigDecimal valorBaseCalculoDestino) {
        this.valorBaseCalculoDestino = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculoDestino, "Valor da BC do ICMS na UF de destino");
    }

    public String getPercentualFundoCombatePobrezaDestino() {
        return this.percentualFundoCombatePobrezaDestino;
    }

    /**
     * Percentual do ICMS relativo ao Fundo de Combate à pobreza (FCP) na UF de destino Alíquota adotada nas
     * operações internas na UF do destinatário
     * <p>Tag {@code pFCPUFDest}.</p>
     */
    public void setPercentualFundoCombatePobrezaDestino(final BigDecimal percentualFundoCombatePobrezaDestino) {
        this.percentualFundoCombatePobrezaDestino = DFBigDecimalValidador.tamanho5Com2CasasDecimais(percentualFundoCombatePobrezaDestino, "Percentual do ICMS relativo ao Fundo de Combate à pobreza (FCP) na UF de destino");
    }

    public String getAliquotaInternaDestino() {
        return this.aliquotaInternaDestino;
    }

    /**
     * Alíquota interna da UF de destino Alíquota adotada nas operações internas na UF do destinatário
     * <p>Tag {@code pICMSUFDest}.</p>
     */
    public void setAliquotaInternaDestino(final BigDecimal aliquotaInternaDestino) {
        this.aliquotaInternaDestino = DFBigDecimalValidador.tamanho5Com2CasasDecimais(aliquotaInternaDestino, "Alíquota interna da UF de destino");
    }

    public String getValorFundoCombatePobrezaDestino() {
        return this.valorFundoCombatePobrezaDestino;
    }

    /**
     * Valor do ICMS relativo ao Fundo de Combate á Pobreza (FCP) da UF de destino
     * <p>Tag {@code vFCPUFDest}.</p>
     */
    public void setValorFundoCombatePobrezaDestino(final BigDecimal valorFundoCombatePobrezaDestino) {
        this.valorFundoCombatePobrezaDestino = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorFundoCombatePobrezaDestino, "Valor do ICMS relativo ao Fundo de Combate á Pobreza (FCP) da UF de destino");
    }

    public String getValorICMSDestino() {
        return this.valorICMSDestino;
    }

    /**
     * Valor do ICMS de partilha para a UF de destino
     * <p>Tag {@code vICMSUFDest}.</p>
     */
    public void setValorICMSDestino(final BigDecimal valorICMSDestino) {
        this.valorICMSDestino = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMSDestino, "Valor do ICMS de partilha para a UF de destino");
    }

    public String getValorICMSEmitente() {
        return this.valorICMSEmitente;
    }

    /**
     * Valor do ICMS de partilha para a UF de emissão
     * <p>Tag {@code vICMSUFEmi}.</p>
     */
    public void setValorICMSEmitente(final BigDecimal valorICMSEmitente) {
        this.valorICMSEmitente = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorICMSEmitente, "Valor do ICMS de partilha para a UF de emissão");
    }

    public String getCodigoBeneficioFiscalDestino() {
        return this.codigoBeneficioFiscalDestino;
    }

    /**
     * Código de Benefício Fiscal na UF destino aplicado ao item Código de Benefício Fiscal utilizado pela UF,
     * aplicado ao item.
     * <p>Tag {@code cBenefUFDest}.</p>
     */
    public void setCodigoBeneficioFiscalDestino(final String codigoBeneficioFiscalDestino) {
        DFStringValidador.validaIntervalo(codigoBeneficioFiscalDestino, 1, 10, "Código de Benefício Fiscal na UF destino aplicado ao item");
        this.codigoBeneficioFiscalDestino = codigoBeneficioFiscalDestino;
    }

    public DFUnidadeFederativa getCodigoUFDestino() {
        return this.codigoUFDestino;
    }

    /**
     * Código da UF de destino
     * <p>Tag {@code cUFDest}.</p>
     */
    public void setCodigoUFDestino(final DFUnidadeFederativa codigoUFDestino) {
        this.codigoUFDestino = codigoUFDestino;
    }

}
