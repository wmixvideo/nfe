package com.fincatto.documentofiscal.nfe400.classes;

/**
 * tpIdentProd - Tipo da Identificação do Produto.
 */
public enum NFTipoIdentificacaoProduto {

    RENAVAM("01", "RENAVAM"),
    TIE_PRPM("02", "TIE / PRPM (Embarca\u00e7\u00f5es)"),
    RAB("03", "RAB (Aeronaves)"),
    IMEI("04", "IMEI (Celulares / Dispositivos m\u00f3veis)"),
    NUMERO_SERIE("05", "N\u00famero de S\u00e9rie / NS (M\u00e1quinas, equipamentos, eletr\u00f4nicos)"),
    RASTREAMENTO_FABRICANTE_ORGAO("90", "Numera\u00e7\u00e3o ou sistema de rastreamento fornecido por fabricante, \u00f3rg\u00e3o p\u00fablico ou entidade reconhecida"),
    OUTRA_FORMA_COMPROVACAO("91", "Outra forma de comprova\u00e7\u00e3o"),
    SEM_CONTROLE_IDENTIFICACAO("99", "Sem controle de identifica\u00e7\u00e3o");

    private final String codigo;
    private final String descricao;

    NFTipoIdentificacaoProduto(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFTipoIdentificacaoProduto valueOfCodigo(final String codigo) {
        for (final NFTipoIdentificacaoProduto tipo : NFTipoIdentificacaoProduto.values()) {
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
