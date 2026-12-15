package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoAssinante;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoAssinanteTransformer implements Transform<NFComTipoAssinante> {

    @Override
    public NFComTipoAssinante read(final String codigo) {
        return NFComTipoAssinante.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoAssinante valor) {
        return valor.getCodigo();
    }
}
