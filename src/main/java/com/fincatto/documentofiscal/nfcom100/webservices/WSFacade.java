package com.fincatto.documentofiscal.nfcom100.webservices;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico.NFComConsStatServRet;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetornoDados;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsultaRetorno;
import com.fincatto.documentofiscal.utils.DFHttpClient;
import com.fincatto.documentofiscal.utils.DFSocketFactory;

import java.io.Closeable;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;

/**
 * Ponto de entrada publico para os webservices da NFCom 1.00 (status, recepcao, consulta e os
 * eventos do emissor: cancelamento, vinculacao de pagamento e cancelamento da vinculacao).
 * Os eventos de tributacao do Simples Nacional (412140/412141) sao gerados pela Administracao
 * Tributaria e chegam pela {@link #consultaNota(String)}.
 * <p>
 * Uma instancia deve ser criada uma vez por {@link NFComConfig}/certificado e reaproveitada entre
 * chamadas - nao recriada por documento fiscal emitido. Cada instancia mantem um pool de conexoes
 * HTTP proprio e uma thread de fundo (daemon) para descartar conexoes ociosas; recriar
 * {@link WSFacade} por documento acumula pools e threads sem chamar {@link #close()} entre eles.
 */
public class WSFacade implements Closeable {

    private final NFComConfig config;
    private final DFHttpClient httpClient;

    private volatile WSStatusConsulta wsStatusConsulta;
    private volatile WSRecepcaoNFCom wsRecepcaoNFCom;
    private volatile WSConsulta wsConsulta;
    private volatile WSCancelamento wsCancelamento;
    private volatile WSVinculacaoPagamento wsVinculacaoPagamento;
    private volatile WSCancelamentoVinculacaoPagamento wsCancelamentoVinculacaoPagamento;

    public WSFacade(final NFComConfig config) throws KeyManagementException, UnrecoverableKeyException, KeyStoreException, NoSuchAlgorithmException {
        this.config = config;
        this.httpClient = new DFHttpClient(new DFSocketFactory(config).getSslContext(), config);
    }

    @Override
    public void close() throws IOException {
        if (this.httpClient != null) {
            this.httpClient.close();
        }
    }

    /**
     * Faz a consulta de status do autorizador responsavel pela UF
     *
     * @param uf UF que deseja consultar o status do autorizador responsavel
     * @return dados da consulta de status retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComConsStatServRet consultaStatus(final DFUnidadeFederativa uf) throws Exception {
        if (this.wsStatusConsulta == null) {
            this.wsStatusConsulta = new WSStatusConsulta(this.config, this.httpClient);
        }
        return this.wsStatusConsulta.consultaStatus(uf);
    }

    /**
     * Gera a chave de acesso e o QR Code, assina e envia a NFCom para o autorizador (processo sincrono)
     *
     * @param nfcom NFCom a ser enviada
     * @return dados do retorno do envio e a NFCom assinada
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEnvioRetornoDados enviaNFCom(final NFCom nfcom) throws Exception {
        return this.getWsRecepcaoNFCom().enviaNFCom(nfcom);
    }

    /**
     * Gera a chave de acesso e o QR Code e assina a NFCom, sem transmitir. Usado na emissao em
     * contingencia off-line, para transmitir depois com {@link #enviaNFComAssinada(String)}.
     *
     * @param nfcom NFCom a ser assinada
     * @return NFCom assinada
     * @throws Exception caso nao consiga gerar o xml ou assinar
     */
    public NFCom getNFComAssinada(final NFCom nfcom) throws Exception {
        return this.getWsRecepcaoNFCom().getNFComAssinada(nfcom);
    }

    /**
     * Envia para o autorizador uma NFCom ja assinada (processo sincrono). ATENCAO: Esse metodo deve ser
     * utilizado para assinaturas A3 e para transmitir a NFCom emitida em contingencia.
     *
     * @param nfcomAssinadaXml NFCom assinada no formato XML
     * @return dados do retorno do envio
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEnvioRetorno enviaNFComAssinada(final String nfcomAssinadaXml) throws Exception {
        return this.getWsRecepcaoNFCom().enviaNFComAssinada(nfcomAssinadaXml);
    }

    /**
     * Faz a consulta da situacao atual da NFCom
     *
     * @param chaveDeAcesso chave de acesso da NFCom
     * @return dados da consulta retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComNotaConsultaRetorno consultaNota(final String chaveDeAcesso) throws Exception {
        if (this.wsConsulta == null) {
            this.wsConsulta = new WSConsulta(this.config, this.httpClient);
        }
        return this.wsConsulta.consultaNota(chaveDeAcesso);
    }

    /**
     * Faz o cancelamento da NFCom
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param motivo justificativa do cancelamento (15 a 255 caracteres)
     * @return dados do cancelamento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno cancelaNota(final String chave, final String numeroProtocolo, final String motivo) throws Exception {
        return this.getWsCancelamento().cancelaNota(chave, numeroProtocolo, motivo);
    }

    /**
     * Faz o cancelamento da NFCom com o evento ja assinado
     *
     * @param chave chave de acesso da NFCom
     * @param eventoAssinadoXml evento de cancelamento ja assinado
     * @return dados do cancelamento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno cancelaNotaAssinada(final String chave, final String eventoAssinadoXml) throws Exception {
        return this.getWsCancelamento().cancelaNotaAssinada(chave, eventoAssinadoXml);
    }

    /**
     * Gera o xml assinado do evento de cancelamento, sem enviar
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param motivo justificativa do cancelamento (15 a 255 caracteres)
     * @return xml do evento assinado
     * @throws Exception caso nao consiga gerar ou assinar o xml
     */
    public String getXmlAssinadoCancelamento(final String chave, final String numeroProtocolo, final String motivo) throws Exception {
        return this.getWsCancelamento().getXmlAssinado(chave, numeroProtocolo, motivo);
    }

