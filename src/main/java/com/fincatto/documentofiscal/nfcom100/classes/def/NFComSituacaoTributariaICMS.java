package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Classificação tributária (CST) do ICMS nos grupos de imposto do item da NFCom</h1>
 */
public enum NFComSituacaoTributariaICMS {

    CST_00("00", "Tributação normal ICMS"),
    CST_20("20", "Tributação com BC reduzida do ICMS"),
    CST_40("40", "Isenta"),
    CST_41("41", "Não tributada"),
    CST_51("51", "Diferimento"),
    CST_90("90", "ICMS outros");

    private final String codigo;
    private final String descricao;

    NFComSituacaoTributariaICMS(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComSituacaoTributariaICMS valueOfCodigo(final String codigo) {
        for (final NFComSituacaoTributariaICMS item : NFComSituacaoTributariaICMS.values()) {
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
