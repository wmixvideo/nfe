package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import com.fincatto.documentofiscal.nfcom100.NFComConfig;
import com.fincatto.documentofiscal.validadores.DFListValidador;
import java.util.List;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Informações da NFCom</h1>
 * Grupo {@code infNFCom} da NFCom.
 */
@Root(name = "infNFCom")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfo extends DFBase {

    public static final String IDENT = "NFCom";

    private static final long serialVersionUID = -3622224144798513347L;

    @Element(name = "ide")
    private NFComInfoIdentificacao identificacao; // ide

    @Element(name = "emit")
    private NFComInfoEmitente emitente; // emit

    @Element(name = "dest")
    private NFComInfoDestinatario destinatario; // dest

    @Element(name = "assinante")
    private NFComInfoAssinante assinante; // assinante

    @Element(name = "gSub", required = false)
    private NFComInfoSubstituicao substituicao; // gSub

    @Element(name = "gCofat", required = false)
    private NFComInfoCofaturamento cofaturamento; // gCofat

    @ElementList(entry = "det", inline = true)
    private List<NFComInfoItem> itens; // det

    @Element(name = "pgtoVinc", required = false)
    private NFComInfoPagamentoVinculado pagamentoVinculado; // pgtoVinc

    @Element(name = "total")
    private NFComInfoTotal total; // total

    @Element(name = "gFidelidade", required = false)
    private NFComInfoFidelidade fidelidade; // gFidelidade

    @Element(name = "gFat", required = false)
    private NFComInfoFatura fatura; // gFat

    @Element(name = "gFatCentral", required = false)
    private NFComInfoFaturamentoCentralizado faturamentoCentralizado; // gFatCentral

    @ElementList(entry = "autXML", inline = true, required = false)
    private List<NFComInfoAutorizacaoDownload> autorizacaoDownload; // autXML

    @Element(name = "infAdic", required = false)
    private NFComInfoInformacoesAdicionais informacoesAdicionais; // infAdic

    @Element(name = "gRespTec", required = false)
    private NFComResponsavelTecnico responsavelTecnico; // gRespTec

    @Attribute(name = "versao")
    private String versao = NFComConfig.VERSAO; // versao

    @Attribute(name = "Id")
    private String identificador; // Id

    public NFComInfoIdentificacao getIdentificacao() {
        return this.identificacao;
    }

    /**
     * Identificação da NFCom
     * <p>Tag {@code ide}.</p>
     */
    public void setIdentificacao(final NFComInfoIdentificacao identificacao) {
        this.identificacao = identificacao;
    }

    public NFComInfoEmitente getEmitente() {
        return this.emitente;
    }

    /**
     * Identificação do Emitente do documento fiscal
     * <p>Tag {@code emit}.</p>
     */
    public void setEmitente(final NFComInfoEmitente emitente) {
        this.emitente = emitente;
    }

    public NFComInfoDestinatario getDestinatario() {
        return this.destinatario;
    }

    /**
     * Identificação do destinatário / assinante
     * <p>Tag {@code dest}.</p>
     */
    public void setDestinatario(final NFComInfoDestinatario destinatario) {
        this.destinatario = destinatario;
    }

    public NFComInfoAssinante getAssinante() {
        return this.assinante;
    }

    /**
     * Dados do assinante
     * <p>Tag {@code assinante}.</p>
     */
    public void setAssinante(final NFComInfoAssinante assinante) {
        this.assinante = assinante;
    }

    public NFComInfoSubstituicao getSubstituicao() {
        return this.substituicao;
    }

    /**
     * Grupo de informações da substituição
     * <p>Tag {@code gSub}.</p>
     */
    public void setSubstituicao(final NFComInfoSubstituicao substituicao) {
        this.substituicao = substituicao;
    }

    public NFComInfoCofaturamento getCofaturamento() {
        return this.cofaturamento;
    }

    /**
     * Grupo de Informações do Cofaturamento
     * <p>Tag {@code gCofat}.</p>
     */
    public void setCofaturamento(final NFComInfoCofaturamento cofaturamento) {
        this.cofaturamento = cofaturamento;
    }

    public List<NFComInfoItem> getItens() {
        return this.itens;
    }

    /**
     * Detalhamento de Produtos e Serviços
     * Maximo de 990 ocorrencias.
     * <p>Tag {@code det}.</p>
     */
    public void setItens(final List<NFComInfoItem> itens) {
        this.itens = DFListValidador.validaListaObrigatoria(itens, 990, "Itens");
    }

    public NFComInfoPagamentoVinculado getPagamentoVinculado() {
        return this.pagamentoVinculado;
    }

    /**
     * Grupo de informações da vínculação com a transação de pagamento
     * <p>Tag {@code pgtoVinc}.</p>
     */
    public void setPagamentoVinculado(final NFComInfoPagamentoVinculado pagamentoVinculado) {
        this.pagamentoVinculado = pagamentoVinculado;
    }

    public NFComInfoTotal getTotal() {
        return this.total;
    }

    /**
     * Dados dos totais da NFCom
     * <p>Tag {@code total}.</p>
     */
    public void setTotal(final NFComInfoTotal total) {
        this.total = total;
    }

    public NFComInfoFidelidade getFidelidade() {
        return this.fidelidade;
    }

    /**
     * Grupo de informações do programa de fidelidade do assinante
     * <p>Tag {@code gFidelidade}.</p>
     */
    public void setFidelidade(final NFComInfoFidelidade fidelidade) {
        this.fidelidade = fidelidade;
    }

    public NFComInfoFatura getFatura() {
        return this.fatura;
    }

    /**
     * Grupo de informações de controle da Fatura
     * <p>Tag {@code gFat}.</p>
     */
    public void setFatura(final NFComInfoFatura fatura) {
        this.fatura = fatura;
    }

    public NFComInfoFaturamentoCentralizado getFaturamentoCentralizado() {
        return this.faturamentoCentralizado;
    }

    /**
     * Grupo de informações do Faturamento Centralizado
     * <p>Tag {@code gFatCentral}.</p>
     */
    public void setFaturamentoCentralizado(final NFComInfoFaturamentoCentralizado faturamentoCentralizado) {
        this.faturamentoCentralizado = faturamentoCentralizado;
    }

    public List<NFComInfoAutorizacaoDownload> getAutorizacaoDownload() {
        return this.autorizacaoDownload;
    }

    /**
     * Autorizados para download do XML do DF-e Informar CNPJ ou CPF. Preencher os zeros não significativos.
     * Maximo de 10 ocorrencias.
     * <p>Tag {@code autXML}.</p>
     */
    public void setAutorizacaoDownload(final List<NFComInfoAutorizacaoDownload> autorizacaoDownload) {
        this.autorizacaoDownload = DFListValidador.validaListaNaoObrigatoria(autorizacaoDownload, 10, "Autorizados para download do XML");
    }

    public NFComInfoInformacoesAdicionais getInformacoesAdicionais() {
        return this.informacoesAdicionais;
    }

    /**
     * Informações Adicionais
     * <p>Tag {@code infAdic}.</p>
     */
    public void setInformacoesAdicionais(final NFComInfoInformacoesAdicionais informacoesAdicionais) {
        this.informacoesAdicionais = informacoesAdicionais;
    }

    public NFComResponsavelTecnico getResponsavelTecnico() {
        return this.responsavelTecnico;
    }

    /**
     * Informações do Responsável Técnico pela emissão do DF-e
     * <p>Tag {@code gRespTec}.</p>
     */
    public void setResponsavelTecnico(final NFComResponsavelTecnico responsavelTecnico) {
        this.responsavelTecnico = responsavelTecnico;
    }

    public String getVersao() {
        return this.versao;
    }

    /**
     * Versão do leiaute
     * <p>Tag {@code versao}.</p>
     */
    public void setVersao(final String versao) {
        DFStringValidador.equals(NFComConfig.VERSAO, versao);
        this.versao = versao;
    }

    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Identificador da tag a ser assinada. Recebe a chave de acesso (44 posicoes); o prefixo {@code NFCom} e
     * incluido automaticamente.
     * <p>Tag {@code Id}.</p>
     */
    public void setIdentificador(final String identificador) {
        DFStringValidador.exatamente44(identificador, "Identificador");
        this.identificador = identificador == null ? null : NFComInfo.IDENT + identificador;
    }

    /**
     * Retorna a chave de acesso, sem o prefixo {@code NFCom} do identificador.
     */
    public String getChaveAcesso() {
        return this.identificador.replace(NFComInfo.IDENT, "");
    }

}
