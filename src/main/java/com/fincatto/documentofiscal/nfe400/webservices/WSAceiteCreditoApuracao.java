package com.fincatto.documentofiscal.nfe400.webservices;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Collections;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe.NFeConfig;
import com.fincatto.documentofiscal.nfe400.NotaFiscalChaveParser;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEnviaEventoRetorno;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao.NFDetEventoAceiteCreditoApuracao;
import com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao.NFEnviaEventoAceiteCreditoApuracao;
import com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao.NFEventoAceiteCreditoApuracao;
import com.fincatto.documentofiscal.nfe400.classes.evento.aceitecreditoapuracao.NFInfoEventoAceiteCreditoApuracao;
import com.fincatto.documentofiscal.nfe400.utils.ChaveAcessoUtils;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;

/**
 * Evento 211134 - Aceite de credito na apuracao por emissao de nota de debito (NT 2026.011, item 2.17).
 * Autor: destinatario da NF-e (tpAutor = 2). Autorizado na SVRS.
 */
class WSAceiteCreditoApuracao extends AbstractWSEvento {
    static final BigDecimal VERSAO_LAYOUT = new BigDecimal("1.00");
    static final String DESCRICAO_EVENTO = "Aceite de cr\u00e9dito na apura\u00e7\u00e3o por emiss\u00e3o de nota de d\u00e9bito";
    static final String CODIGO_EVENTO = "211134";

    private Integer indAceitacao;
    private String cpfAutorEvento;
    private String cnpjAutorEvento;

    WSAceiteCreditoApuracao(final NFeConfig config, final DFHttpClient httpClient) {
        super(config, httpClient);
    }

    @Override
    protected BigDecimal getVersaoLayout() {
        return VERSAO_LAYOUT;
    }

    @Override
    protected String getCodigoEvento() {
        return CODIGO_EVENTO;
    }

    @Override
    protected String getDescricaoEvento() {
        return DESCRICAO_EVENTO;
    }

    @Override
    protected String getChaveAcesso() {
        return this.chaveAcesso;
    }

    /**
     * @param chaveAcesso            Chave de acesso da nota de debito.
     * @param ufAutorEvento          UF do autor do evento (cOrgaoAutor).
     * @param indAceitacao           0 - Nao aceite; 1 - Aceite.
     * @param numeroSequencialEvento Numero sequencial do evento.
     * @param cnpjCpfAutorEvento     CNPJ ou CPF do destinatario da NF-e, sem formatacao.
     */
    WSAceiteCreditoApuracao adicionarDadosEvento(final String chaveAcesso, final DFUnidadeFederativa ufAutorEvento, final Integer indAceitacao,
                                                 final int numeroSequencialEvento, final String cnpjCpfAutorEvento) {
        super.chaveAcesso = chaveAcesso;
        super.ufAutorEvento = ufAutorEvento;
        super.numeroSequencialEvento = numeroSequencialEvento;
        this.indAceitacao = indAceitacao;
        this.cpfAutorEvento = cnpjCpfAutorEvento.length() == 11 ? cnpjCpfAutorEvento : null;
        this.cnpjAutorEvento = cnpjCpfAutorEvento.length() > 11 ? cnpjCpfAutorEvento : null;
        return this;
    }

    NFEnviaEventoAceiteCreditoApuracao gerarDadosXml() {
        final NFDetEventoAceiteCreditoApuracao detEvento = new NFDetEventoAceiteCreditoApuracao();
        detEvento.setVersao(VERSAO_LAYOUT);
        detEvento.setDescricaoEvento(DESCRICAO_EVENTO);
        detEvento.setUfAutorEvento(super.ufAutorEvento);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_DESTINADA);
        detEvento.setVersaoAplicativo(VERSAO_LAYOUT.toString());
        detEvento.setIndAceitacao(this.indAceitacao);

        final NotaFiscalChaveParser chaveParser = new NotaFiscalChaveParser(this.chaveAcesso);
        final NFInfoEventoAceiteCreditoApuracao infoEvento = new NFInfoEventoAceiteCreditoApuracao();
        infoEvento.setAmbiente(this.config.getAmbiente());
        infoEvento.setChave(this.chaveAcesso);
        infoEvento.setCpf(this.cpfAutorEvento);
        infoEvento.setCnpj(this.cnpjAutorEvento);
        infoEvento.setDataHoraEvento(ZonedDateTime.now(this.config.getTimeZone().toZoneId()));
        infoEvento.setId(ChaveAcessoUtils.geraIDevento(this.chaveAcesso, CODIGO_EVENTO, this.numeroSequencialEvento));
        infoEvento.setNumeroSequencialEvento(this.numeroSequencialEvento);
        infoEvento.setOrgao(chaveParser.getNFUnidadeFederativa());
        infoEvento.setCodigoEvento(CODIGO_EVENTO);
        infoEvento.setVersaoEvento(VERSAO_LAYOUT);
        infoEvento.setDetalhesEvento(detEvento);

        final NFEventoAceiteCreditoApuracao evento = new NFEventoAceiteCreditoApuracao();
        evento.setInfoEvento(infoEvento);
        evento.setVersao(VERSAO_LAYOUT);

        final NFEnviaEventoAceiteCreditoApuracao enviaEvento = new NFEnviaEventoAceiteCreditoApuracao();
        enviaEvento.setEvento(Collections.singletonList(evento));
        enviaEvento.setIdLote(Long.toString(ZonedDateTime.now(this.config.getTimeZone().toZoneId()).toInstant().toEpochMilli()));
        enviaEvento.setVersao(VERSAO_LAYOUT);
        return enviaEvento;
    }

    NFEnviaEventoRetorno gerarEnviarEvento() throws Exception {
        final String xmlAssinado = new DFAssinaturaDigital(this.config).assinarDocumento(this.gerarDadosXml().toString());
        final String xmlResultado = this.transmiteEvento(xmlAssinado, this.chaveAcesso);
        return this.config.getPersister().read(NFEnviaEventoRetorno.class, xmlResultado);
    }
}
