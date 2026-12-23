package com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.math.BigDecimal;
import java.util.List;

@Root(name = "envEvento")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfe")
public class NFEnviaEventoApropriacaoCreditoCBSDevolucao extends DFBase {
    private static final long serialVersionUID = 4595540259782064155L;

    @Attribute(name = "versao")
    private String versao;

    @Element(name = "idLote")
    private String idLote;

    @ElementList(entry = "evento", inline = true)
    private List<NFEventoApropriacaoCreditoCBSDevolucao> evento;

    public void setVersao(final BigDecimal versao) {
        this.versao = DFBigDecimalValidador.tamanho5Com2CasasDecimais(versao, "Versao");
    }

    public String getVersao() {
        return this.versao;
    }

    public String getIdLote() {
        return this.idLote;
    }

    public void setIdLote(final String idLote) {
        DFStringValidador.tamanho15N(idLote, "ID do Lote");
        this.idLote = idLote;
    }

    public List<NFEventoApropriacaoCreditoCBSDevolucao> getEvento() {
        return this.evento;
    }

    public void setEvento(final List<NFEventoApropriacaoCreditoCBSDevolucao> evento) {
        DFListValidador.tamanho20(evento, "Evento de Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito de CBS relativo a bens recebidos em devolu\u00e7\u00e3o");
        this.evento = evento;
    }
}
