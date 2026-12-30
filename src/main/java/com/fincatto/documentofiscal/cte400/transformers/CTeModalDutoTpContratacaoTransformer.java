package com.fincatto.documentofiscal.cte400.transformers;

import com.fincatto.documentofiscal.cte400.classes.CTeModalDutoTpContratacao;
import org.simpleframework.xml.transform.Transform;

public class CTeModalDutoTpContratacaoTransformer implements Transform<CTeModalDutoTpContratacao> {

    @Override
    public CTeModalDutoTpContratacao read(final String codigo) {
        return CTeModalDutoTpContratacao.valueOfCodigo(codigo);
    }

    @Override
    public String write(final CTeModalDutoTpContratacao tipo) {
        return tipo.getCodigo();
    }
}
