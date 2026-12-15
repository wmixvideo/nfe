package com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico;

import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.AbstractNFComPedidoServico;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Pedido de Consulta do Status do Serviço NFCom</h1>
 * Grupo {@code consStatServNFCom} da NFCom.
 */
@Root(name = "consStatServNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComConsStatServ extends AbstractNFComPedidoServico {

    private static final long serialVersionUID = 3168743893647524173L;

    public NFComConsStatServ() {
        super("STATUS");
    }
}
