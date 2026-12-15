package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Schema XML de validação do evento cancelamento da Tributação do Simples Nacional 412141</h1>
 * Grupo {@code evCancTribSN} da NFCom.
 * <p>Evento gerado pela Administração Tributária: o emissor só o recebe na consulta da NFCom.</p>
 */
@Root(name = "evCancTribSN")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEventoCancelamentoTributacaoSimplesNacional extends NFComTipoEvento {

    private static final long serialVersionUID = 8414856970458578406L;

    @Element(name = "nProt")
    private String protocoloAutorizacao; // nProt

    @Element(name = "nProtEvTribSN")
    private String protocoloEventoTributacao; // nProtEvTribSN

    public String getProtocoloAutorizacao() {
        return this.protocoloAutorizacao;
    }

    /**
     * Número do Protocolo de autorização do DFe
     * <p>Tag {@code nProt}.</p>
     */
    public void setProtocoloAutorizacao(final String protocoloAutorizacao) {
        DFStringValidador.validaIntervalo(protocoloAutorizacao, 16, 16, "Número do Protocolo de autorização do DFe", true);
        this.protocoloAutorizacao = protocoloAutorizacao;
    }

    public String getProtocoloEventoTributacao() {
        return this.protocoloEventoTributacao;
    }

    /**
     * Número do protocolo de autorização do evento de tributação do SN que será cancelado
     * <p>Tag {@code nProtEvTribSN}.</p>
     */
    public void setProtocoloEventoTributacao(final String protocoloEventoTributacao) {
        DFStringValidador.validaIntervalo(protocoloEventoTributacao, 16, 16, "Número do protocolo de autorização do evento de tributação do SN", true);
        this.protocoloEventoTributacao = protocoloEventoTributacao;
    }
}
