package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de emissão da NFCom</h1>
 * Tipo {@code TtpEmis} da NFCom.
 */
public enum NFComTipoEmissao {

    NORMAL("1", "Normal"),
    CONTINGENCIA("2", "Contingência");

    private final String codigo;
    private final String descricao;

    NFComTipoEmissao(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoEmissao valueOfCodigo(final String codigo) {
        for (final NFComTipoEmissao item : NFComTipoEmissao.values()) {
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
