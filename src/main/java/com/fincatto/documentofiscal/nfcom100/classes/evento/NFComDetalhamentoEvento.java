package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.cancelamento.NFComEnviaEventoCancelamento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComEventoCancelamentoTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComEventoTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoCancelamentoVinculacaoPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoVinculacaoPagamento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementUnion;
import org.simpleframework.xml.Root;

/**
 * <h1>Detalhamento do evento específico</h1>
 * Grupo {@code detEvento} da NFCom.
 */
@Root(strict = false)
public class NFComDetalhamentoEvento extends DFBase {

    private static final long serialVersionUID = 3108415960427516380L;

    @Attribute(name = "versaoEvento")
    private String versaoEvento = NFComConfig.VERSAO; // versaoEvento

    @ElementUnion({
            @Element(name = "evCancNFCom", type = NFComEnviaEventoCancelamento.class, required = false),
            @Element(name = "evVincPgto", type = NFComEnviaEventoVinculacaoPagamento.class, required = false),
            @Element(name = "evCancVincPgto", type = NFComEnviaEventoCancelamentoVinculacaoPagamento.class, required = false),
            @Element(name = "evTribSN", type = NFComEventoTributacaoSimplesNacional.class, required = false),
            @Element(name = "evCancTribSN", type = NFComEventoCancelamentoTributacaoSimplesNacional.class, required = false)
    })
    private NFComTipoEvento evento; // evCancNFCom, evVincPgto, evCancVincPgto, evTribSN ou evCancTribSN

    public String getVersaoEvento() {
        return this.versaoEvento;
    }

    /**
     * Versão do leiaute específico do evento
     * <p>Tag {@code versaoEvento}.</p>
     */
    public void setVersaoEvento(final String versaoEvento) {
        DFStringValidador.equals(NFComConfig.VERSAO, versaoEvento);
        this.versaoEvento = versaoEvento;
    }

    public NFComTipoEvento getEvento() {
        return this.evento;
    }

    /**
     * Grupo do evento específico
     * <p>Tag {@code evCancNFCom}, {@code evVincPgto}, {@code evCancVincPgto}, {@code evTribSN} ou {@code evCancTribSN}.</p>
     */
    public void setEvento(final NFComTipoEvento evento) {
        this.evento = evento;
    }

    public NFComEnviaEventoCancelamento getCancelamento() {
        if (this.evento instanceof NFComEnviaEventoCancelamento) {
            return (NFComEnviaEventoCancelamento) this.evento;
        }
        throw new IllegalStateException("Evento não é cancelamento");
    }

    public NFComEnviaEventoVinculacaoPagamento getVinculacaoPagamento() {
        if (this.evento instanceof NFComEnviaEventoVinculacaoPagamento) {
            return (NFComEnviaEventoVinculacaoPagamento) this.evento;
        }
        throw new IllegalStateException("Evento não é vinculação de pagamento");
    }

    public NFComEnviaEventoCancelamentoVinculacaoPagamento getCancelamentoVinculacaoPagamento() {
        if (this.evento instanceof NFComEnviaEventoCancelamentoVinculacaoPagamento) {
            return (NFComEnviaEventoCancelamentoVinculacaoPagamento) this.evento;
        }
        throw new IllegalStateException("Evento não é cancelamento de vinculação de pagamento");
    }

    public NFComEventoTributacaoSimplesNacional getTributacaoSimplesNacional() {
        if (this.evento instanceof NFComEventoTributacaoSimplesNacional) {
            return (NFComEventoTributacaoSimplesNacional) this.evento;
        }
        throw new IllegalStateException("Evento não é tributação do Simples Nacional");
    }

    public NFComEventoCancelamentoTributacaoSimplesNacional getCancelamentoTributacaoSimplesNacional() {
        if (this.evento instanceof NFComEventoCancelamentoTributacaoSimplesNacional) {
            return (NFComEventoCancelamentoTributacaoSimplesNacional) this.evento;
        }
        throw new IllegalStateException("Evento não é cancelamento da tributação do Simples Nacional");
    }
}
