package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.AbstractNFComPedidoServico;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Pedido de Consulta da Situação Atual da NFCom</h1>
 * Grupo {@code consSitNFCom} da NFCom.
 */
@Root(name = "consSitNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
@Order(elements = {"tpAmb", "xServ", "chNFCom"})
public class NFComNotaConsulta extends AbstractNFComPedidoServico {

    private static final long serialVersionUID = 2518942478169972194L;

    @Element(name = "chNFCom")
    private String chave; // chNFCom

    public NFComNotaConsulta() {
        super("CONSULTAR");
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
