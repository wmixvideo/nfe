package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoServicoUtilizado;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoServicoUtilizadoTransformer implements Transform<NFComTipoServicoUtilizado> {

    @Override
    public NFComTipoServicoUtilizado read(final String codigo) {
        return NFComTipoServicoUtilizado.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoServicoUtilizado valor) {
        return valor.getCodigo();
    }
}
