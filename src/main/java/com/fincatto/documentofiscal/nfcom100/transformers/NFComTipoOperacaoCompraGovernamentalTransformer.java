package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoOperacaoCompraGovernamental;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoOperacaoCompraGovernamentalTransformer implements Transform<NFComTipoOperacaoCompraGovernamental> {

    @Override
    public NFComTipoOperacaoCompraGovernamental read(final String codigo) {
        return NFComTipoOperacaoCompraGovernamental.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoOperacaoCompraGovernamental valor) {
        return valor.getCodigo();
    }
}
