package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de Faturamento da NFCom</h1>
 * Tipo {@code TFatNFCom} da NFCom.
 */
public enum NFComTipoFaturamento {

    FATURAMENTO_NORMAL("0", "Faturamento Normal"),
    FATURAMENTO_CENTRALIZADO("1", "Faturamento centralizado"),
    COFATURAMENTO("2", "Cofaturamento");

    private final String codigo;
    private final String descricao;

    NFComTipoFaturamento(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoFaturamento valueOfCodigo(final String codigo) {
        for (final NFComTipoFaturamento item : NFComTipoFaturamento.values()) {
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
