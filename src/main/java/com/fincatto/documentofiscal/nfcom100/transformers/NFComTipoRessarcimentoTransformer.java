package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoRessarcimento;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoRessarcimentoTransformer implements Transform<NFComTipoRessarcimento> {

    @Override
    public NFComTipoRessarcimento read(final String codigo) {
        return NFComTipoRessarcimento.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoRessarcimento valor) {
        return valor.getCodigo();
    }
}
