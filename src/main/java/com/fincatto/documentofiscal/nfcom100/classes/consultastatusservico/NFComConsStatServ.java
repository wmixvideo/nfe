package com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Pedido de Consulta do Status do Serviço NFCom</h1>
 * Grupo {@code consStatServNFCom} da NFCom.
 */
@Root(name = "consStatServNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComConsStatServ extends DFBase {

    private static final long serialVersionUID = 3168743893647524173L;

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "xServ")
    private String servico; // xServ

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
     * Serviço solicitado (STATUS)
     * <p>Tag {@code xServ}.</p>
     */
    public void setServico(final String servico) {
        DFStringValidador.equals("STATUS", servico);
        this.servico = servico;
    }
}
