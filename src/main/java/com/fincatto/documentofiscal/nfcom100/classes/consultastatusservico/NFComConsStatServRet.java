package com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico;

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
 * <h1>Resultado da Consulta do Status do Serviço NFCom</h1>
 * Grupo {@code retConsStatServNFCom} da NFCom.
 */
@Root(name = "retConsStatServNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComConsStatServRet extends DFBase {

    private static final long serialVersionUID = 5473753368912417610L;

    @Attribute(name = "versao", required = false)
    private String versao; // versao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "verAplic")
    private String versaoAplicacao; // verAplic

    @Element(name = "cStat")
    private String status; // cStat

    @Element(name = "xMotivo")
    private String motivo; // xMotivo

    @Element(name = "cUF")
    private DFUnidadeFederativa codigoUF; // cUF

    @Element(name = "dhRecbto")
    private ZonedDateTime dataRecebimento; // dhRecbto

    @Element(name = "tMed", required = false)
    private String tempoMedio; // tMed

    @Element(name = "dhRetorno", required = false)
    private ZonedDateTime dataRetorno; // dhRetorno

    @Element(name = "xObs", required = false)
    private String observacao; // xObs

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
     * Versão do Aplicativo que processou a NFCom
     * <p>Tag {@code verAplic}.</p>
     */
    public void setVersaoAplicacao(final String versaoAplicacao) {
        this.versaoAplicacao = versaoAplicacao;
    }

    public String getStatus() {
        return this.status;
    }

    /**
     * Código do status da mensagem enviada
     * <p>Tag {@code cStat}.</p>
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    public String getMotivo() {
        return this.motivo;
    }

    /**
     * Descrição literal do status do serviço solicitado
     * <p>Tag {@code xMotivo}.</p>
     */
    public void setMotivo(final String motivo) {
        this.motivo = motivo;
    }

    public DFUnidadeFederativa getCodigoUF() {
        return this.codigoUF;
    }

    /**
     * Código da UF responsável pelo serviço
     * <p>Tag {@code cUF}.</p>
     */
    public void setCodigoUF(final DFUnidadeFederativa codigoUF) {
        this.codigoUF = codigoUF;
    }

    public ZonedDateTime getDataRecebimento() {
        return this.dataRecebimento;
    }

    /**
     * Data e hora de recebimento
     * <p>Tag {@code dhRecbto}.</p>
     */
    public void setDataRecebimento(final ZonedDateTime dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
    }

    public String getTempoMedio() {
        return this.tempoMedio;
    }

    /**
     * Tempo médio de resposta do serviço (em segundos)
     * <p>Tag {@code tMed}.</p>
     */
    public void setTempoMedio(final String tempoMedio) {
        this.tempoMedio = tempoMedio;
    }

    public ZonedDateTime getDataRetorno() {
        return this.dataRetorno;
    }

    /**
     * Data e hora previstas para o retorno do serviço
     * <p>Tag {@code dhRetorno}.</p>
     */
    public void setDataRetorno(final ZonedDateTime dataRetorno) {
        this.dataRetorno = dataRetorno;
    }

    public String getObservacao() {
        return this.observacao;
    }

    /**
     * Informações adicionais para o Contribuinte
     * <p>Tag {@code xObs}.</p>
     */
    public void setObservacao(final String observacao) {
        this.observacao = observacao;
    }
}
