package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo utilizacao</h1>
 * Tipo {@code TUtilizacao} da NFCom.
 */
public enum NFComTipoServicoUtilizado {

    TELEFONIA("1", "Telefonia"),
    COMUNICACAO_DADOS("2", "Comunicação de dados"),
    TV_POR_ASSINATURA("3", "TV por Assinatura"),
    PROVIMENTO_ACESSO_INTERNET("4", "Provimento de acesso à Internet"),
    MULTIMIDIA("5", "Multimídia"),
    OUTROS("6", "Outros"),
    VARIOS("7", "Vários");

    private final String codigo;
    private final String descricao;

    NFComTipoServicoUtilizado(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoServicoUtilizado valueOfCodigo(final String codigo) {
        for (final NFComTipoServicoUtilizado item : NFComTipoServicoUtilizado.values()) {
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
