package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo Pagamento ou Pagamento Antecipado</h1>
 * Tipo {@code TPagAnt} da NFCom.
 */
public enum NFComTipoPagamentoAntecipado {

    PAGAMENTO_ANTECIPADO_SERVICO_NAO_CONTINUADO("1", "Pagamento Antecipado de Serviços Não Continuados"),
    PAGAMENTO_SERVICO_CONTINUADO("2", "Pagamento de serviços continuados (antes da prestação)"),
    FORNECIMENTO_PAGAMENTO_REALIZADO_ANTERIORMENTE("3", "Fornecimento com pagamento realizado anteriormente");

    private final String codigo;
    private final String descricao;

    NFComTipoPagamentoAntecipado(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoPagamentoAntecipado valueOfCodigo(final String codigo) {
        for (final NFComTipoPagamentoAntecipado item : NFComTipoPagamentoAntecipado.values()) {
            if (item.getCodigo().equals(codigo)) {
                return item;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return this.codigo + " - " + this.descricao;
    }
}
