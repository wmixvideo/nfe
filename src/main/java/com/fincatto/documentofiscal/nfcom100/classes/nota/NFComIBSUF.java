package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do IBS na UF</h1>
 * Grupo {@code gIBSUF} da NFCom.
 */
@Root(name = "gIBSUF")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"pIBSUF", "gDif", "gDevTrib", "gRed", "vIBSUF"})
public class NFComIBSUF extends AbstractNFComTributoIBSCBS {

    private static final long serialVersionUID = -2847735558574464102L;

    @Element(name = "pIBSUF")
    private String aliquotaIBSUF; // pIBSUF

    @Element(name = "vIBSUF")
    private String valorIBSUF; // vIBSUF

    public String getAliquotaIBSUF() {
        return this.aliquotaIBSUF;
    }

    /**
     * Aliquota do IBS de competência das UF (em percentual)
     * <p>Tag {@code pIBSUF}.</p>
     */
    public void setAliquotaIBSUF(final BigDecimal aliquotaIBSUF) {
        this.aliquotaIBSUF = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSUF, "Aliquota do IBS de competência das UF (em percentual)");
    }

    public String getValorIBSUF() {
        return this.valorIBSUF;
    }

    /**
     * Valor do IBS de competência das UF
     * <p>Tag {@code vIBSUF}.</p>
     */
    public void setValorIBSUF(final BigDecimal valorIBSUF) {
        this.valorIBSUF = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSUF, "Valor do IBS de competência das UF");
    }

}
