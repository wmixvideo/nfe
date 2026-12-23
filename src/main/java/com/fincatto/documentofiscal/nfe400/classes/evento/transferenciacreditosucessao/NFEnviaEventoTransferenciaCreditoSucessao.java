package com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao;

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
public class NFEnviaEventoTransferenciaCreditoSucessao extends DFBase {
    private static final long serialVersionUID = 2667653103712564279L;

    @Attribute(name = "versao")
    private String versao;

    @Element(name = "idLote")
    private String idLote;

    @ElementList(entry = "evento", inline = true)
    private List<NFEventoTransferenciaCreditoSucessao> evento;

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

    public List<NFEventoTransferenciaCreditoSucessao> getEvento() {
        return this.evento;
    }

    public void setEvento(final List<NFEventoTransferenciaCreditoSucessao> evento) {
        DFListValidador.tamanho20(evento, "Evento de Manifesta\u00e7\u00e3o sobre Pedido de Transfer\u00eancia de Cr\u00e9dito em Opera\u00e7\u00f5es de Sucess\u00e3o");
        this.evento = evento;
    }
}
