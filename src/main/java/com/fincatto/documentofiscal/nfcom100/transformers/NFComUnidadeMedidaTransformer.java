package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComUnidadeMedida;
import org.simpleframework.xml.transform.Transform;

public class NFComUnidadeMedidaTransformer implements Transform<NFComUnidadeMedida> {

    @Override
    public NFComUnidadeMedida read(final String codigo) {
        return NFComUnidadeMedida.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComUnidadeMedida valor) {
        return valor.getCodigo();
    }
}
