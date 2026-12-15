package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo da unidade básica de medida</h1>
 * Tipo {@code TUMedItem} da NFCom.
 */
public enum NFComUnidadeMedida {

    MINUTO("1", "Minuto"),
    MB("2", "MB"),
    GB("3", "GB"),
    UN("4", "UN");

    private final String codigo;
    private final String descricao;

    NFComUnidadeMedida(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComUnidadeMedida valueOfCodigo(final String codigo) {
        for (final NFComUnidadeMedida item : NFComUnidadeMedida.values()) {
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
