package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de processo judicial</h1>
 * Tipo {@code TProcesso} da NFCom.
 */
public enum NFComTipoProcesso {

    SEFAZ("0", "SEFAZ"),
    JUSTICA_FEDERAL("1", "Justiça Federal"),
    JUSTICA_ESTADUAL("2", "Justiça Estadual");

    private final String codigo;
    private final String descricao;

    NFComTipoProcesso(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoProcesso valueOfCodigo(final String codigo) {
        for (final NFComTipoProcesso item : NFComTipoProcesso.values()) {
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
