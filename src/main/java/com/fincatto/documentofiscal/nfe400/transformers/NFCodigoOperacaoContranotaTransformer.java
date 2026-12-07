package com.fincatto.documentofiscal.nfe400.transformers;

import com.fincatto.documentofiscal.nfe400.classes.NFCodigoOperacaoContranota;
import org.simpleframework.xml.transform.Transform;

public class NFCodigoOperacaoContranotaTransformer implements Transform<NFCodigoOperacaoContranota> {

    @Override
    public NFCodigoOperacaoContranota read(final String codigo) {
        return NFCodigoOperacaoContranota.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFCodigoOperacaoContranota tipo) {
        return tipo.getCodigo();
    }
}
