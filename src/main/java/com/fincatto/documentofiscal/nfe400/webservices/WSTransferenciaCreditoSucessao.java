package com.fincatto.documentofiscal.nfe400.webservices;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Collections;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe.NFeConfig;
import com.fincatto.documentofiscal.nfe400.NotaFiscalChaveParser;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEnviaEventoRetorno;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao.NFDetEventoTransferenciaCreditoSucessao;
import com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao.NFEnviaEventoTransferenciaCreditoSucessao;
import com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao.NFEventoTransferenciaCreditoSucessao;
import com.fincatto.documentofiscal.nfe400.classes.evento.transferenciacreditosucessao.NFInfoEventoTransferenciaCreditoSucessao;
import com.fincatto.documentofiscal.nfe400.utils.ChaveAcessoUtils;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;

/**
 * Eventos 212110 (IBS) e 212120 (CBS) - Manifestacao sobre Pedido de Transferencia de Credito em Operacoes de
 * Sucessao (NT 2026.011, itens 2.26 e 2.27). Autor: empresa sucessora (tpAutor = 8). Autorizados na SVRS.
 */
class WSTransferenciaCreditoSucessao extends AbstractWSEvento {
    static final BigDecimal VERSAO_LAYOUT = new BigDecimal("1.00");
    static final String CODIGO_EVENTO_IBS = "212110";
    static final String CODIGO_EVENTO_CBS = "212120";
    static final String DESCRICAO_EVENTO_IBS = "Manifesta\u00e7\u00e3o sobre Pedido de Transfer\u00eancia de Cr\u00e9dito de IBS em Opera\u00e7\u00f5es de Sucess\u00e3o";
    static final String DESCRICAO_EVENTO_CBS = "Manifesta\u00e7\u00e3o sobre Pedido de Transfer\u00eancia de Cr\u00e9dito de CBS em Opera\u00e7\u00f5es de Sucess\u00e3o";

    private final boolean cbs;
    private Integer indAceitacao;
    private String cpfAutorEvento;
    private String cnpjAutorEvento;

    /**
     * @param cbs {@code true} para o evento 212120 (CBS); {@code false} para o evento 212110 (IBS).
     */
    WSTransferenciaCreditoSucessao(final NFeConfig config, final DFHttpClient httpClient, final boolean cbs) {
        super(config, httpClient);
        this.cbs = cbs;
    }

    @Override
    protected BigDecimal getVersaoLayout() {
        return VERSAO_LAYOUT;
    }

    @Override
    protected String getCodigoEvento() {
        return this.cbs ? CODIGO_EVENTO_CBS : CODIGO_EVENTO_IBS;
    }

    @Override
    protected String getDescricaoEvento() {
        return this.cbs ? DESCRICAO_EVENTO_CBS : DESCRICAO_EVENTO_IBS;
    }

    @Override
    protected String getChaveAcesso() {
        return this.chaveAcesso;
    }

    /**
     * @param chaveAcesso            Chave de acesso da NF-e de transferencia de credito.
     * @param ufAutorEvento          UF da empresa sucessora (cOrgaoAutor).
     * @param indAceitacao           0 - Nao aceite; 1 - Aceite.
     * @param numeroSequencialEvento Numero sequencial do evento.
     * @param cnpjCpfAutorEvento     CNPJ ou CPF da empresa sucessora, sem formatacao.
     */
    WSTransferenciaCreditoSucessao adicionarDadosEvento(final String chaveAcesso, final DFUnidadeFederativa ufAutorEvento, final Integer indAceitacao,
                                                        final int numeroSequencialEvento, final String cnpjCpfAutorEvento) {
        super.chaveAcesso = chaveAcesso;
        super.ufAutorEvento = ufAutorEvento;
        super.numeroSequencialEvento = numeroSequencialEvento;
        this.indAceitacao = indAceitacao;
        this.cpfAutorEvento = cnpjCpfAutorEvento.length() == 11 ? cnpjCpfAutorEvento : null;
        this.cnpjAutorEvento = cnpjCpfAutorEvento.length() > 11 ? cnpjCpfAutorEvento : null;
        return this;
    }

    NFEnviaEventoTransferenciaCreditoSucessao gerarDadosXml() {
        final NFDetEventoTransferenciaCreditoSucessao detEvento = new NFDetEventoTransferenciaCreditoSucessao();
        detEvento.setVersao(VERSAO_LAYOUT);
        detEvento.setDescricaoEvento(this.getDescricaoEvento());
        detEvento.setUfAutorEvento(super.ufAutorEvento);
        detEvento.setTipoAutor(NFEventoTipoAutor.EMPRESA_SUCESSORA);
        detEvento.setVersaoAplicativo(VERSAO_LAYOUT.toString());
        detEvento.setIndAceitacao(this.indAceitacao);

        final NotaFiscalChaveParser chaveParser = new NotaFiscalChaveParser(this.chaveAcesso);
        final NFInfoEventoTransferenciaCreditoSucessao infoEvento = new NFInfoEventoTransferenciaCreditoSucessao();
        infoEvento.setAmbiente(this.config.getAmbiente());
        infoEvento.setChave(this.chaveAcesso);
        infoEvento.setCpf(this.cpfAutorEvento);
        infoEvento.setCnpj(this.cnpjAutorEvento);
        infoEvento.setDataHoraEvento(ZonedDateTime.now(this.config.getTimeZone().toZoneId()));
        infoEvento.setId(ChaveAcessoUtils.geraIDevento(this.chaveAcesso, this.getCodigoEvento(), this.numeroSequencialEvento));
        infoEvento.setNumeroSequencialEvento(this.numeroSequencialEvento);
        infoEvento.setOrgao(chaveParser.getNFUnidadeFederativa());
        infoEvento.setCodigoEvento(this.getCodigoEvento());
        infoEvento.setVersaoEvento(VERSAO_LAYOUT);
        infoEvento.setDetalhesEvento(detEvento);

        final NFEventoTransferenciaCreditoSucessao evento = new NFEventoTransferenciaCreditoSucessao();
        evento.setInfoEvento(infoEvento);
        evento.setVersao(VERSAO_LAYOUT);

        final NFEnviaEventoTransferenciaCreditoSucessao enviaEvento = new NFEnviaEventoTransferenciaCreditoSucessao();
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
