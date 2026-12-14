package com.fincatto.documentofiscal.nfe400.transformers;

import com.fincatto.documentofiscal.nfe400.classes.NFTipoIdentificacaoProduto;
import org.simpleframework.xml.transform.Transform;

public class NFTipoIdentificacaoProdutoTransformer implements Transform<NFTipoIdentificacaoProduto> {

    @Override
    public NFTipoIdentificacaoProduto read(final String codigo) {
        return NFTipoIdentificacaoProduto.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFTipoIdentificacaoProduto tipo) {
        return tipo.getCodigo();
    }
}
