package com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao;

import com.fincatto.documentofiscal.nfe400.classes.evento.NFDetEvento;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/**
 * detEvento do evento 211134 - Aceite de cr&eacute;dito na apura&ccedil;&atilde;o por emiss&atilde;o de nota de d&eacute;bito
 * (NT 2026.011, item 2.17).
 */
@Root(name = "detEvento")
public class NFDetEventoAceiteCreditoApuracao extends NFDetEvento {
    private static final long serialVersionUID = 3172650498812236641L;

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
