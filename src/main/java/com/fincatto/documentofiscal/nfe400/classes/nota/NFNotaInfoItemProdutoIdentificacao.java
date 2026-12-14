package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoIdentificacaoProduto;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

/**
 * identProd - Identificação do Produto (alternativa a veicProd, med, arma, comb e nRECOPI).
 */
public class NFNotaInfoItemProdutoIdentificacao extends DFBase {

    private static final long serialVersionUID = 8106631853391726710L;

    @Element(name = "tpIdentProd", required = false)
    private NFTipoIdentificacaoProduto tipo;

    @Element(name = "cIdentProd", required = false)
    private String codigo;

    /**
     * indAutomotor - 0=Não é veículo automotor; 1=Veículo automotor
     */
    @Element(name = "indAutomotor", required = false)
    private String indicadorAutomotor;

    public NFTipoIdentificacaoProduto getTipo() {
        return this.tipo;
    }

    public void setTipo(final NFTipoIdentificacaoProduto tipo) {
        this.tipo = tipo;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = DFStringValidador.validaIntervalo(codigo, 2, 50, "Codigo de Identificacao do Produto");
    }

    public String getIndicadorAutomotor() {
        return this.indicadorAutomotor;
    }

    public void setIndicadorAutomotor(final String indicadorAutomotor) {
        if (indicadorAutomotor != null && !"0".equals(indicadorAutomotor) && !"1".equals(indicadorAutomotor)) {
            throw new IllegalStateException(String.format("Indicador de Veiculo Automotor invalido (%s), use 0 ou 1", indicadorAutomotor));
        }
        this.indicadorAutomotor = indicadorAutomotor;
    }
}
