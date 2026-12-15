package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;

/**
 * Base dos pedidos de consulta da NFCom ({@code consStatServNFCom} e {@code consSitNFCom}): versão, ambiente e
 * serviço solicitado, que tem valor fixo em cada pedido.
 */
public abstract class AbstractNFComPedidoServico extends DFBase {

    private static final long serialVersionUID = -6317492781453627114L;

    private final String servicoEsperado;

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "xServ")
    private String servico; // xServ

    protected AbstractNFComPedidoServico(final String servicoEsperado) {
        this.servicoEsperado = servicoEsperado;
    }

    public String getVersao() {
        return this.versao;
    }

    /**
     * Versão do leiaute
     * <p>Tag {@code versao}.</p>
     */
    public void setVersao(final String versao) {
        DFStringValidador.equals(NFComConfig.VERSAO, versao);
        this.versao = versao;
    }

    public DFAmbiente getAmbiente() {
        return this.ambiente;
    }

    /**
     * Identificação do Ambiente
     * <p>Tag {@code tpAmb}.</p>
     */
    public void setAmbiente(final DFAmbiente ambiente) {
        this.ambiente = ambiente;
    }

    public String getServico() {
        return this.servico;
    }

    /**
     * Serviço solicitado: STATUS no pedido de status e CONSULTAR na consulta da nota.
     * <p>Tag {@code xServ}.</p>
     */
    public void setServico(final String servico) {
        DFStringValidador.equals(this.servicoEsperado, servico);
        this.servico = servico;
    }
}
