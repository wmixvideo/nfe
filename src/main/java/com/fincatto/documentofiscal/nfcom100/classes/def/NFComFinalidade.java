package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Finalidade da NFCom</h1>
 * Tipo {@code TFinNFCom} da NFCom.
 */
public enum NFComFinalidade {

    NORMAL("0", "NFCom Normal"),
    SUBSTITUICAO("3", "NFCom de Substituição"),
    AJUSTE("4", "NFCom de Ajuste");

    private final String codigo;
    private final String descricao;

    NFComFinalidade(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComFinalidade valueOfCodigo(final String codigo) {
        for (final NFComFinalidade item : NFComFinalidade.values()) {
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
