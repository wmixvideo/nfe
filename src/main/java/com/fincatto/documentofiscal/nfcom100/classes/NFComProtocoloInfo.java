package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.time.ZonedDateTime;

/**
 * Dados do protocolo de autorizacao da NFCom (grupo {@code infProt}).
 */
@Root(name = "infProt")
public class NFComProtocoloInfo extends DFBase {
    private static final long serialVersionUID = -2793458829164712745L;

    @Attribute(name = "Id", required = false)
    private String identificador; // Id

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "verAplic")
    private String versaoAplicacao; // verAplic

    @Element(name = "chNFCom")
    private String chave; // chNFCom

    @Element(name = "dhRecbto")
    private ZonedDateTime dataRecebimento; // dhRecbto

    @Element(name = "nProt", required = false)
    private String numeroProtocolo; // nProt

    @Element(name = "digVal", required = false)
    private String validador; // digVal

    @Element(name = "cStat")
    private String status; // cStat

    @Element(name = "xMotivo")
    private String motivo; // xMotivo

    public String getIdentificador() {
        return this.identificador;
    }

    public void setIdentificador(final String identificador) {
        this.identificador = identificador;
    }

    public DFAmbiente getAmbiente() {
        return this.ambiente;
    }

    public void setAmbiente(final DFAmbiente ambiente) {
        this.ambiente = ambiente;
    }

    public String getVersaoAplicacao() {
        return this.versaoAplicacao;
    }

    public void setVersaoAplicacao(final String versaoAplicacao) {
        this.versaoAplicacao = versaoAplicacao;
    }

    public String getChave() {
        return this.chave;
    }

    public void setChave(final String chave) {
        this.chave = chave;
    }

    public ZonedDateTime getDataRecebimento() {
        return this.dataRecebimento;
    }

    public void setDataRecebimento(final ZonedDateTime dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
    }

    public String getNumeroProtocolo() {
        return this.numeroProtocolo;
    }

    public void setNumeroProtocolo(final String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }

    public String getValidador() {
        return this.validador;
    }

    public void setValidador(final String validador) {
        this.validador = validador;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public String getMotivo() {
        return this.motivo;
    }

    public void setMotivo(final String motivo) {
        this.motivo = motivo;
    }
}
