package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoReceitaBrutaSimplesNacional;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoReceitaBrutaSimplesNacionalTransformer implements Transform<NFComTipoReceitaBrutaSimplesNacional> {

    @Override
    public NFComTipoReceitaBrutaSimplesNacional read(final String codigo) {
        return NFComTipoReceitaBrutaSimplesNacional.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoReceitaBrutaSimplesNacional valor) {
        return valor.getCodigo();
    }
}
