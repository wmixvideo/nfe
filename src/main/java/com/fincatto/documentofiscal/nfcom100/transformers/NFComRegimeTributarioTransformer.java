package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComRegimeTributario;
import org.simpleframework.xml.transform.Transform;

public class NFComRegimeTributarioTransformer implements Transform<NFComRegimeTributario> {

    @Override
    public NFComRegimeTributario read(final String codigo) {
        return NFComRegimeTributario.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComRegimeTributario valor) {
        return valor.getCodigo();
    }
}
