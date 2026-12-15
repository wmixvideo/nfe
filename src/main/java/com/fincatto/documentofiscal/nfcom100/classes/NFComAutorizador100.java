package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFUnidadeFederativa;

import java.util.Arrays;

/**
 * <h1>Autorizadores da NFCom</h1>
 * URLs publicadas no Portal Nacional da NFCom (https://dfe-portal.svrs.rs.gov.br/NFCom/Servicos).
 * MG, MS e MT possuem autorizador proprio; as demais UFs usam a SVRS.
 * Os enderecos dos webservices seguem um modelo por ambiente, em que {@code %1$s} e o nome do servico
 * (NFComRecepcao, NFComConsulta, NFComRecepcaoEvento e NFComStatusServico).
 */
public enum NFComAutorizador100 {

    MG("https://hnfcom.fazenda.mg.gov.br/nfcom/services/%1$s",
            "https://nfcom.fazenda.mg.gov.br/nfcom/services/%1$s",
            "https://portalnfcom.fazenda.mg.gov.br/qrcode",
            "https://portalnfcom.fazenda.mg.gov.br/qrcode",
            DFUnidadeFederativa.MG),

    MS("https://hom.nfcom.sefaz.ms.gov.br/ws/%1$s",
            "https://nfcom.sefaz.ms.gov.br/ws/%1$s",
            "https://www.dfe.ms.gov.br/nfcom/qrcode",
            "https://www.dfe.ms.gov.br/nfcom/qrcode",
            DFUnidadeFederativa.MS),

    MT("https://homologacao.sefaz.mt.gov.br/nfcom/services/%1$s",
            "https://www.sefaz.mt.gov.br/nfcom/services/%1$s",
            "https://homologacao.sefaz.mt.gov.br/nfcom-ext-fe/qrcode",
            "https://www.sefaz.mt.gov.br/nfcom-ext-fe/qrcode",
            DFUnidadeFederativa.MT),

    SVRS("https://nfcom-homologacao.svrs.rs.gov.br/WS/%1$s/%1$s.asmx",
            "https://nfcom.svrs.rs.gov.br/WS/%1$s/%1$s.asmx",
            "https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode",
            "https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode");

    private final String modeloUrlHomologacao;
    private final String modeloUrlProducao;
    private final String qrCodeHomologacao;
    private final String qrCodeProducao;
    private final DFUnidadeFederativa[] ufs;

    NFComAutorizador100(final String modeloUrlHomologacao, final String modeloUrlProducao, final String qrCodeHomologacao, final String qrCodeProducao, final DFUnidadeFederativa... ufs) {
        this.modeloUrlHomologacao = modeloUrlHomologacao;
        this.modeloUrlProducao = modeloUrlProducao;
        this.qrCodeHomologacao = qrCodeHomologacao;
        this.qrCodeProducao = qrCodeProducao;
        this.ufs = ufs;
    }

    private String getUrl(final DFAmbiente ambiente, final String servico) {
        return String.format(DFAmbiente.HOMOLOGACAO.equals(ambiente) ? this.modeloUrlHomologacao : this.modeloUrlProducao, servico);
    }

    public String getNFComRecepcao(final DFAmbiente ambiente) {
        return this.getUrl(ambiente, "NFComRecepcao");
    }

    public String getNFComConsulta(final DFAmbiente ambiente) {
        return this.getUrl(ambiente, "NFComConsulta");
    }

    public String getNFComRecepcaoEvento(final DFAmbiente ambiente) {
        return this.getUrl(ambiente, "NFComRecepcaoEvento");
    }

    public String getNFComStatusServico(final DFAmbiente ambiente) {
        return this.getUrl(ambiente, "NFComStatusServico");
    }

    public String getQRCode(final DFAmbiente ambiente) {
        return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? this.qrCodeHomologacao : this.qrCodeProducao;
    }

    public DFUnidadeFederativa[] getUFs() {
        return this.ufs.clone();
    }

    /**
     * Retorna o autorizador da UF ou a SVRS, que atende as UFs sem autorizador proprio.
     * @throws IllegalArgumentException se a UF for nula ou nao for estadual (Nacional, RFB, BRId e Exterior)
     */
    public static NFComAutorizador100 valueOfCodigoUF(final DFUnidadeFederativa uf) {
        if (uf == null || Integer.parseInt(uf.getCodigoIbge()) >= 90) {
            throw new IllegalArgumentException("A NFCom nao possui autorizador para a UF " + uf);
        }
        for (final NFComAutorizador100 autorizador : NFComAutorizador100.values()) {
            if (Arrays.asList(autorizador.ufs).contains(uf)) {
                return autorizador;
            }
        }
        return SVRS;
    }
}
