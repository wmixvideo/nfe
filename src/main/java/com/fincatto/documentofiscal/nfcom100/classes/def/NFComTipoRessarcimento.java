package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de Ressarcimento</h1>
 * Tipo {@code TRessarcimento} da NFCom.
 */
public enum NFComTipoRessarcimento {

    COBRANCA_INDEVIDA("1", "Cobrança Indevida"),
    INTERRUPCAO("2", "Interrupção"),
    OUTROS("99", "Outros");

    private final String codigo;
    private final String descricao;

    NFComTipoRessarcimento(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoRessarcimento valueOfCodigo(final String codigo) {
        for (final NFComTipoRessarcimento item : NFComTipoRessarcimento.values()) {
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
