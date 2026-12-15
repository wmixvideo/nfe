package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo Modelo NF papel</h1>
 * Tipo {@code TModNFPapel} da NFCom.
 */
public enum NFComModeloNotaReferenciada {

    NOTA_FISCAL_SERVICO_COMUNICACAO("21", "Nota Fiscal de Serviço de Comunicação (modelo 21)"),
    NOTA_FISCAL_SERVICO_TELECOMUNICACAO("22", "Nota Fiscal de Serviço de Telecomunicação (modelo 22)");

    private final String codigo;
    private final String descricao;

    NFComModeloNotaReferenciada(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComModeloNotaReferenciada valueOfCodigo(final String codigo) {
        for (final NFComModeloNotaReferenciada item : NFComModeloNotaReferenciada.values()) {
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