    /**
     * Vincula a transacao de pagamento a NFCom (evento 110300)
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param pagamento dados da transacao de pagamento (grupo {@code pgto})
     * @param sequencialEvento sequencial do evento (1 a 999), um para cada vinculacao da mesma NFCom
     * @return dados do evento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno vinculaPagamento(final String chave, final String numeroProtocolo, final NFComPagamento pagamento, final int sequencialEvento) throws Exception {
        return this.getWsVinculacaoPagamento().vinculaPagamento(chave, numeroProtocolo, pagamento, sequencialEvento);
    }

    /**
     * Envia o evento de vinculacao de pagamento ja assinado
     *
     * @param chave chave de acesso da NFCom
     * @param eventoAssinadoXml evento de vinculacao de pagamento ja assinado
     * @return dados do evento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno vinculaPagamentoAssinado(final String chave, final String eventoAssinadoXml) throws Exception {
        return this.getWsVinculacaoPagamento().vinculaPagamentoAssinado(chave, eventoAssinadoXml);
    }

    /**
     * Gera o xml assinado do evento de vinculacao de pagamento, sem enviar
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param pagamento dados da transacao de pagamento (grupo {@code pgto})
     * @param sequencialEvento sequencial do evento (1 a 999)
     * @return xml do evento assinado
     * @throws Exception caso nao consiga gerar ou assinar o xml
     */
    public String getXmlAssinadoVinculacaoPagamento(final String chave, final String numeroProtocolo, final NFComPagamento pagamento, final int sequencialEvento) throws Exception {
        return this.getWsVinculacaoPagamento().getXmlAssinado(chave, numeroProtocolo, pagamento, sequencialEvento);
    }

    /**
     * Cancela uma vinculacao de pagamento da NFCom (evento 110301)
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param protocoloVinculacaoPagamento numero do protocolo do evento de vinculacao a ser cancelado
     * @param sequencialEvento sequencial do evento (1 a 999)
     * @return dados do evento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno cancelaVinculacaoPagamento(final String chave, final String numeroProtocolo, final String protocoloVinculacaoPagamento, final int sequencialEvento) throws Exception {
        return this.getWsCancelamentoVinculacaoPagamento().cancelaVinculacaoPagamento(chave, numeroProtocolo, protocoloVinculacaoPagamento, sequencialEvento);
    }

    /**
     * Envia o evento de cancelamento da vinculacao de pagamento ja assinado
     *
     * @param chave chave de acesso da NFCom
     * @param eventoAssinadoXml evento ja assinado
     * @return dados do evento retornado pelo webservice
     * @throws Exception caso nao consiga gerar o xml ou problema de conexao com o autorizador
     */
    public NFComEventoRetorno cancelaVinculacaoPagamentoAssinado(final String chave, final String eventoAssinadoXml) throws Exception {
        return this.getWsCancelamentoVinculacaoPagamento().cancelaVinculacaoPagamentoAssinado(chave, eventoAssinadoXml);
    }

    /**
     * Gera o xml assinado do evento de cancelamento da vinculacao de pagamento, sem enviar
     *
     * @param chave chave de acesso da NFCom
     * @param numeroProtocolo numero do protocolo de autorizacao da NFCom
     * @param protocoloVinculacaoPagamento numero do protocolo do evento de vinculacao a ser cancelado
     * @param sequencialEvento sequencial do evento (1 a 999)
     * @return xml do evento assinado
     * @throws Exception caso nao consiga gerar ou assinar o xml
     */
    public String getXmlAssinadoCancelamentoVinculacaoPagamento(final String chave, final String numeroProtocolo, final String protocoloVinculacaoPagamento, final int sequencialEvento) throws Exception {
        return this.getWsCancelamentoVinculacaoPagamento().getXmlAssinado(chave, numeroProtocolo, protocoloVinculacaoPagamento, sequencialEvento);
    }

    private WSRecepcaoNFCom getWsRecepcaoNFCom() {
        if (this.wsRecepcaoNFCom == null) {
            this.wsRecepcaoNFCom = new WSRecepcaoNFCom(this.config, this.httpClient);
        }
        return this.wsRecepcaoNFCom;
    }

    private WSCancelamento getWsCancelamento() {
        if (this.wsCancelamento == null) {
            this.wsCancelamento = new WSCancelamento(this.config, this.httpClient);
        }
        return this.wsCancelamento;
    }

    private WSVinculacaoPagamento getWsVinculacaoPagamento() {
        if (this.wsVinculacaoPagamento == null) {
            this.wsVinculacaoPagamento = new WSVinculacaoPagamento(this.config, this.httpClient);
        }
        return this.wsVinculacaoPagamento;
    }

    private WSCancelamentoVinculacaoPagamento getWsCancelamentoVinculacaoPagamento() {
        if (this.wsCancelamentoVinculacaoPagamento == null) {
            this.wsCancelamentoVinculacaoPagamento = new WSCancelamentoVinculacaoPagamento(this.config, this.httpClient);
        }
        return this.wsCancelamentoVinculacaoPagamento;
    }
}
