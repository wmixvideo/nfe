package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoProcesso;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoProcessoTransformer implements Transform<NFComTipoProcesso> {

    @Override
    public NFComTipoProcesso read(final String codigo) {
        return NFComTipoProcesso.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoProcesso valor) {
        return valor.getCodigo();
    }
}
