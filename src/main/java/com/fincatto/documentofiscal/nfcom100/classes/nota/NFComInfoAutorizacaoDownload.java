package com.fincatto.documentofiscal.nfcom100.classes.nota;

import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Autorizados para download do XML do DF-e Informar CNPJ ou CPF. Preencher os zeros não significativos.</h1>
 * Grupo {@code autXML} da NFCom.
 */
@Root(name = "autXML")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoAutorizacaoDownload extends AbstractNFComCnpjCpf {

    private static final long serialVersionUID = 2873603700183875722L;
}
