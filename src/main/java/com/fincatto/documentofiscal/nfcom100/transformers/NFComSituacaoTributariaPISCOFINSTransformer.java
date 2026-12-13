package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaPISCOFINS;
import org.simpleframework.xml.transform.Transform;

public class NFComSituacaoTributariaPISCOFINSTransformer implements Transform<NFComSituacaoTributariaPISCOFINS> {

    @Override
    public NFComSituacaoTributariaPISCOFINS read(final String codigo) {
        return NFComSituacaoTributariaPISCOFINS.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComSituacaoTributariaPISCOFINS valor) {
        return valor.getCodigo();
    }
}
