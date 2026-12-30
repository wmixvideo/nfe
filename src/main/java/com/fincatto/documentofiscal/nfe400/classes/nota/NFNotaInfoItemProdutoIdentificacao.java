package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.NFTipoIdentificacaoProduto;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;

import java.util.Collections;
import java.util.List;

/**
 * identProd - Identificação do Produto (alternativa a veicProd, med, arma, comb e nRECOPI).
 */
public class NFNotaInfoItemProdutoIdentificacao extends DFBase {

    private static final long serialVersionUID = 8106631853391726710L;

    @Element(name = "tpIdentProd", required = false)
    private NFTipoIdentificacaoProduto tipo;

    @ElementList(entry = "cIdentProd", inline = true, required = false)
    private List<String> codigos;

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

    /**
     * @deprecated o leiaute permite ate 500 ocorrencias; use {@link #getCodigos()}. Retorna a primeira.
     */
    @Deprecated(since = "PL_010i_v1.03")
    public String getCodigo() {
        return this.codigos == null || this.codigos.isEmpty() ? null : this.codigos.get(0);
    }

    /**
     * @deprecated o leiaute permite ate 500 ocorrencias; use {@link #setCodigos(List)}.
     */
    @Deprecated(since = "PL_010i_v1.03")
    public void setCodigo(final String codigo) {
        this.setCodigos(codigo == null ? null : Collections.singletonList(codigo));
    }

    public List<String> getCodigos() {
        return this.codigos;
    }

    public void setCodigos(final List<String> codigos) {
        DFListValidador.tamanho500(codigos, "Codigos de Identificacao do Produto");
        if (codigos != null) {
            codigos.forEach(codigo -> DFStringValidador.validaIntervalo(codigo, 2, 50, "Codigo de Identificacao do Produto"));
        }
        this.codigos = codigos;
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
