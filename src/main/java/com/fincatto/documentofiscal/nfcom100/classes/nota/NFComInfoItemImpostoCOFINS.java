package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaPISCOFINS;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do COFINS</h1>
 * Grupo {@code COFINS} da NFCom.
 */
@Root(name = "COFINS")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImpostoCOFINS extends DFBase {

    private static final long serialVersionUID = 808101181725563724L;

    @Element(name = "CST")
    private NFComSituacaoTributariaPISCOFINS situacaoTributaria; // CST

    @Element(name = "vBC")
    private String valorBaseCalculo; // vBC

    @Element(name = "pCOFINS")
    private String aliquotaCOFINS; // pCOFINS

    @Element(name = "vCOFINS")
    private String valorCOFINS; // vCOFINS

    public NFComSituacaoTributariaPISCOFINS getSituacaoTributaria() {
        return this.situacaoTributaria;
    }

    /**
     * classificação Tributária do COFINS 01 – Tributável com alíquota básica 02 – Tributável com alíquota
     * diferenciada 06 – Tributável com alíquota zero 07 – Operação isenta de contribuição 08 – Operação sem
     * incidência da contribuição 09 – Operação com suspensão da contribuição 49 – Outras operações de saída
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
     * Valor da BC do COFINS
     * <p>Tag {@code vBC}.</p>
     */
    public void setValorBaseCalculo(final BigDecimal valorBaseCalculo) {
        this.valorBaseCalculo = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorBaseCalculo, "Valor da BC do COFINS");
    }

    public String getAliquotaCOFINS() {
        return this.aliquotaCOFINS;
    }

    /**
     * Alíquota do COFINS (em percentual)
     * <p>Tag {@code pCOFINS}.</p>
     */
    public void setAliquotaCOFINS(final BigDecimal aliquotaCOFINS) {
        this.aliquotaCOFINS = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaCOFINS, "Alíquota do COFINS (em percentual)");
    }

    public String getValorCOFINS() {
        return this.valorCOFINS;
    }

    /**
     * Valor do COFINS
     * <p>Tag {@code vCOFINS}.</p>
     */
    public void setValorCOFINS(final BigDecimal valorCOFINS) {
        this.valorCOFINS = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCOFINS, "Valor do COFINS");
    }

}
