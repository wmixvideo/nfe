package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfe310.classes.nota.assinatura.NFSignature;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tipo retorno do Evento</h1>
 * Grupo {@code retEventoNFCom} da NFCom.
 */
@Root(name = "retEventoNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEventoRetorno extends DFBase {

    private static final long serialVersionUID = 6751256376385685844L;

    @Attribute(name = "versao", required = false)
    private String versao; // versao

    @Element(name = "infEvento")
    private NFComInfoEventoRetorno infoEventoRetorno; // infEvento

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
        this.versao = versao;
    }

    public NFComInfoEventoRetorno getInfoEventoRetorno() {
        return this.infoEventoRetorno;
    }

    /**
     * Informações do retorno do evento
     * <p>Tag {@code infEvento}.</p>
     */
    public void setInfoEventoRetorno(final NFComInfoEventoRetorno infoEventoRetorno) {
        this.infoEventoRetorno = infoEventoRetorno;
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
