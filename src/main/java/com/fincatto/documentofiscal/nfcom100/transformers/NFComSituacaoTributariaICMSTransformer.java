package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import org.simpleframework.xml.transform.Transform;

public class NFComSituacaoTributariaICMSTransformer implements Transform<NFComSituacaoTributariaICMS> {

    @Override
    public NFComSituacaoTributariaICMS read(final String codigo) {
        return NFComSituacaoTributariaICMS.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComSituacaoTributariaICMS valor) {
        return valor.getCodigo();
    }
}
