package com.fincatto.documentofiscal.nfe400.classes;

/**
 * indRefPerda - Indicador do tributo a ser estornado do DF-e referenciado.
 */
public enum NFIndicadorTributoEstornoPerda {

    IBS_CBS("1", "IBS/CBS"),
    ICMS("2", "ICMS"),
    IBS_CBS_ICMS("3", "IBS/CBS e ICMS");

    private final String codigo;
    private final String descricao;

    NFIndicadorTributoEstornoPerda(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFIndicadorTributoEstornoPerda valueOfCodigo(final String codigo) {
        for (final NFIndicadorTributoEstornoPerda tipo : NFIndicadorTributoEstornoPerda.values()) {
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
