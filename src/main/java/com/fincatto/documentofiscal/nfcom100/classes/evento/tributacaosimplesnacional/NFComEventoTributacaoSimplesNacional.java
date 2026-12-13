package com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComTipoEvento;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

import java.util.List;

/**
 * <h1>Schema XML de validação do evento de Tributação do SN 412140</h1>
 * Grupo {@code evTribSN} da NFCom.
 * <p>Evento gerado pela Administração Tributária: o emissor só o recebe na consulta da NFCom.</p>
 */
@Root(name = "evTribSN")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEventoTributacaoSimplesNacional extends NFComTipoEvento {

    private static final long serialVersionUID = 4668265344450801388L;

    @Element(name = "nProt")
    private String protocoloAutorizacao; // nProt

    @ElementList(entry = "gTribItemSN", inline = true)
    private List<NFComTributacaoItemSimplesNacional> tributacaoItens; // gTribItemSN

    @Element(name = "gTotalSN")
    private NFComTotalTributacaoSimplesNacional total; // gTotalSN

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

    public List<NFComTributacaoItemSimplesNacional> getTributacaoItens() {
        return this.tributacaoItens;
    }

    /**
     * Detalhamento dos tributos
     * <p>Tag {@code gTribItemSN}.</p>
     */
    public void setTributacaoItens(final List<NFComTributacaoItemSimplesNacional> tributacaoItens) {
        this.tributacaoItens = DFListValidador.validaListaObrigatoria(tributacaoItens, 990, "Detalhamento dos tributos");
    }

    public NFComTotalTributacaoSimplesNacional getTotal() {
        return this.total;
    }

    /**
     * Totais do Simples Nacional
     * <p>Tag {@code gTotalSN}.</p>
     */
    public void setTotal(final NFComTotalTributacaoSimplesNacional total) {
        this.total = total;
    }
}
