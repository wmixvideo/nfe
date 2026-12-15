package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo Motivo Substituição</h1>
 * Tipo {@code TMotSub} da NFCom.
 */
public enum NFComMotivoSubstituicao {

    ERRO_DE_PRECO("01", "Erro de Preço"),
    ERRO_CADASTRAL("02", "Erro Cadastral"),
    DECISAO_JUDICIAL("03", "Decisão Judicial"),
    ERRO_DE_TRIBUTACAO("04", "Erro de Tributação"),
    DESCONTINUIDADE_DO_SERVICO("05", "Descontinuidade do Serviço"),
    REGIME_ESPECIAL("06", "Regime Especial");

    private final String codigo;
    private final String descricao;

    NFComMotivoSubstituicao(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComMotivoSubstituicao valueOfCodigo(final String codigo) {
        for (final NFComMotivoSubstituicao item : NFComMotivoSubstituicao.values()) {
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
