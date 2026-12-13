package com.fincatto.documentofiscal.nfcom100;

import com.fincatto.documentofiscal.DFConfig;
import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;

/**
 * Configuracao padrao da NFCom (Nota Fiscal Fatura de Servico de Comunicacao Eletronica, modelo 62).
 */
public abstract class NFComConfig extends DFConfig {

    public static final String VERSAO = "1.00";
    public static final String NAMESPACE = "http://www.portalfiscal.inf.br/nfcom";

    public NFComTipoEmissao getTipoEmissao() {
        return NFComTipoEmissao.NORMAL;
    }

    @Override
    public DFModelo getModelo() {
        return DFModelo.NFCOM;
    }
}
