package com.fincatto.documentofiscal.nfcom100.utils;

import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoIdentificacao;
import org.apache.commons.lang3.StringUtils;

import java.security.SecureRandom;
import java.time.format.DateTimeFormatter;

/**
 * Gera a chave de acesso da NFCom e o digito verificador (MOC NFCom, Visao Geral, item 2.1.3).<br>
 * Composicao: cUF(2) + AAMM(4) + CNPJ(14) + mod(2) + serie(3) + nNF(9) + tpEmis(1) + nSiteAutoriz(1) + cNF(7) + DV(1).<br>
 * Suporta CNPJ alfanumerico: o DV e calculado com o valor ASCII - 48 de cada caractere.
 */
public class NFComGeraChave {

    private static final SecureRandom RANDOM = new SecureRandom();

    private final NFCom nfcom;

    public NFComGeraChave(final NFCom nfcom) {
        this.nfcom = nfcom;
    }

    /**
     * Gera um codigo numerico aleatorio de 7 digitos para o campo cNF.
     */
    public String geraCodigoRandomico() {
        return StringUtils.leftPad(String.valueOf(RANDOM.nextInt(10000000)), 7, "0");
    }

    public String getChaveAcesso() {
        return this.geraChaveAcessoSemDV() + this.getDV();
    }

    public Integer getDV() {
        return NFComGeraChave.calculaDV(this.geraChaveAcessoSemDV());
    }

    /**
     * Calcula o digito verificador (modulo 11) das 43 primeiras posicoes da chave de acesso.
     * Cada caractere vale o seu codigo ASCII menos 48, o que cobre o CNPJ alfanumerico.
     */
    public static int calculaDV(final String chaveAcessoSemDV) {
        final char[] valores = chaveAcessoSemDV.toCharArray();
        final int[] pesos = {2, 3, 4, 5, 6, 7, 8, 9};
        int indice = 0;
        int soma = 0;
        for (int i = valores.length; i > 0; i--) {
            if (indice >= pesos.length) {
                indice = 0;
            }
            soma += (valores[i - 1] - '0') * pesos[indice++];
        }
        final int resto = soma % 11;
        return (resto == 0 || resto == 1) ? 0 : 11 - resto;
    }

    private String geraChaveAcessoSemDV() {
        final NFComInfoIdentificacao ide = this.nfcom.getInfo().getIdentificacao();
        if (StringUtils.isBlank(ide.getCodigoNumerico())) {
            throw new IllegalStateException("Codigo numerico (cNF) deve estar presente para gerar a chave de acesso");
        }
        return StringUtils.leftPad(ide.getCodigoUF().getCodigoIbge(), 2, "0")
                + DateTimeFormatter.ofPattern("yyMM").format(ide.getDataHoraEmissao())
                + StringUtils.leftPad(this.nfcom.getInfo().getEmitente().getCnpj(), 14, "0")
                + ide.getModelo().getCodigo()
                + StringUtils.leftPad(String.valueOf(ide.getSerie()), 3, "0")
                + StringUtils.leftPad(String.valueOf(ide.getNumero()), 9, "0")
                + ide.getTipoEmissao().getCodigo()
                + StringUtils.defaultIfBlank(ide.getNumeroSiteAutorizador(), "0")
                + StringUtils.leftPad(ide.getCodigoNumerico(), 7, "0");
    }
}
