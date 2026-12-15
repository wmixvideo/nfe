package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComMotivoSubstituicao;
import org.simpleframework.xml.transform.Transform;

public class NFComMotivoSubstituicaoTransformer implements Transform<NFComMotivoSubstituicao> {

    @Override
    public NFComMotivoSubstituicao read(final String codigo) {
        return NFComMotivoSubstituicao.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComMotivoSubstituicao valor) {
        return valor.getCodigo();
    }
}
