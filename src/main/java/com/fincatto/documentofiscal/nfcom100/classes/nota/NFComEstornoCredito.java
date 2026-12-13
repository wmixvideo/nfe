package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import java.math.BigDecimal;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informado conforme indicador no cClassTrib</h1>
 * Grupo {@code gEstornoCred} da NFCom.
 */
@Root(name = "gEstornoCred")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComEstornoCredito extends DFBase {

    private static final long serialVersionUID = -4402172494582900370L;

    @Element(name = "vIBSEstCred")
    private String valorIBSEstornado; // vIBSEstCred

    @Element(name = "vCBSEstCred")
    private String valorCBSEstornado; // vCBSEstCred

    public String getValorIBSEstornado() {
        return this.valorIBSEstornado;
    }

    /**
     * Valor do IBS a ser estornado
     * <p>Tag {@code vIBSEstCred}.</p>
     */
    public void setValorIBSEstornado(final BigDecimal valorIBSEstornado) {
        this.valorIBSEstornado = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorIBSEstornado, "Valor do IBS a ser estornado");
    }

    public String getValorCBSEstornado() {
        return this.valorCBSEstornado;
    }

    /**
     * Valor da CBS a ser estornada
     * <p>Tag {@code vCBSEstCred}.</p>
     */
    public void setValorCBSEstornado(final BigDecimal valorCBSEstornado) {
        this.valorCBSEstornado = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorCBSEstornado, "Valor da CBS a ser estornada");
    }

}
