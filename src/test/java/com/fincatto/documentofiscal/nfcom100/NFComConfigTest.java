package com.fincatto.documentofiscal.nfcom100;

import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.security.KeyStore;

public class NFComConfigTest {

    @Test
    public void testaParametrosPadrao() {
        final NFComConfigTeste config = new NFComConfigTeste();
        Assertions.assertEquals("1.00", NFComConfig.VERSAO);
        Assertions.assertEquals("http://www.portalfiscal.inf.br/nfcom", NFComConfig.NAMESPACE);
        Assertions.assertEquals(NFComTipoEmissao.NORMAL, config.getTipoEmissao());
        Assertions.assertEquals(DFModelo.NFCOM, config.getModelo());
    }

    public class NFComConfigTeste extends NFComConfig {

        @Override
        public DFUnidadeFederativa getCUF() {
            return null;
        }

        @Override
        public KeyStore getCertificadoKeyStore() {
            return null;
        }

        @Override
        public String getCertificadoSenha() {
            return null;
        }

        @Override
        public KeyStore getCadeiaCertificadosKeyStore() {
            return null;
        }

        @Override
        public String getCadeiaCertificadosSenha() {
            return null;
        }
    }
}
