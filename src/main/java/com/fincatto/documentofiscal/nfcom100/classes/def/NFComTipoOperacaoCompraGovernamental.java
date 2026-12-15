package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo da Operação com Ente Governamental</h1>
 * Tipo {@code TOperCompraGov} da NFCom.
 */
public enum NFComTipoOperacaoCompraGovernamental {

    FORNECIMENTO_PAGAMENTO_POSTERIOR("1", "Fornecimento com pagamento posterior"),
    RECEBIMENTO_PAGAMENTO_FORNECIMENTO_REALIZADO("2", "Recebimento do pagamento com fornecimento já realizado"),
    FORNECIMENTO_PAGAMENTO_REALIZADO("3", "Fornecimento com pagamento já realizado"),
    RECEBIMENTO_PAGAMENTO_FORNECIMENTO_POSTERIOR("4", "Recebimento do pagamento com fornecimento posterior");

    private final String codigo;
    private final String descricao;

    NFComTipoOperacaoCompraGovernamental(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoOperacaoCompraGovernamental valueOfCodigo(final String codigo) {
        for (final NFComTipoOperacaoCompraGovernamental item : NFComTipoOperacaoCompraGovernamental.values()) {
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
