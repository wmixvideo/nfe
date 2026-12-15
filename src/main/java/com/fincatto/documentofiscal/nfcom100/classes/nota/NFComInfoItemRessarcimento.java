package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoRessarcimento;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.time.LocalDate;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de Informações detalhadas de item de cClass de Ressarcimento</h1>
 * Grupo {@code gRessarc} da NFCom.
 */
@Root(name = "gRessarc")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemRessarcimento extends DFBase {

    private static final long serialVersionUID = -2823975023863703785L;

    @Element(name = "tpRessarc")
    private NFComTipoRessarcimento tipoRessarcimento; // tpRessarc

    @Element(name = "dRef")
    private LocalDate dataReferencia; // dRef

    @Element(name = "nProcesso", required = false)
    private String numeroProcesso; // nProcesso

    @Element(name = "nProtReclama", required = false)
    private String numeroProtocoloReclamacao; // nProtReclama

    @Element(name = "xObs", required = false)
    private String observacao; // xObs

    public NFComTipoRessarcimento getTipoRessarcimento() {
        return this.tipoRessarcimento;
    }

    /**
     * Tipo de Ressarcimento 1 - Cobrança Indevida 2 - Interrupção 99 - Outros
     * <p>Tag {@code tpRessarc}.</p>
     */
    public void setTipoRessarcimento(final NFComTipoRessarcimento tipoRessarcimento) {
        this.tipoRessarcimento = tipoRessarcimento;
    }

    public LocalDate getDataReferencia() {
        return this.dataReferencia;
    }

    /**
     * Data de referencia Formato AAAA-MM-DD
     * <p>Tag {@code dRef}.</p>
     */
    public void setDataReferencia(final LocalDate dataReferencia) {
        this.dataReferencia = dataReferencia;
    }

    public String getNumeroProcesso() {
        return this.numeroProcesso;
    }

    /**
     * Número do Processo
     * <p>Tag {@code nProcesso}.</p>
     */
    public void setNumeroProcesso(final String numeroProcesso) {
        DFStringValidador.validaIntervalo(numeroProcesso, 1, 60, "Número do Processo");
        this.numeroProcesso = numeroProcesso;
    }

    public String getNumeroProtocoloReclamacao() {
        return this.numeroProtocoloReclamacao;
    }

    /**
     * Número do protocolo de reclamação
     * <p>Tag {@code nProtReclama}.</p>
     */
    public void setNumeroProtocoloReclamacao(final String numeroProtocoloReclamacao) {
        DFStringValidador.validaIntervalo(numeroProtocoloReclamacao, 1, 60, "Número do protocolo de reclamação");
        this.numeroProtocoloReclamacao = numeroProtocoloReclamacao;
    }

    public String getObservacao() {
        return this.observacao;
    }

    /**
     * Observações sobre o processo de ressarcimento
     * <p>Tag {@code xObs}.</p>
     */
    public void setObservacao(final String observacao) {
        DFStringValidador.validaIntervalo(observacao, 15, 100, "Observações sobre o processo de ressarcimento");
        this.observacao = observacao;
    }

}
