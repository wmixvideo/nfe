package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.time.LocalDate;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Grupo de informações do programa de fidelidade do assinante</h1>
 * Grupo {@code gFidelidade} da NFCom.
 */
@Root(name = "gFidelidade")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoFidelidade extends DFBase {

    private static final long serialVersionUID = -2385959621375666695L;

    @Element(name = "qtdSaldoPts")
    private String quantidadeSaldoPontos; // qtdSaldoPts

    @Element(name = "dRefSaldoPts")
    private LocalDate dataReferenciaSaldoPontos; // dRefSaldoPts

    @Element(name = "qtdPtsResg")
    private String quantidadePontosResgatados; // qtdPtsResg

    @Element(name = "dRefResgPts")
    private LocalDate dataReferenciaResgatePontos; // dRefResgPts

    public String getQuantidadeSaldoPontos() {
        return this.quantidadeSaldoPontos;
    }

    /**
     * Saldo de pontos do cliente na data de referência
     * <p>Tag {@code qtdSaldoPts}.</p>
     */
    public void setQuantidadeSaldoPontos(final String quantidadeSaldoPontos) {
        DFStringValidador.validaIntervalo(quantidadeSaldoPontos, 1, 20, "Saldo de pontos do cliente na data de referência", true);
        this.quantidadeSaldoPontos = quantidadeSaldoPontos;
    }

    public LocalDate getDataReferenciaSaldoPontos() {
        return this.dataReferenciaSaldoPontos;
    }

    /**
     * Data de aferição do saldo de pontos Formato AAAA-MM-DD
     * <p>Tag {@code dRefSaldoPts}.</p>
     */
    public void setDataReferenciaSaldoPontos(final LocalDate dataReferenciaSaldoPontos) {
        this.dataReferenciaSaldoPontos = dataReferenciaSaldoPontos;
    }

    public String getQuantidadePontosResgatados() {
        return this.quantidadePontosResgatados;
    }

    /**
     * Qtd de pontos resgatados na data de referência
     * <p>Tag {@code qtdPtsResg}.</p>
     */
    public void setQuantidadePontosResgatados(final String quantidadePontosResgatados) {
        DFStringValidador.validaIntervalo(quantidadePontosResgatados, 1, 20, "Qtd de pontos resgatados na data de referência", true);
        this.quantidadePontosResgatados = quantidadePontosResgatados;
    }

    public LocalDate getDataReferenciaResgatePontos() {
        return this.dataReferenciaResgatePontos;
    }

    /**
     * Data de resgate dos pontos Formato AAAA-MM-DD
     * <p>Tag {@code dRefResgPts}.</p>
     */
    public void setDataReferenciaResgatePontos(final LocalDate dataReferenciaResgatePontos) {
        this.dataReferenciaResgatePontos = dataReferenciaResgatePontos;
    }

}
