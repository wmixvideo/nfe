package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Tributação Isenta, Não tributada</h1>
 * Grupo {@code ICMS40} da NFCom. CST: 40 = Isenta; 41 = Não tributada.
 */
@Root(name = "ICMS40")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"CST", "vICMSDeson", "cBenef"})
public class NFComInfoItemImpostoICMS40 extends AbstractNFComInfoItemImpostoICMSDesonerado {

    private static final long serialVersionUID = -2717204399291294288L;

    public NFComInfoItemImpostoICMS40() {
        super("ICMS40", NFComSituacaoTributariaICMS.CST_40, NFComSituacaoTributariaICMS.CST_41);
    }
}
