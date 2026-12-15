package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Prestação sujeito à tributação normal do ICMS Tributada integralmente</h1>
 * Grupo {@code ICMS00} da NFCom. CST: 00 - tributação normal ICMS.
 */
@Root(name = "ICMS00")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"CST", "vBC", "pICMS", "vICMS", "pFCP", "vFCP"})
public class NFComInfoItemImpostoICMS00 extends AbstractNFComInfoItemImpostoICMSTributado {

    private static final long serialVersionUID = 761296103017806361L;

    public NFComInfoItemImpostoICMS00() {
        super("ICMS00", NFComSituacaoTributariaICMS.CST_00);
    }
}
