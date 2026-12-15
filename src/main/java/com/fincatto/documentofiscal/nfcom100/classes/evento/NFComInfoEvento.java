package com.fincatto.documentofiscal.nfcom100.classes.evento;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;
import java.time.ZonedDateTime;

/**
 * <h1>Informações do evento</h1>
 * Grupo {@code infEvento} da NFCom.
 */
@Root(name = "infEvento")
@Namespace(reference = NFComConfig.NAMESPACE)
public class NFComInfoEvento extends DFBase {

    private static final long serialVersionUID = 6397795042671364595L;

    @Attribute(name = "Id")
    private String identificador; // Id

    @Element(name = "cOrgao")
    private DFUnidadeFederativa orgao; // cOrgao

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "CNPJ")
    private String cnpj; // CNPJ

    @Element(name = "chNFCom")
    private String chave; // chNFCom

    @Element(name = "dhEvento")
    private ZonedDateTime dataHoraEvento; // dhEvento

    @Element(name = "tpEvento")
    private String codigoEvento; // tpEvento

    @Element(name = "nSeqEvento")
    private Integer numeroSequencialEvento; // nSeqEvento

    @Element(name = "detEvento")
    private NFComDetalhamentoEvento detalheEvento; // detEvento

    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Identificador da TAG a ser assinada
     * <p>Tag {@code Id}.</p>
     */
    public void setIdentificador(final String identificador) {
        DFStringValidador.exatamente55(identificador, "Identificador da TAG a ser assinada");
        this.identificador = identificador;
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

    public String getCnpj() {
        return this.cnpj;
    }

    /**
     * CNPJ do emissor do evento
     * <p>Tag {@code CNPJ}.</p>
     */
    public void setCnpj(final String cnpj) {
        DFStringValidador.cnpj(cnpj, "CNPJ do emissor do evento");
        this.cnpj = cnpj;
    }

    public String getChave() {
        return this.chave;
    }

    /**
     * Chave de Acesso da NFCom vinculada ao evento
     * <p>Tag {@code chNFCom}.</p>
     */
    public void setChave(final String chave) {
        DFStringValidador.exatamente44(chave, "Chave de Acesso da NFCom vinculada ao evento");
        this.chave = chave;
    }

    public ZonedDateTime getDataHoraEvento() {
        return this.dataHoraEvento;
    }

    /**
     * Data e Hora do Evento
     * <p>Tag {@code dhEvento}.</p>
     */
    public void setDataHoraEvento(final ZonedDateTime dataHoraEvento) {
        this.dataHoraEvento = dataHoraEvento;
    }

    public String getCodigoEvento() {
        return this.codigoEvento;
    }

    /**
     * Tipo do Evento
     * <p>Tag {@code tpEvento}.</p>
     */
    public void setCodigoEvento(final String codigoEvento) {
        DFStringValidador.exatamente6N(codigoEvento, "Tipo do Evento");
        this.codigoEvento = codigoEvento;
    }

    public Integer getNumeroSequencialEvento() {
        return this.numeroSequencialEvento;
    }

    /**
     * Seqüencial do evento para o mesmo tipo de evento
     * <p>Tag {@code nSeqEvento}.</p>
     */
    public void setNumeroSequencialEvento(final Integer numeroSequencialEvento) {
        DFIntegerValidador.tamanho1a3(numeroSequencialEvento, "Seqüencial do evento para o mesmo tipo de evento");
        this.numeroSequencialEvento = numeroSequencialEvento;
    }

    public NFComDetalhamentoEvento getDetalheEvento() {
        return this.detalheEvento;
    }

    /**
     * Detalhamento do evento específico
     * <p>Tag {@code detEvento}.</p>
     */
    public void setDetalheEvento(final NFComDetalhamentoEvento detalheEvento) {
        this.detalheEvento = detalheEvento;
    }
}
