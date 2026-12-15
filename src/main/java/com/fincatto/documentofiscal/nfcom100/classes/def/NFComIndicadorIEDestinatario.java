package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo indicador da IE do Destinatário</h1>
 * Tipo {@code TIndIEDest} da NFCom.
 */
public enum NFComIndicadorIEDestinatario {

    CONTRIBUINTE_ICMS("1", "Contribuinte ICMS (informar a IE do destinatário)"),
    CONTRIBUINTE_ISENTO_INSCRICAO("2", "Contribuinte isento de Inscrição no cadastro de Contribuintes do ICMS"),
    NAO_CONTRIBUINTE("9", "Não Contribuinte, que pode ou não possuir Inscrição Estadual no Cadastro de Contribuintes do ICMS");

    private final String codigo;
    private final String descricao;

    NFComIndicadorIEDestinatario(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComIndicadorIEDestinatario valueOfCodigo(final String codigo) {
        for (final NFComIndicadorIEDestinatario item : NFComIndicadorIEDestinatario.values()) {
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
