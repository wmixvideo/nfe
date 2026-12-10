package com.fincatto.documentofiscal.nfe400.transformers;

import com.fincatto.documentofiscal.nfe400.classes.NFIndicadorReferenciaPerda;
import org.simpleframework.xml.transform.Transform;

public class NFIndicadorReferenciaPerdaTransformer implements Transform<NFIndicadorReferenciaPerda> {
    @Override
    public NFIndicadorReferenciaPerda read(final String codigo) {
        return NFIndicadorReferenciaPerda.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFIndicadorReferenciaPerda indicador) {
        return indicador.getCodigo();
    }
}
