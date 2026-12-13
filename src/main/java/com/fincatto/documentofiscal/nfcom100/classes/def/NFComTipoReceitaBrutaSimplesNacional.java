package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de Receita Bruta do Simples Nacional</h1>
 * Tipo {@code TRBSN} da NFCom (tag {@code tpRBSN} do evento de Tributação do Simples Nacional).
 */
public enum NFComTipoReceitaBrutaSimplesNacional {

    NAO_E_RECEITA_BRUTA("0", "Não é receita bruta"),
    RECEITA_BRUTA_INTERNA("1", "Receita bruta - interna"),
    RECEITA_BRUTA_INTERNA_SEM_CALCULO_IBS_CBS("2", "Receita bruta - interna sem cálculo de IBS e CBS"),
    RECEITA_BRUTA_EXPORTACAO_DIRETA("3", "Receita bruta - exportação direta"),
    RECEITA_BRUTA_EXPORTACAO_INDIRETA("4", "Receita bruta - exportação indireta"),
    RECEITA_BRUTA_MERCADO_INTERNO_E_EXPORTACAO("5", "Receita bruta - mercado interno e exportação"),
    FORNECIMENTO_INCOMPATIVEL_COM_SN("9", "Fornecimento incompatível com SN");

    private final String codigo;
    private final String descricao;

    NFComTipoReceitaBrutaSimplesNacional(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoReceitaBrutaSimplesNacional valueOfCodigo(final String codigo) {
        for (final NFComTipoReceitaBrutaSimplesNacional item : NFComTipoReceitaBrutaSimplesNacional.values()) {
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
