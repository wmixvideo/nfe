package com.fincatto.documentofiscal.nfe400.classes.nota;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFNotaInfoIdentificacaoAdicionalTest {

    @Test
    public void naoDevePermitirCpfECnpjAoMesmoTempo() {
        final NFNotaInfoIdentificacaoAdicional cpf = new NFNotaInfoIdentificacaoAdicional();
        cpf.setCpf("12345678901");
        Assertions.assertThrows(IllegalStateException.class, () -> cpf.setCnpj("12345678901234"));

        final NFNotaInfoIdentificacaoAdicional cnpj = new NFNotaInfoIdentificacaoAdicional();
        cnpj.setCnpj("12345678901234");
        Assertions.assertThrows(IllegalStateException.class, () -> cnpj.setCpf("12345678901"));
    }

    @Test
    public void naoDevePermitirCpfInvalido() {
        Assertions.assertThrows(IllegalStateException.class, () -> new NFNotaInfoIdentificacaoAdicional().setCpf("1234567890"));
    }

    @Test
    public void deveGerarXMLComCpf() {
        final NFNotaInfoIdentificacaoAdicional identificacao = new NFNotaInfoIdentificacaoAdicional();
        identificacao.setCpf("12345678901");
        Assertions.assertEquals("<NFNotaInfoIdentificacaoAdicional><CPFAdicional>12345678901</CPFAdicional></NFNotaInfoIdentificacaoAdicional>", identificacao.toString());
    }

    @Test
    public void deveGerarXMLComCnpj() {
        final NFNotaInfoIdentificacaoAdicional identificacao = new NFNotaInfoIdentificacaoAdicional();
        identificacao.setCnpj("12345678901234");
        Assertions.assertEquals("<NFNotaInfoIdentificacaoAdicional><CNPJAdicional>12345678901234</CNPJAdicional></NFNotaInfoIdentificacaoAdicional>", identificacao.toString());
    }
}
