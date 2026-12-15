package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de Regime de Apuração do IBS e da CBS</h1>
 * Tipo {@code TRegimeIBSCBS} da NFCom.
 */
public enum NFComRegimeIBSCBS {

    SIMPLES_NACIONAL_REGIME_REGULAR("1", "Contribuinte do Simples Nacional (CRT=1 ou 2) com opção pelo regime regular do IBS e da CBS"),
    REGIME_NORMAL_OPCAO_PENDENTE_SIMPLES_NACIONAL("2", "Contribuinte do Regime Normal (CRT=3) com opção pendente pelo CRT=1 - Simples Nacional sem regime regular do IBS e da CBS"),
    REGIME_NORMAL_OPCAO_PENDENTE_SIMPLES_NACIONAL_EXCESSO_SUBLIMITE("3", "Contribuinte do Regime Normal (CRT=3) com opção pendente pelo CRT=2 - Simples Nacional, excesso sublimite de receita bruta sem regime regular do IBS e da CBS"),
    REGIME_NORMAL_OPCAO_PENDENTE_SIMPLES_NACIONAL_REGIME_REGULAR("4", "Contribuinte do Regime Normal (CRT=3) com opção pendente pelo Simples Nacional (CRT=1 ou 2), com regime regular do IBS e da CBS");

    private final String codigo;
    private final String descricao;

    NFComRegimeIBSCBS(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComRegimeIBSCBS valueOfCodigo(final String codigo) {
        for (final NFComRegimeIBSCBS item : NFComRegimeIBSCBS.values()) {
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
