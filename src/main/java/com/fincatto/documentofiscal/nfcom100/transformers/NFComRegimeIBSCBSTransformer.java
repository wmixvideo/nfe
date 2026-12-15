package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComRegimeIBSCBS;
import org.simpleframework.xml.transform.Transform;

public class NFComRegimeIBSCBSTransformer implements Transform<NFComRegimeIBSCBS> {

    @Override
    public NFComRegimeIBSCBS read(final String codigo) {
        return NFComRegimeIBSCBS.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComRegimeIBSCBS valor) {
        return valor.getCodigo();
    }
}
