package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComModeloNotaReferenciada;
import org.simpleframework.xml.transform.Transform;

public class NFComModeloNotaReferenciadaTransformer implements Transform<NFComModeloNotaReferenciada> {

    @Override
    public NFComModeloNotaReferenciada read(final String codigo) {
        return NFComModeloNotaReferenciada.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComModeloNotaReferenciada valor) {
        return valor.getCodigo();
    }
}
