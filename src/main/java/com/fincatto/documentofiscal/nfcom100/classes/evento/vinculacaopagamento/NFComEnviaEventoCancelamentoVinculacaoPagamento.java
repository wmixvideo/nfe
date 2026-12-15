package com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Schema XML de validação do evento cancelamento da vinculação do pgto 110301</h1>
 * Grupo {@code evCancVincPgto} da NFCom.
 */
@Root(name = "evCancVincPgto")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEnviaEventoCancelamentoVinculacaoPagamento extends NFComTipoEvento {

    private static final long serialVersionUID = 5651173128651471805L;

    @Element(name = "nProt")
    private String protocoloAutorizacao; // nProt

    @Element(name = "nProtVincPgto")
    private String protocoloVinculacaoPagamento; // nProtVincPgto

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

    public String getProtocoloVinculacaoPagamento() {
        return this.protocoloVinculacaoPagamento;
    }

    /**
     * Número do Protocolo de autorização do evento a ser cancelado
     * <p>Tag {@code nProtVincPgto}.</p>
     */
    public void setProtocoloVinculacaoPagamento(final String protocoloVinculacaoPagamento) {
        DFStringValidador.validaIntervalo(protocoloVinculacaoPagamento, 16, 16, "Número do Protocolo de autorização do evento a ser cancelado", true);
        this.protocoloVinculacaoPagamento = protocoloVinculacaoPagamento;
    }
}
