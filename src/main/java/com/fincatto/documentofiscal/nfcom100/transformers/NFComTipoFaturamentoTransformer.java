package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoFaturamento;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoFaturamentoTransformer implements Transform<NFComTipoFaturamento> {

    @Override
    public NFComTipoFaturamento read(final String codigo) {
        return NFComTipoFaturamento.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoFaturamento valor) {
        return valor.getCodigo();
    }
}
