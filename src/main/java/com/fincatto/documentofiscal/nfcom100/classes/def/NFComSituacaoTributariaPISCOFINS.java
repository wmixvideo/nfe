package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Classificação tributária (CST) do PIS e da COFINS na NFCom</h1>
 */
public enum NFComSituacaoTributariaPISCOFINS {

    CST_01("01", "Tributável com alíquota básica"),
    CST_02("02", "Tributável com alíquota diferenciada"),
    CST_06("06", "Tributável com alíquota zero"),
    CST_07("07", "Operação isenta de contribuição"),
    CST_08("08", "Operação sem incidência da contribuição"),
    CST_09("09", "Operação com suspensão da contribuição"),
    CST_49("49", "Outras operações de saída");

    private final String codigo;
    private final String descricao;

    NFComSituacaoTributariaPISCOFINS(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComSituacaoTributariaPISCOFINS valueOfCodigo(final String codigo) {
        for (final NFComSituacaoTributariaPISCOFINS item : NFComSituacaoTributariaPISCOFINS.values()) {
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
