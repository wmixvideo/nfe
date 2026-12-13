package com.fincatto.documentofiscal.nfcom100.classes.evento.cancelamento;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Schema XML de validação do evento do cancelamento</h1>
 * Grupo {@code evCancNFCom} da NFCom.
 */
@Root(name = "evCancNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEnviaEventoCancelamento extends NFComTipoEvento {

    private static final long serialVersionUID = 230076382663191236L;

    @Element(name = "nProt")
    private String protocoloAutorizacao; // nProt

    @Element(name = "xJust")
    private String justificativa; // xJust

    public String getProtocoloAutorizacao() {
        return this.protocoloAutorizacao;
    }

    /**
     * Número do Protocolo de Status da NFCom
     * <p>Tag {@code nProt}.</p>
     */
    public void setProtocoloAutorizacao(final String protocoloAutorizacao) {
        DFStringValidador.validaIntervalo(protocoloAutorizacao, 16, 16, "Número do Protocolo de Status da NFCom", true);
        this.protocoloAutorizacao = protocoloAutorizacao;
    }

    public String getJustificativa() {
        return this.justificativa;
    }

    /**
     * Justificativa do Cancelamento
     * <p>Tag {@code xJust}.</p>
     */
    public void setJustificativa(final String justificativa) {
        DFStringValidador.tamanho15a255(justificativa, "Justificativa do Cancelamento");
        this.justificativa = justificativa;
    }
}
