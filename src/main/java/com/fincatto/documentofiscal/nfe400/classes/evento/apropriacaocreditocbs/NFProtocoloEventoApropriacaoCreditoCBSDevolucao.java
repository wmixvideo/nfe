package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoRetorno;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

@Root(name = "procEventoNFe")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfe")
public class NFProtocoloEventoApropriacaoCreditoCBSDevolucao extends DFBase {
    private static final long serialVersionUID = 2427547720861287452L;

    @Attribute(name = "versao")
    private String versao;

    @Element(name = "evento")
    private NFEventoApropriacaoCreditoCBSDevolucao evento;

    @Element(name = "retEvento")
    private NFEventoRetorno eventoRetorno;

    public String getVersao() {
        return this.versao;
    }

    public void setVersao(final String versao) {
        this.versao = versao;
    }

    public NFEventoApropriacaoCreditoCBSDevolucao getEvento() {
        return this.evento;
    }

    public void setEvento(final NFEventoApropriacaoCreditoCBSDevolucao evento) {
        this.evento = evento;
    }

    public NFEventoRetorno getEventoRetorno() {
        return this.eventoRetorno;
    }

    public void setEventoRetorno(final NFEventoRetorno eventoRetorno) {
        this.eventoRetorno = eventoRetorno;
    }
}
