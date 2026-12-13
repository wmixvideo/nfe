package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Order;
import org.simpleframework.xml.Root;

/**
 * <h1>Tributação com Diferimento A exigência do preenchimento das informações do ICMS diferido fica a critério de cada UF</h1>
 * Grupo {@code ICMS51} da NFCom. CST: 51 - Diferimento.
 */
@Root(name = "ICMS51")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
@Order(elements = {"CST", "vICMSDeson", "cBenef"})
public class NFComInfoItemImpostoICMS51 extends AbstractNFComInfoItemImpostoICMSDesonerado {

    private static final long serialVersionUID = 2578662962849953169L;

    public NFComInfoItemImpostoICMS51() {
        super("ICMS51", NFComSituacaoTributariaICMS.CST_51);
    }
}
