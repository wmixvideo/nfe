package com.fincatto.documentofiscal.nfcom100.classes.nota.consulta;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import java.time.ZonedDateTime;

/**
 * <h1>Evento da NFCom processado (evento e retorno)</h1>
 * Grupo {@code procEventoNFCom} da NFCom.
 */
@Root(name = "procEventoNFCom")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComProtocoloEvento extends DFBase {

    private static final long serialVersionUID = 6600464267496769498L;

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Attribute(name = "ipTransmissor", required = false)
    private String ipTransmissor; // ipTransmissor

    @Attribute(name = "nPortaCon", required = false)
    private String portaConexao; // nPortaCon

    @Attribute(name = "dhConexao", required = false)
    private ZonedDateTime dataHoraConexao; // dhConexao

    @Element(name = "eventoNFCom")
    private NFComEvento evento; // eventoNFCom

    @Element(name = "retEventoNFCom")
    private NFComEventoRetorno eventoRetorno; // retEventoNFCom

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

    public String getIpTransmissor() {
        return this.ipTransmissor;
    }

    /**
     * IP do transmissor do documento fiscal para o ambiente autorizador
     * <p>Tag {@code ipTransmissor}.</p>
     */
    public void setIpTransmissor(final String ipTransmissor) {
        this.ipTransmissor = ipTransmissor;
    }

    public String getPortaConexao() {
        return this.portaConexao;
    }

    /**
     * Porta de origem utilizada na conexão (De 0 a 65535)
     * <p>Tag {@code nPortaCon}.</p>
     */
    public void setPortaConexao(final String portaConexao) {
        DFStringValidador.validaIntervalo(portaConexao, 1, 5, "Porta de origem utilizada na conexão", true);
        this.portaConexao = portaConexao;
    }

    public ZonedDateTime getDataHoraConexao() {
        return this.dataHoraConexao;
    }

    /**
     * Data e Hora da Conexão de Origem
     * <p>Tag {@code dhConexao}.</p>
     */
    public void setDataHoraConexao(final ZonedDateTime dataHoraConexao) {
        this.dataHoraConexao = dataHoraConexao;
    }

    public NFComEvento getEvento() {
        return this.evento;
    }

    /**
     * Evento da NFCom
     * <p>Tag {@code eventoNFCom}.</p>
     */
    public void setEvento(final NFComEvento evento) {
        this.evento = evento;
    }

    public NFComEventoRetorno getEventoRetorno() {
        return this.eventoRetorno;
    }

    /**
     * Retorno do evento da NFCom
     * <p>Tag {@code retEventoNFCom}.</p>
     */
    public void setEventoRetorno(final NFComEventoRetorno eventoRetorno) {
        this.eventoRetorno = eventoRetorno;
    }
}
