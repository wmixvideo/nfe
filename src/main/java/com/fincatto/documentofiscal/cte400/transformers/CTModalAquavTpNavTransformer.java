package com.fincatto.documentofiscal.cte400.transformers;

import com.fincatto.documentofiscal.cte400.classes.CTModalAquavTpNav;
import org.simpleframework.xml.transform.Transform;

public class CTModalAquavTpNavTransformer implements Transform<CTModalAquavTpNav> {

    @Override
    public CTModalAquavTpNav read(final String codigo) {
        return CTModalAquavTpNav.valueOfCodigo(codigo);
    }

    @Override
    public String write(final CTModalAquavTpNav tipo) {
        return tipo.getCodigo();
    }
}
