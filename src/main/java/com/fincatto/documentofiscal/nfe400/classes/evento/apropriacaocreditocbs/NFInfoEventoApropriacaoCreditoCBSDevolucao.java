package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.nfe400.classes.evento.AbstractNFInfoEvento;
import org.simpleframework.xml.Element;

public class NFInfoEventoApropriacaoCreditoCBSDevolucao extends AbstractNFInfoEvento {
    private static final long serialVersionUID = 2988837277906769324L;

    @Element(name = "detEvento")
    private NFDetEventoApropriacaoCreditoCBSDevolucao detalhesEvento;

    public NFDetEventoApropriacaoCreditoCBSDevolucao getDetalhesEvento() {
        return this.detalhesEvento;
    }

    public void setDetalhesEvento(final NFDetEventoApropriacaoCreditoCBSDevolucao detalhesEvento) {
        this.detalhesEvento = detalhesEvento;
    }
}
