package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de campos da redução de aliquota</h1>
 * Grupo {@code gRed} da NFCom.
 */
@Root(name = "gRed")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComReducaoAliquota extends DFBase {

    private static final long serialVersionUID = -3324070212913859505L;

    @Element(name = "pRedAliq")
    private String percentualReducaoAliquota; // pRedAliq

    @Element(name = "pAliqEfet")
    private String aliquotaEfetiva; // pAliqEfet

    public String getPercentualReducaoAliquota() {
        return this.percentualReducaoAliquota;
    }

    /**
     * Percentual de redução de aliquota do cClassTrib
     * <p>Tag {@code pRedAliq}.</p>
     */
    public void setPercentualReducaoAliquota(final BigDecimal percentualReducaoAliquota) {
        this.percentualReducaoAliquota = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(percentualReducaoAliquota, "Percentual de redução de aliquota do cClassTrib");
    }

    public String getAliquotaEfetiva() {
        return this.aliquotaEfetiva;
    }

    /**
     * Aliquota Efetiva que será aplicada a Base de Calculo (em percentual)
     * <p>Tag {@code pAliqEfet}.</p>
     */
    public void setAliquotaEfetiva(final BigDecimal aliquotaEfetiva) {
        this.aliquotaEfetiva = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaEfetiva, "Aliquota Efetiva que será aplicada a Base de Calculo (em percentual)");
    }

}
