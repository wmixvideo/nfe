package com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComPagamento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Schema XML de validação do evento de vinculação da transação de pagamento com o DFe - 110300</h1>
 * Grupo {@code evVincPgto} da NFCom.
 */
@Root(name = "evVincPgto")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEnviaEventoVinculacaoPagamento extends NFComTipoEvento {

    private static final long serialVersionUID = 4775912610458028677L;

    @Element(name = "nProt")
    private String protocoloAutorizacao; // nProt

    @Element(name = "pgto")
    private NFComPagamento pagamento; // pgto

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

    public NFComPagamento getPagamento() {
        return this.pagamento;
    }

    /**
     * Vinculação com o pagamento
     * <p>Tag {@code pgto}.</p>
     */
    public void setPagamento(final NFComPagamento pagamento) {
        this.pagamento = pagamento;
    }
}
