package com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao;

import com.fincatto.documentofiscal.nfe400.classes.evento.AbstractNFInfoEvento;
import org.simpleframework.xml.Element;

public class NFInfoEventoTransferenciaCreditoSucessao extends AbstractNFInfoEvento {
    private static final long serialVersionUID = 1611463949068326659L;

    @Element(name = "detEvento")
    private NFDetEventoTransferenciaCreditoSucessao detalhesEvento;

    public NFDetEventoTransferenciaCreditoSucessao getDetalhesEvento() {
        return this.detalhesEvento;
    }

    public void setDetalhesEvento(final NFDetEventoTransferenciaCreditoSucessao detalhesEvento) {
        this.detalhesEvento = detalhesEvento;
    }
}
