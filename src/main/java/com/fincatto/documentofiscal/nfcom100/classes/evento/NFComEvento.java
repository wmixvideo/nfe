package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfe310.classes.nota.assinatura.NFSignature;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tipo Evento</h1>
 * Grupo {@code eventoNFCom} da NFCom.
 */
@Root(name = "eventoNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEvento extends DFBase {

    private static final long serialVersionUID = 142331948790251977L;

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Element(name = "infEvento")
    private NFComInfoEvento infoEvento; // infEvento

    @Element(name = "Signature", required = false)
    private NFSignature assinatura; // Signature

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

    public NFComInfoEvento getInfoEvento() {
        return this.infoEvento;
    }

    /**
     * Informações do evento
     * <p>Tag {@code infEvento}.</p>
     */
    public void setInfoEvento(final NFComInfoEvento infoEvento) {
        this.infoEvento = infoEvento;
    }

    public NFSignature getAssinatura() {
        return this.assinatura;
    }

    /**
     * Assinatura digital
     * <p>Tag {@code Signature}.</p>
     */
    public void setAssinatura(final NFSignature assinatura) {
        this.assinatura = assinatura;
    }
}
