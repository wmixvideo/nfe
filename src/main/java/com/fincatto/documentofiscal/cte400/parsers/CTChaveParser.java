package com.fincatto.documentofiscal.cte400.parsers;

import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.cte.CTTipoEmissao;
import com.fincatto.documentofiscal.utils.DFUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;

public class CTChaveParser {

    private final String chave;

    public CTChaveParser(final String chave) {
        this.chave = StringUtils.stripToEmpty(chave).replaceAll("[^A-Za-z0-9]", "").toUpperCase();
        if (this.chave.length() != 44) {
            throw new IllegalArgumentException(String.format("A chave deve ter exatos 44 caracteres alfanuméricos: %s", chave));
        }
    }

    public String getChave() {
        return chave;
    }

    public DFUnidadeFederativa getNFUnidadeFederativa() {
        return DFUnidadeFederativa.valueOfCodigo(this.chave.substring(0, 2));
    }

    public LocalDate getDataEmissao() {
        return LocalDate.of(this.getDataEmissaoAno(), this.getDataEmissaoMes(), 1);
    }

    private int getDataEmissaoMes() {
        return Integer.parseInt(this.chave.substring(4, 6));
    }

    private int getDataEmissaoAno() {
        return 2000 + Integer.parseInt(this.chave.substring(2, 4));
    }

    /**
     * @return CNPJ do emitente ou nulo, se o emitente for pessoa física.
     */
    public String getCnpjEmitente() {
        return this.isEmitentePessoaFisica() ? null : this.chave.substring(6, 20);
    }

    /**
     * @return CPF do emitente ou nulo, se o emitente for pessoa jurídica.
     */
    public String getCpfEmitente() {
        return this.isEmitentePessoaFisica() ? this.chave.substring(9, 20) : null;
    }

    /**
     * O CT-e (modelo 57) de emitente pessoa física usa a faixa de séries 920-969.
     */
    public boolean isEmitentePessoaFisica() {
        return DFModelo.CTE.equals(this.getModelo()) && this.getSerie().matches("9[2-6][0-9]") && DFUtils.isCpfValido(this.chave.substring(9, 20));
    }

    public DFModelo getModelo() {
        return DFModelo.valueOfCodigo(this.chave.substring(20, 22));
    }

    public String getSerie() {
        return this.chave.substring(22, 25);
    }

    public String getNumero() {
        return this.chave.substring(25, 34);
    }

    public CTTipoEmissao getFormaEmissao() {
        return CTTipoEmissao.valueOfCodigo(this.chave.substring(34, 35));
    }

    public String getCodigoNumerico() {
        return this.chave.substring(35, 43);
    }

    public String getDV() {
        return this.chave.substring(43, 44);
    }

    public boolean isEmitidaContingenciaSCVSP() {
        return getFormaEmissao() == CTTipoEmissao.CONTINGENCIA_SVCSP;
    }

    public boolean isEmitidaContingenciaSCVRS() {
        return getFormaEmissao() == CTTipoEmissao.CONTINGENCIA_SVCRS;
    }

    public String getFormatado() {
        return this.chave.replaceFirst("(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})", "$1 $2 $3 $4 $5 $6 $7 $8 $9 $10 $11");
    }
}
