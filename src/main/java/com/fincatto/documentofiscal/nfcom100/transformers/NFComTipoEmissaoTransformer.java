package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoEmissaoTransformer implements Transform<NFComTipoEmissao> {

    @Override
    public NFComTipoEmissao read(final String codigo) {
        return NFComTipoEmissao.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoEmissao valor) {
        return valor.getCodigo();
    }
}
