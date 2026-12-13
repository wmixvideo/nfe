package com.fincatto.documentofiscal.nfcom100.classes;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFUnidadeFederativa;

import java.util.Arrays;

/**
 * <h1>Autorizadores da NFCom</h1>
 * URLs publicadas no Portal Nacional da NFCom (https://dfe-portal.svrs.rs.gov.br/NFCom/Servicos).
 * MG, MS e MT possuem autorizador proprio; as demais UFs usam a SVRS.
 */
public enum NFComAutorizador100 {

    MG {
        @Override
        public String getNFComRecepcao(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcao" : "https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcao";
        }

        @Override
        public String getNFComConsulta(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComConsulta" : "https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComConsulta";
        }

        @Override
        public String getNFComRecepcaoEvento(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcaoEvento" : "https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComRecepcaoEvento";
        }

        @Override
        public String getNFComStatusServico(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hnfcom.fazenda.mg.gov.br/nfcom/services/NFComStatusServico" : "https://nfcom.fazenda.mg.gov.br/nfcom/services/NFComStatusServico";
        }

        /**
         * O portal nacional publica apenas o endereco de producao para o QR Code de MG.
         */
        @Override
        public String getQRCode(final DFAmbiente ambiente) {
            return "https://portalnfcom.fazenda.mg.gov.br/qrcode";
        }

        @Override
        public DFUnidadeFederativa[] getUFs() {
            return new DFUnidadeFederativa[]{DFUnidadeFederativa.MG};
        }
    },

    MS {
        @Override
        public String getNFComRecepcao(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hom.nfcom.sefaz.ms.gov.br/ws/NFComRecepcao" : "https://nfcom.sefaz.ms.gov.br/ws/NFComRecepcao";
        }

        @Override
        public String getNFComConsulta(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hom.nfcom.sefaz.ms.gov.br/ws/NFComConsulta" : "https://nfcom.sefaz.ms.gov.br/ws/NFComConsulta";
        }

        @Override
        public String getNFComRecepcaoEvento(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hom.nfcom.sefaz.ms.gov.br/ws/NFComRecepcaoEvento" : "https://nfcom.sefaz.ms.gov.br/ws/NFComRecepcaoEvento";
        }

        @Override
        public String getNFComStatusServico(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://hom.nfcom.sefaz.ms.gov.br/ws/NFComStatusServico" : "https://nfcom.sefaz.ms.gov.br/ws/NFComStatusServico";
        }

        @Override
        public String getQRCode(final DFAmbiente ambiente) {
            return "https://www.dfe.ms.gov.br/nfcom/qrcode";
        }

        @Override
        public DFUnidadeFederativa[] getUFs() {
            return new DFUnidadeFederativa[]{DFUnidadeFederativa.MS};
        }
    },

    MT {
        @Override
        public String getNFComRecepcao(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComRecepcao" : "https://www.sefaz.mt.gov.br/nfcom/services/NFComRecepcao";
        }

        @Override
        public String getNFComConsulta(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComConsulta" : "https://www.sefaz.mt.gov.br/nfcom/services/NFComConsulta";
        }

        @Override
        public String getNFComRecepcaoEvento(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComRecepcaoEvento" : "https://www.sefaz.mt.gov.br/nfcom/services/NFComRecepcaoEvento";
        }

        @Override
        public String getNFComStatusServico(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://homologacao.sefaz.mt.gov.br/nfcom/services/NFComStatusServico" : "https://www.sefaz.mt.gov.br/nfcom/services/NFComStatusServico";
        }

        @Override
        public String getQRCode(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://homologacao.sefaz.mt.gov.br/nfcom-ext-fe/qrcode" : "https://www.sefaz.mt.gov.br/nfcom-ext-fe/qrcode";
        }

        @Override
        public DFUnidadeFederativa[] getUFs() {
            return new DFUnidadeFederativa[]{DFUnidadeFederativa.MT};
        }
    },

    SVRS {
        @Override
        public String getNFComRecepcao(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComRecepcao/NFComRecepcao.asmx" : "https://nfcom.svrs.rs.gov.br/WS/NFComRecepcao/NFComRecepcao.asmx";
        }

        @Override
        public String getNFComConsulta(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComConsulta/NFComConsulta.asmx" : "https://nfcom.svrs.rs.gov.br/WS/NFComConsulta/NFComConsulta.asmx";
        }

        @Override
        public String getNFComRecepcaoEvento(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComRecepcaoEvento/NFComRecepcaoEvento.asmx" : "https://nfcom.svrs.rs.gov.br/WS/NFComRecepcaoEvento/NFComRecepcaoEvento.asmx";
        }

        @Override
        public String getNFComStatusServico(final DFAmbiente ambiente) {
            return DFAmbiente.HOMOLOGACAO.equals(ambiente) ? "https://nfcom-homologacao.svrs.rs.gov.br/WS/NFComStatusServico/NFComStatusServico.asmx" : "https://nfcom.svrs.rs.gov.br/WS/NFComStatusServico/NFComStatusServico.asmx";
        }

        @Override
        public String getQRCode(final DFAmbiente ambiente) {
            return "https://dfe-portal.svrs.rs.gov.br/nfcom/qrCode";
        }

        @Override
        public DFUnidadeFederativa[] getUFs() {
            return new DFUnidadeFederativa[0];
        }
    };

    public abstract String getNFComRecepcao(final DFAmbiente ambiente);

    public abstract String getNFComConsulta(final DFAmbiente ambiente);

    public abstract String getNFComRecepcaoEvento(final DFAmbiente ambiente);

    public abstract String getNFComStatusServico(final DFAmbiente ambiente);

    public abstract String getQRCode(final DFAmbiente ambiente);

    public abstract DFUnidadeFederativa[] getUFs();

    /**
     * Retorna o autorizador da UF ou a SVRS, que atende as UFs sem autorizador proprio.
     */
    public static NFComAutorizador100 valueOfCodigoUF(final DFUnidadeFederativa uf) {
        for (final NFComAutorizador100 autorizador : NFComAutorizador100.values()) {
            if (Arrays.asList(autorizador.getUFs()).contains(uf)) {
                return autorizador;
            }
        }
        return SVRS;
    }
}
