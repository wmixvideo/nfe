package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComFinalidade;
import org.simpleframework.xml.transform.Transform;

public class NFComFinalidadeTransformer implements Transform<NFComFinalidade> {

    @Override
    public NFComFinalidade read(final String codigo) {
        return NFComFinalidade.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComFinalidade valor) {
        return valor.getCodigo();
    }
}
