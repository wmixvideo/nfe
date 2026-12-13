package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Informações do IBS no Município</h1>
 * Grupo {@code gIBSMun} da NFCom.
 */
@Root(name = "gIBSMun")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"pIBSMun", "gDif", "gDevTrib", "gRed", "vIBSMun"})
public class NFComIBSMunicipio extends AbstractNFComTributoIBSCBS {

    private static final long serialVersionUID = -1577596238965848881L;

    @Element(name = "pIBSMun")
    private String aliquotaIBSMunicipio; // pIBSMun

    @Element(name = "vIBSMun")
    private String valorIBSMunicipio; // vIBSMun

    public String getAliquotaIBSMunicipio() {
        return this.aliquotaIBSMunicipio;
    }

    /**
     * Aliquota do IBS Municipal (em percentual)
     * <p>Tag {@code pIBSMun}.</p>
     */
    public void setAliquotaIBSMunicipio(final BigDecimal aliquotaIBSMunicipio) {
        this.aliquotaIBSMunicipio = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(aliquotaIBSMunicipio, "Aliquota do IBS Municipal (em percentual)");
    }

    public String getValorIBSMunicipio() {
        return this.valorIBSMunicipio;
    }

    /**
     * Valor do IBS Municipal
     * <p>Tag {@code vIBSMun}.</p>
     */
    public void setValorIBSMunicipio(final BigDecimal valorIBSMunicipio) {
        this.valorIBSMunicipio = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSMunicipio, "Valor do IBS Municipal");
    }

}
