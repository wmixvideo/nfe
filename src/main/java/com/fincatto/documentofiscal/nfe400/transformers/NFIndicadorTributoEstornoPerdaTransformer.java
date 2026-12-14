package com.fincatto.documentofiscal.nfe400.transformers;

import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorTributoEstornoPerda;
import org.simpleframework.xml.transform.Transform;

public class NFIndicadorTributoEstornoPerdaTransformer implements Transform<NFIndicadorTributoEstornoPerda> {

    @Override
    public NFIndicadorTributoEstornoPerda read(final String codigo) {
        return NFIndicadorTributoEstornoPerda.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFIndicadorTributoEstornoPerda tipo) {
        return tipo.getCodigo();
    }
}
