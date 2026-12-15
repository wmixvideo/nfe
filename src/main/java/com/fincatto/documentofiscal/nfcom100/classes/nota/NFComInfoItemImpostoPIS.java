package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaPISCOFINS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do PIS</h1>
 * Grupo {@code PIS} da NFCom.
 */
@Root(name = "PIS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoPIS extends DFBase {

    private static final long serialVersionUID = -4043338746729272586L;

    @Element(name = "CST")
    private NFComSituacaoTributariaPISCOFINS situacaoTributaria; // CST

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pPIS")
    private String aliquotaPIS; // pPIS

    @Element(name = "vPIS")
    private String valorPIS; // vPIS

    public NFComSituacaoTributariaPISCOFINS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * classificação Tributária do PIS 01 – Tributável com alíquota básica 02 – Tributável com alíquota diferenciada
     * 06 – Tributável com alíquota zero 07 – Operação isenta de contribuição 08 – Operação sem incidência da
     * contribuição 09 – Operação com suspensão da contribuição 49 – Outras operações de saída
     * Valores aceitos pelo XSD: 01, 02, 06, 07, 08, 09, 49
     * <p>Tag {@code CST}.</p>
     */
    public void setSituacaoTributaria(final NFComSituacaoTributariaPISCOFINS situacaoTributaria) {
        this.situacaoTributaria = situacaoTributaria;
    }

    public String getValorBaseCalculo() {
        return this.valorBaseCalculo;
    }

    /**
     * Valor da BC do PIS
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do PIS");
    }

    public String getAliquotaPIS() {
        return this.aliquotaPIS;
    }

    /**
     * Alíquota do PIS (em percentual)
     * <p>Tag {@code pPIS}.</p>
     */
    public void setAliquotaPIS(final BigDecimal aliquotaPIS) {
        this.aliquotaPIS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaPIS, "Alíquota do PIS (em percentual)");
    }

    public String getValorPIS() {
        return this.valorPIS;
    }

    /**
     * Valor do PIS
     * <p>Tag {@code vPIS}.</p>
     */
    public void setValorPIS(final BigDecimal valorPIS) {
        this.valorPIS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorPIS, "Valor do PIS");
    }

}
