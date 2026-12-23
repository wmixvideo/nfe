package com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao;

import com.fincatto.documentofiscal.nfe400.classes.evento.NFDetEvento;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * detEvento dos eventos 212110 (IBS) e 212120 (CBS) - Manifesta&ccedil;&atilde;o sobre Pedido de Transfer&ecirc;ncia de
 * Cr&eacute;dito em Opera&ccedil;&otilde;es de Sucess&atilde;o (NT 2026.011, itens 2.26 e 2.27). Os dois eventos t&ecirc;m a
 * mesma estrutura; diferem apenas no c&oacute;digo e na descri&ccedil;&atilde;o.
 */
@Root(name = "detEvento")
public class NFDetEventoTransferenciaCreditoSucessao extends NFDetEvento {
    private static final long serialVersionUID = -8841526093374410582L;

    @Element(name = "indAceitacao")
    private Integer indAceitacao;

    public Integer getIndAceitacao() {
        return this.indAceitacao;
    }

    public void setIndAceitacao(final Integer indAceitacao) {
        DFIntegerValidador.valor0a1(indAceitacao, "Indicador de Aceitacao");
        this.indAceitacao = indAceitacao;
    }
}
