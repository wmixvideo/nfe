package com.fincatto.documentofiscal.cte400.transformers;

import com.fincatto.documentofiscal.cte400.classes.CTeCodigoSituacaoTributariaICMS;
import org.simpleframework.xml.transform.Transform;

public class CTeCodigoSituacaoTributariaICMSTransformer implements Transform<CTeCodigoSituacaoTributariaICMS> {
    
    @Override
    public CTeCodigoSituacaoTributariaICMS read(String arg0) {
        return CTeCodigoSituacaoTributariaICMS.valueOfCodigo(arg0);
    }
    
    @Override
    public String write(CTeCodigoSituacaoTributariaICMS arg0) {
        return arg0.getCodigo();
    }
}
