package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de campos do Diferimento</h1>
 * Grupo {@code gDif} da NFCom.
 */
@Root(name = "gDif")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComDiferimento extends DFBase {

    private static final long serialVersionUID = 2435505520788642613L;

    @Element(name = "pDif")
    private String percentualDiferimento; // pDif

    @Element(name = "vDif")
    private String valorDiferimento; // vDif

    public String getPercentualDiferimento() {
        return this.percentualDiferimento;
    }

    /**
     * Percentual do diferimento
     * <p>Tag {@code pDif}.</p>
     */
    public void setPercentualDiferimento(final BigDecimal percentualDiferimento) {
        this.percentualDiferimento = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(percentualDiferimento, "Percentual do diferimento");
    }

    public String getValorDiferimento() {
        return this.valorDiferimento;
    }

    /**
     * Valor do diferimento
     * <p>Tag {@code vDif}.</p>
     */
    public void setValorDiferimento(final BigDecimal valorDiferimento) {
        this.valorDiferimento = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDiferimento, "Valor do diferimento");
    }

}
