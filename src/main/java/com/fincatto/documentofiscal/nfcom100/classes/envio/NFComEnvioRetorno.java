package com.fincatto.documentofiscal.nfcom100.classes.envio;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocolo;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tipo Retorno do Pedido de Autorização da Nota Fiscal Fatura de Serviços de Comunicação Eletrônica</h1>
 * Grupo {@code retNFCom} da NFCom.
 */
@Root(name = "retNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComEnvioRetorno extends DFBase {

    private static final long serialVersionUID = 1447690539933062361L;

    @Attribute(name = "versao", required = false)
    private String versao; // versao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "cUF")
    private DFUnidadeFederativa codigoUF; // cUF

    @Element(name = "verAplic")
    private String versaoAplicacao; // verAplic

    @Element(name = "cStat")
    private String status; // cStat

    @Element(name = "xMotivo")
    private String motivo; // xMotivo

    @Element(name = "protNFCom", required = false)
    private NFComProtocolo protocolo; // protNFCom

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

    public DFUnidadeFederativa getCodigoUF() {
        return this.codigoUF;
    }

    /**
     * Identificação da UF
     * <p>Tag {@code cUF}.</p>
     */
    public void setCodigoUF(final DFUnidadeFederativa codigoUF) {
        this.codigoUF = codigoUF;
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

    public NFComProtocolo getProtocolo() {
        return this.protocolo;
    }

    /**
     * Reposta ao processamento da NFCom
     * <p>Tag {@code protNFCom}.</p>
     */
    public void setProtocolo(final NFComProtocolo protocolo) {
        this.protocolo = protocolo;
    }
}
