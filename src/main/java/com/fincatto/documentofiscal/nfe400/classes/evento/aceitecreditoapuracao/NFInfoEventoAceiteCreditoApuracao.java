package com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao;

import com.fincatto.documentofiscal.nfe400.classes.evento.AbstractNFInfoEvento;
import org.simpleframework.xml.Element;

public class NFInfoEventoAceiteCreditoApuracao extends AbstractNFInfoEvento {
    private static final long serialVersionUID = 3427679557481044753L;

    @Element(name = "detEvento")
    private NFDetEventoAceiteCreditoApuracao detalhesEvento;

    public NFDetEventoAceiteCreditoApuracao getDetalhesEvento() {
        return this.detalhesEvento;
    }

    public void setDetalhesEvento(final NFDetEventoAceiteCreditoApuracao detalhesEvento) {
        this.detalhesEvento = detalhesEvento;
    }
}
