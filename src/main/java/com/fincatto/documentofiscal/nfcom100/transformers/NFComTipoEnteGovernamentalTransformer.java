package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEnteGovernamental;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoEnteGovernamentalTransformer implements Transform<NFComTipoEnteGovernamental> {

    @Override
    public NFComTipoEnteGovernamental read(final String codigo) {
        return NFComTipoEnteGovernamental.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoEnteGovernamental valor) {
        return valor.getCodigo();
    }
}
