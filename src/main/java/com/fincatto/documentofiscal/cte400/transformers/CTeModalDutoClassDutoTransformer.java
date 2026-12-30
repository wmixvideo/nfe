package com.fincatto.documentofiscal.cte400.transformers;

import com.fincatto.documentofiscal.cte400.classes.CTeModalDutoClassDuto;
import org.simpleframework.xml.transform.Transform;

public class CTeModalDutoClassDutoTransformer implements Transform<CTeModalDutoClassDuto> {

    @Override
    public CTeModalDutoClassDuto read(final String codigo) {
        return CTeModalDutoClassDuto.valueOfCodigo(codigo);
    }

    @Override
    public String write(final CTeModalDutoClassDuto tipo) {
        return tipo.getCodigo();
    }
}
