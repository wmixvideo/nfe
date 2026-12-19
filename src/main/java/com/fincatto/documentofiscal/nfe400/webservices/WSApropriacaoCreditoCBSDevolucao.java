package com.fincatto.documentofiscal.nfe400.webservices;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe.NFeConfig;
import com.fincatto.documentofiscal.nfe400.NotaFiscalChaveParser;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEnviaEventoRetorno;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFDetEventoApropriacaoCreditoCBSDevolucao;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFDetGrupoCreditoCBS;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFEnviaEventoApropriacaoCreditoCBSDevolucao;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFEventoApropriacaoCreditoCBSDevolucao;
import com.fincatto.documentofiscal.nfe400.classes.evento.apropriacaocreditocbs.NFInfoEventoApropriacaoCreditoCBSDevolucao;
import com.fincatto.documentofiscal.nfe400.utils.ChaveAcessoUtils;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFHttpClient;

/**
 * Evento 211122 - Solicitacao de Apropriacao de Credito de CBS relativo a bens recebidos em devolucao de vendas
 * anteriores a janeiro/2027 (NT 2026.011, item 2.13).
 * <p>
 * Diferente dos demais eventos da NT, e autorizado no Ambiente Nacional da NF-e. O autor e o emitente
 * (NF-e de entrada) ou o destinatario (NF-e de saida).
 */
class WSApropriacaoCreditoCBSDevolucao extends AbstractWSEvento {
    static final BigDecimal VERSAO_LAYOUT = new BigDecimal("1.00");
    static final String DESCRICAO_EVENTO = "Solicita\u00e7\u00e3o de Apropria\u00e7\u00e3o de Cr\u00e9dito de CBS relativo a bens recebidos em devolu\u00e7\u00e3o de vendas anteriores a janeiro/2027";
    static final String CODIGO_EVENTO = "211122";

    private List<NFDetGrupoCreditoCBS> gruposCreditoCBS;
    private NFEventoTipoAutor tipoAutor;
    private String cpfAutorEvento;
    private String cnpjAutorEvento;

    WSApropriacaoCreditoCBSDevolucao(final NFeConfig config, final DFHttpClient httpClient) {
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

    @Override
    protected boolean isAutorizadoAmbienteNacional() {
        return true;
    }

    /**
     * @param chaveAcesso            Chave de acesso da NF-e de devolucao/recusa.
     * @param ufAutorEvento          UF do autor do evento (cOrgaoAutor).
     * @param gruposCreditoCBS       Creditos de CBS por item (1 a 990).
     * @param numeroSequencialEvento Numero sequencial do evento.
     * @param cnpjCpfAutorEvento     CNPJ ou CPF do autor do evento, sem formatacao.
     * @param tipoAutor              1 - Empresa emitente (NF-e de entrada) ou 2 - Empresa destinataria (NF-e de saida).
     */
    WSApropriacaoCreditoCBSDevolucao adicionarDadosEvento(final String chaveAcesso, final DFUnidadeFederativa ufAutorEvento,
                                                          final List<NFDetGrupoCreditoCBS> gruposCreditoCBS, final int numeroSequencialEvento,
                                                          final String cnpjCpfAutorEvento, final NFEventoTipoAutor tipoAutor) {
        NFEventoTipoAutor.validaTipoAutorEvento(tipoAutor, CODIGO_EVENTO);
        super.chaveAcesso = chaveAcesso;
        super.ufAutorEvento = ufAutorEvento;
        super.numeroSequencialEvento = numeroSequencialEvento;
        this.gruposCreditoCBS = gruposCreditoCBS;
        this.tipoAutor = tipoAutor;
        this.cpfAutorEvento = cnpjCpfAutorEvento.length() == 11 ? cnpjCpfAutorEvento : null;
        this.cnpjAutorEvento = cnpjCpfAutorEvento.length() > 11 ? cnpjCpfAutorEvento : null;
        return this;
    }

    NFEnviaEventoApropriacaoCreditoCBSDevolucao gerarDadosXml() {
        final NFDetEventoApropriacaoCreditoCBSDevolucao detEvento = new NFDetEventoApropriacaoCreditoCBSDevolucao();
        detEvento.setVersao(VERSAO_LAYOUT);
        detEvento.setDescricaoEvento(DESCRICAO_EVENTO);
        detEvento.setUfAutorEvento(super.ufAutorEvento);
        detEvento.setTipoAutor(this.tipoAutor);
        detEvento.setVersaoAplicativo(VERSAO_LAYOUT.toString());
        detEvento.setGruposCreditoCBS(this.gruposCreditoCBS);

        final NotaFiscalChaveParser chaveParser = new NotaFiscalChaveParser(this.chaveAcesso);
        final NFInfoEventoApropriacaoCreditoCBSDevolucao infoEvento = new NFInfoEventoApropriacaoCreditoCBSDevolucao();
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

        final NFEventoApropriacaoCreditoCBSDevolucao evento = new NFEventoApropriacaoCreditoCBSDevolucao();
        evento.setInfoEvento(infoEvento);
        evento.setVersao(VERSAO_LAYOUT);

        final NFEnviaEventoApropriacaoCreditoCBSDevolucao enviaEvento = new NFEnviaEventoApropriacaoCreditoCBSDevolucao();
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
