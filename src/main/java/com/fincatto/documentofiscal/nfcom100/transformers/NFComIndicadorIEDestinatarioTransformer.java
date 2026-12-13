package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComIndicadorIEDestinatario;
import org.simpleframework.xml.transform.Transform;

public class NFComIndicadorIEDestinatarioTransformer implements Transform<NFComIndicadorIEDestinatario> {

    @Override
    public NFComIndicadorIEDestinatario read(final String codigo) {
        return NFComIndicadorIEDestinatario.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComIndicadorIEDestinatario valor) {
        return valor.getCodigo();
    }
}
