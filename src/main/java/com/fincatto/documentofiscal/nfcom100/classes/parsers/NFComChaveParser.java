package com.fincatto.documentofiscal.nfcom100.classes.parsers;

import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraChave;
import com.fincatto.documentofiscal.utils.DFUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;

/**
 * Classe responsavel por fazer o parse da chave da NFCom.<br>
 * Composicao: cUF(2) + AAMM(4) + CNPJ(14) + mod(2) + serie(3) + nNF(9) + tpEmis(1) + nSiteAutoriz(1) + cNF(7) + cDV(1).<br>
 * Aceita chave com CNPJ alfanumerico do emitente: letras so nas posicoes 7 a 18 (raiz e ordem); os dois digitos
 * verificadores do CNPJ e o restante da chave sao numericos.
 */
public class NFComChaveParser {

    private final String chave;

    /**
     * Normaliza a chave para maiusculas e remove qualquer caractere que nao seja alfanumerico.
     */
    public NFComChaveParser(final String chave) {
        this.chave = StringUtils.stripToEmpty(chave).replaceAll("[^A-Za-z0-9]", "").toUpperCase();
        if (!this.chave.matches("\\d{6}[A-Z0-9]{12}\\d{26}")) {
            throw new IllegalArgumentException(String.format("A chave da NFCom deve ter 44 posicoes, so numeros fora do CNPJ (posicoes 7 a 18 alfanumericas, MOC QR Code e Consulta Publica): %s", chave));
        }
    }

    public String getChave() {
        return this.chave;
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
     * Returna o CNPJ do emitente da chave.<br>
     * Se nao for um CNPJ valido, retorna nulo. A NFCom so admite emitente pessoa juridica.
     *
     * @return CNPJ do emitente ou nulo.
     */
    public String getCnpjEmitente() {
        final String cnpj = this.chave.substring(6, 20);
        return DFUtils.isCnpjValido(cnpj) ? cnpj : null;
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

    public NFComTipoEmissao getFormaEmissao() {
        return NFComTipoEmissao.valueOfCodigo(this.chave.substring(34, 35));
    }

    public String getNumeroSiteAutorizador() {
        return this.chave.substring(35, 36);
    }

    public String getCodigoNumerico() {
        return this.chave.substring(36, 43);
    }

    public String getDV() {
        return this.chave.substring(43, 44);
    }

    /**
     * Confere o digito verificador da chave (modulo 11, MOC NFCom, Visao Geral, item 2.1.3).
     */
    public boolean isDVValido() {
        return String.valueOf(NFComGeraChave.calculaDV(this.chave.substring(0, 43))).equals(this.getDV());
    }

    /**
     * Confere se a chave e de uma NFCom (modelo 62) com digito verificador correto.
     *
     * @throws IllegalArgumentException se a chave for de outro modelo ou tiver o DV errado
     */
    public void validaChaveNFCom() {
        if (this.getModelo() != DFModelo.NFCOM) {
            throw new IllegalArgumentException("Documento do modelo \"" + this.getModelo() + "\" não é NFCom.");
        }
        if (!this.isDVValido()) {
            throw new IllegalArgumentException(String.format("Digito verificador da chave da NFCom invalido: %s", this.chave));
        }
    }

    public String getFormatado() {
        return this.chave.replaceFirst("(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})(.{4})", "$1 $2 $3 $4 $5 $6 $7 $8 $9 $10 $11");
    }
}
