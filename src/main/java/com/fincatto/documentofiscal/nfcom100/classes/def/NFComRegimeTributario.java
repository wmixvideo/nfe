package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo Código Regime Tributário</h1>
 * Tipo {@code TCRT} da NFCom.
 */
public enum NFComRegimeTributario {

    SIMPLES_NACIONAL("1", "Simples Nacional"),
    SIMPLES_NACIONAL_EXCESSO_SUBLIMITE("2", "Simples Nacional, excesso sublimite de receita bruta"),
    REGIME_NORMAL("3", "Regime Normal");

    private final String codigo;
    private final String descricao;

    NFComRegimeTributario(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComRegimeTributario valueOfCodigo(final String codigo) {
        for (final NFComRegimeTributario item : NFComRegimeTributario.values()) {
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
