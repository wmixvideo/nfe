package com.fincatto.documentofiscal.nfe400.classes;

/**
 * cIndOpCN - Código do tipo de operação da contranota de produtor rural.
 */
public enum NFCodigoOperacaoContranota {

    CONTRANOTA_FIXACAO("1", "Contranota de fixa\u00e7\u00e3o"),
    CONTRANOTA_SIMPLES("2", "Contranota simples"),
    ENTRADA_COMPLEMENTACAO("3", "NF-e de Entrada de complementa\u00e7\u00e3o"),
    ENTRADA_SEM_NOTA_PRODUTOR("4", "NF-e de Entrada, sem emiss\u00e3o de nota pelo produtor rural"),
    ENTRADA_COM_NOTA_POSTERIOR_PRODUTOR("5", "NF-e de Entrada, com emiss\u00e3o de nota posterior pelo produtor rural referenciando a NF-e de Entrada");

    private final String codigo;
    private final String descricao;

    NFCodigoOperacaoContranota(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFCodigoOperacaoContranota valueOfCodigo(final String codigo) {
        for (final NFCodigoOperacaoContranota tipo : NFCodigoOperacaoContranota.values()) {
            if (tipo.getCodigo().equals(codigo)) {
                return tipo;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return codigo + " - " + descricao;
    }
}
