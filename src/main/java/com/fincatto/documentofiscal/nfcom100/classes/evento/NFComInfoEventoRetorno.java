package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import java.time.ZonedDateTime;

/**
 * <h1>Informações do retorno do evento</h1>
 * Grupo {@code infEvento} da NFCom.
 */
@Root(name = "infEvento")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComInfoEventoRetorno extends DFBase {

    private static final long serialVersionUID = 6692455346872189732L;

    @Attribute(name = "Id", required = false)
    private String identificador; // Id

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "verAplic")
    private String versaoAplicacao; // verAplic

    @Element(name = "cOrgao")
    private DFUnidadeFederativa orgao; // cOrgao

    @Element(name = "cStat")
    private String status; // cStat

    @Element(name = "xMotivo")
    private String motivo; // xMotivo

    @Element(name = "chNFCom", required = false)
    private String chave; // chNFCom

    @Element(name = "tpEvento", required = false)
    private String codigoEvento; // tpEvento

    @Element(name = "xEvento", required = false)
    private String descricaoEvento; // xEvento

    @Element(name = "nSeqEvento", required = false)
    private Integer numeroSequencialEvento; // nSeqEvento

    @Element(name = "dhRegEvento", required = false)
    private ZonedDateTime dataHoraRegistro; // dhRegEvento

    @Element(name = "nProt", required = false)
    private String numeroProtocolo; // nProt

    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Identificador da TAG assinada
     * <p>Tag {@code Id}.</p>
     */
    public void setIdentificador(final String identificador) {
        this.identificador = identificador;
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

    public String getVersaoAplicacao() {
        return this.versaoAplicacao;
    }

    /**
     * Versão do Aplicativo que recebeu o Evento
     * <p>Tag {@code verAplic}.</p>
     */
    public void setVersaoAplicacao(final String versaoAplicacao) {
        this.versaoAplicacao = versaoAplicacao;
    }

    public DFUnidadeFederativa getOrgao() {
        return this.orgao;
    }

    /**
     * Código do órgão de recepção do Evento
     * <p>Tag {@code cOrgao}.</p>
     */
    public void setOrgao(final DFUnidadeFederativa orgao) {
        this.orgao = orgao;
    }

    public String getStatus() {
        return this.status;
    }

    /**
     * Código do status da registro do Evento
     * <p>Tag {@code cStat}.</p>
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    public String getMotivo() {
        return this.motivo;
    }

    /**
     * Descrição literal do status do registro do Evento
     * <p>Tag {@code xMotivo}.</p>
     */
    public void setMotivo(final String motivo) {
        this.motivo = motivo;
    }

    public String getChave() {
        return this.chave;
    }

    /**
     * Chave de Acesso NFCom vinculada
     * <p>Tag {@code chNFCom}.</p>
     */
    public void setChave(final String chave) {
        this.chave = chave;
    }

    public String getCodigoEvento() {
        return this.codigoEvento;
    }

    /**
     * Tipo do Evento vinculado
     * <p>Tag {@code tpEvento}.</p>
     */
    public void setCodigoEvento(final String codigoEvento) {
        this.codigoEvento = codigoEvento;
    }

    public String getDescricaoEvento() {
        return this.descricaoEvento;
    }

    /**
     * Descrição do Evento
     * <p>Tag {@code xEvento}.</p>
     */
    public void setDescricaoEvento(final String descricaoEvento) {
        this.descricaoEvento = descricaoEvento;
    }

    public Integer getNumeroSequencialEvento() {
        return this.numeroSequencialEvento;
    }

    /**
     * Seqüencial do evento
     * <p>Tag {@code nSeqEvento}.</p>
     */
    public void setNumeroSequencialEvento(final Integer numeroSequencialEvento) {
        this.numeroSequencialEvento = numeroSequencialEvento;
    }

    public ZonedDateTime getDataHoraRegistro() {
        return this.dataHoraRegistro;
    }

    /**
     * Data e Hora de do recebimento do evento ou do registro do evento
     * <p>Tag {@code dhRegEvento}.</p>
     */
    public void setDataHoraRegistro(final ZonedDateTime dataHoraRegistro) {
        this.dataHoraRegistro = dataHoraRegistro;
    }

    public String getNumeroProtocolo() {
        return this.numeroProtocolo;
    }

    /**
     * Número do protocolo de registro do evento
     * <p>Tag {@code nProt}.</p>
     */
    public void setNumeroProtocolo(final String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }
}
