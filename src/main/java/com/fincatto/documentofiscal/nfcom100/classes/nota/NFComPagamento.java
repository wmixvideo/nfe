package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados de cada pagamento previsto</h1>
 * Grupo {@code pgto} da NFCom.
 */
@Root(name = "pgto")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComPagamento extends DFBase {

    private static final long serialVersionUID = -2740750000538059943L;

    @Element(name = "tpMeioPgto")
    private String tipoMeioPagamento; // tpMeioPgto

    @Element(name = "CNPJReceb")
    private String cnpjRecebedor; // CNPJReceb

    @Element(name = "CNPJBasePSP")
    private String cnpjBasePSP; // CNPJBasePSP

    @Attribute(name = "nPag")
    private String numeroPagamento; // nPag

    @Attribute(name = "idTransacao")
    private String identificadorTransacao; // idTransacao

    public String getTipoMeioPagamento() {
        return this.tipoMeioPagamento;
    }

    /**
     * Código do meio de pagamento (ver IT DFe 2026.001)
     * <p>Tag {@code tpMeioPgto}.</p>
     */
    public void setTipoMeioPagamento(final String tipoMeioPagamento) {
        DFStringValidador.validaIntervalo(tipoMeioPagamento, 2, 2, "Código do meio de pagamento (ver IT DFe 2026", true);
        this.tipoMeioPagamento = tipoMeioPagamento;
    }

    public String getCnpjRecebedor() {
        return this.cnpjRecebedor;
    }

    /**
     * CNPJ do recebedor do pagamento Informar zeros não significativos
     * <p>Tag {@code CNPJReceb}.</p>
     */
    public void setCnpjRecebedor(final String cnpjRecebedor) {
        DFStringValidador.cnpj(cnpjRecebedor, "CNPJ do recebedor do pagamento");
        this.cnpjRecebedor = cnpjRecebedor;
    }

    public String getCnpjBasePSP() {
        return this.cnpjBasePSP;
    }

    /**
     * CNPJ base da instituição financeira ou de pagamento Informar zeros não significativos
     * <p>Tag {@code CNPJBasePSP}.</p>
     */
    public void setCnpjBasePSP(final String cnpjBasePSP) {
        DFStringValidador.validaIntervalo(cnpjBasePSP, 8, 8, "CNPJ base da instituição financeira ou de pagamento");
        this.cnpjBasePSP = cnpjBasePSP;
    }

    public String getNumeroPagamento() {
        return this.numeroPagamento;
    }

    /**
     * Número sequencial do pagamento (1 a 990)
     * <p>Tag {@code nPag}.</p>
     */
    public void setNumeroPagamento(final String numeroPagamento) {
        DFStringValidador.validaIntervalo(numeroPagamento, 1, 3, "Número sequencial do pagamento", true);
        if (numeroPagamento != null && !numeroPagamento.matches("[1-9][0-9]{0,1}|[1-8][0-9]{2}|9[0-8][0-9]|990")) {
            throw new IllegalStateException(String.format("Número sequencial do pagamento (%s) fora do padrao do XSD", numeroPagamento));
        }
        this.numeroPagamento = numeroPagamento;
    }

    public String getIdentificadorTransacao() {
        return this.identificadorTransacao;
    }

    /**
     * ID específico da transação financeira conforme o meio de pagamento
     * <p>Tag {@code idTransacao}.</p>
     */
    public void setIdentificadorTransacao(final String identificadorTransacao) {
        DFStringValidador.validaIntervalo(identificadorTransacao, 2, 35, "ID específico da transação financeira conforme o meio de pagamento");
        this.identificadorTransacao = identificadorTransacao;
    }

}
