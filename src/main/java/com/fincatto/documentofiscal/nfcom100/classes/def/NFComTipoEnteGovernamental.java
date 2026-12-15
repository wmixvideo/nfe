package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo de Ente Governamental</h1>
 * Tipo {@code TEnteGov} da NFCom.
 */
public enum NFComTipoEnteGovernamental {

    UNIAO("1", "União"),
    ESTADOS("2", "Estados"),
    DISTRITO_FEDERAL("3", "Distrito Federal"),
    MUNICIPIOS("4", "Municípios"),
    CONSORCIO_PUBLICO("5", "Consórcio Público"),
    COMITE_GESTOR_DO_IBS("6", "Comitê Gestor do IBS");

    private final String codigo;
    private final String descricao;

    NFComTipoEnteGovernamental(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoEnteGovernamental valueOfCodigo(final String codigo) {
        for (final NFComTipoEnteGovernamental item : NFComTipoEnteGovernamental.values()) {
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
