package com.fincatto.documentofiscal.nfcom100.classes.def;

/**
 * <h1>Tipo assinante</h1>
 * Tipo {@code TAssinante} da NFCom.
 */
public enum NFComTipoAssinante {

    COMERCIAL("1", "Comercial"),
    INDUSTRIAL("2", "Industrial"),
    RESIDENCIAL_PESSOA_FISICA("3", "Residencial/Pessoa Física"),
    PRODUTOR_RURAL("4", "Produtor Rural"),
    ORGAO_ADMINISTRACAO_PUBLICA_ESTADUAL("5", "Órgão da administração pública estadual direta e suas fundações e autarquias (Convênio ICMS 107/95)"),
    PRESTADOR_SERVICO_TELECOMUNICACAO("6", "Prestador de serviço de telecomunicação responsável pelo recolhimento do imposto sobre a cessão dos meios de rede (Convênio ICMS 17/13)"),
    MISSOES_DIPLOMATICAS("7", "Missões Diplomáticas, Repartições Consulares e Organismos Internacionais (Convênio ICMS 158/94)"),
    IGREJAS_TEMPLOS("8", "Igrejas e Templos de qualquer natureza"),
    OUTROS("99", "Outros não especificados anteriormente");

    private final String codigo;
    private final String descricao;

    NFComTipoAssinante(final String codigo, final String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public static NFComTipoAssinante valueOfCodigo(final String codigo) {
        for (final NFComTipoAssinante item : NFComTipoAssinante.values()) {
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
