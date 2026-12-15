package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocolo;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import java.util.List;

/**
 * <h1>Retorno de Pedido de Consulta da Situação Atual da NFCom</h1>
 * Grupo {@code retConsSitNFCom} da NFCom.
 */
@Root(name = "retConsSitNFCom", strict = false)
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComNotaConsultaRetorno extends DFBase {

    private static final long serialVersionUID = 3787562490844268952L;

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

    @Element(name = "protNFCom", required = false)
    private NFComProtocolo protocolo; // protNFCom

    @ElementList(entry = "procEventoNFCom", inline = true, required = false)
    private List<NFComProtocoloEvento> protocoloEvento; // procEventoNFCom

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
     * Código da UF que atendeu a solicitação
     * <p>Tag {@code cUF}.</p>
     */
    public void setCodigoUF(final DFUnidadeFederativa codigoUF) {
        this.codigoUF = codigoUF;
    }

    public NFComProtocolo getProtocolo() {
        return this.protocolo;
    }

    /**
     * Protocolo de autorização ou denegação de uso da NFCom
     * <p>Tag {@code protNFCom}.</p>
     */
    public void setProtocolo(final NFComProtocolo protocolo) {
        this.protocolo = protocolo;
    }

    public List<NFComProtocoloEvento> getProtocoloEvento() {
        return this.protocoloEvento;
    }

    /**
     * Informações dos eventos e respectivo protocolo de registro de evento
     * <p>Tag {@code procEventoNFCom}.</p>
     */
    public void setProtocoloEvento(final List<NFComProtocoloEvento> protocoloEvento) {
        this.protocoloEvento = protocoloEvento;
    }
}
