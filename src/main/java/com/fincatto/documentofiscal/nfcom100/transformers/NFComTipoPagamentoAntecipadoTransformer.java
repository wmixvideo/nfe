package com.fincatto.documentofiscal.nfcom100.transformers;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoPagamentoAntecipado;
import org.simpleframework.xml.transform.Transform;

public class NFComTipoPagamentoAntecipadoTransformer implements Transform<NFComTipoPagamentoAntecipado> {

    @Override
    public NFComTipoPagamentoAntecipado read(final String codigo) {
        return NFComTipoPagamentoAntecipado.valueOfCodigo(codigo);
    }

    @Override
    public String write(final NFComTipoPagamentoAntecipado valor) {
        return valor.getCodigo();
    }
}
