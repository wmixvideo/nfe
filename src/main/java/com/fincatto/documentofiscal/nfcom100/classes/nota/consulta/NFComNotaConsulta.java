package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Pedido de Consulta da Situação Atual da NFCom</h1>
 * Grupo {@code consSitNFCom} da NFCom.
 */
@Root(name = "consSitNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComNotaConsulta extends DFBase {

    private static final long serialVersionUID = 2518942478169972194L;

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "xServ")
    private String servico; // xServ

    @Element(name = "chNFCom")
    private String chave; // chNFCom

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
     * Serviço solicitado (CONSULTAR)
     * <p>Tag {@code xServ}.</p>
     */
    public void setServico(final String servico) {
        DFStringValidador.equals("CONSULTAR", servico);
        this.servico = servico;
    }

    public String getChave() {
        return this.chave;
    }

    /**
     * Chaves de acesso da NFCom
     * <p>Tag {@code chNFCom}.</p>
     */
    public void setChave(final String chave) {
        DFStringValidador.exatamente44(chave, "Chaves de acesso da NFCom");
        this.chave = chave;
    }
}
