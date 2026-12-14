package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComUnidadeMedida;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do Produto ou Serviço</h1>
 * Grupo {@code prod} da NFCom.
 */
@Root(name = "prod")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemProduto extends DFBase {

    private static final long serialVersionUID = -942747380726084398L;

    @Element(name = "cProd")
    private String codigo; // cProd

    @Element(name = "xProd")
    private String descricao; // xProd

    @Element(name = "cClass")
    private String codigoClassificacao; // cClass

    @Element(name = "CFOP", required = false)
    private String cfop; // CFOP

    @Element(name = "CNPJLD", required = false)
    private String cnpjLongaDistancia; // CNPJLD

    @Element(name = "uMed")
    private NFComUnidadeMedida unidadeMedida; // uMed

    @Element(name = "qFaturada")
    private String quantidadeFaturada; // qFaturada

    @Element(name = "vItem")
    private String valorItem; // vItem

    @Element(name = "vDesc", required = false)
    private String valorDesconto; // vDesc

    @Element(name = "vOutro", required = false)
    private String valorOutros; // vOutro

    @Element(name = "vProd")
    private String valorProduto; // vProd

    @Element(name = "vItemLiq", required = false)
    private String valorItemLiquido; // vItemLiq

    @Element(name = "vProdLiq", required = false)
    private String valorProdutoLiquido; // vProdLiq

    @Element(name = "dExpiracao", required = false)
    private LocalDate dataExpiracao; // dExpiracao

    @Element(name = "indDevolucao", required = false)
    private String indicadorDevolucao; // indDevolucao

    @Element(name = "CNPJCobrTerc", required = false)
    private String cnpjCobrancaTerceiro; // CNPJCobrTerc

    @Element(name = "gPagAntecipado", required = false)
    private NFComInfoItemPagamentoAntecipado pagamentoAntecipado; // gPagAntecipado

    public String getCodigo() {
        return this.codigo;
    }

    /**
     * Código do produto ou serviço.
     * <p>Tag {@code cProd}.</p>
     */
    public void setCodigo(final String codigo) {
        DFStringValidador.validaIntervalo(codigo, 1, 60, "Código do produto ou serviço");
        this.codigo = codigo;
    }

    public String getDescricao() {
        return this.descricao;
    }

    /**
     * Descrição do produto ou serviço
     * <p>Tag {@code xProd}.</p>
     */
    public void setDescricao(final String descricao) {
        DFStringValidador.validaIntervalo(descricao, 1, 120, "Descrição do produto ou serviço");
        this.descricao = descricao;
    }

    public String getCodigoClassificacao() {
        return this.codigoClassificacao;
    }

    /**
     * Código de classificação Tabela de Classificação de Item da NFCom (validar por RV)
     * <p>Tag {@code cClass}.</p>
     */
    public void setCodigoClassificacao(final String codigoClassificacao) {
        DFStringValidador.validaIntervalo(codigoClassificacao, 7, 7, "Código de classificação", true);
        this.codigoClassificacao = codigoClassificacao;
    }

    public String getCfop() {
        return this.cfop;
    }

    /**
     * CFOP Utilizar Tabela de CFOP.
     * <p>Tag {@code CFOP}.</p>
     */
    public void setCfop(final String cfop) {
        if (cfop != null && !cfop.matches("[123567][0-9]([0-9][1-9]|[1-9][0-9])")) {
            throw new IllegalStateException(String.format("CFOP (%s) fora do padrao do XSD", cfop));
        }
        this.cfop = cfop;
    }

    public String getCnpjLongaDistancia() {
        return this.cnpjLongaDistancia;
    }

    /**
     * CNPJ da operadora LD Informar o CNPJ da operadora LD que irá lançar o item de cofaturamento em nota do tipo
     * faturamento 2
     * <p>Tag {@code CNPJLD}.</p>
     */
    public void setCnpjLongaDistancia(final String cnpjLongaDistancia) {
        DFStringValidador.cnpj(cnpjLongaDistancia, "CNPJ da operadora LD");
        this.cnpjLongaDistancia = cnpjLongaDistancia;
    }

    public NFComUnidadeMedida getUnidadeMedida() {
        return this.unidadeMedida;
    }

    /**
     * Unidade Básica de Medida 1=Minuto ; 2=MB; 3=GB; 4=UN
     * <p>Tag {@code uMed}.</p>
     */
    public void setUnidadeMedida(final NFComUnidadeMedida unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public String getQuantidadeFaturada() {
        return this.quantidadeFaturada;
    }

    /**
     * Quantidade Faturada Informar a quantidade de comercialização do produto .
     * <p>Tag {@code qFaturada}.</p>
     */
    public void setQuantidadeFaturada(final BigDecimal quantidadeFaturada) {
        this.quantidadeFaturada = DFBigDecimalValidador.tamanho11ComDe2Ate4CasasDecimais(quantidadeFaturada, "Quantidade Faturada");
    }

    public String getValorItem() {
        return this.valorItem;
    }

    /**
     * Valor unitário do item
     * <p>Tag {@code vItem}.</p>
     */
    public void setValorItem(final BigDecimal valorItem) {
        this.valorItem = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorItem, "Valor unitário do item");
    }

    public String getValorDesconto() {
        return this.valorDesconto;
    }

    /**
     * Valor do Desconto
     * <p>Tag {@code vDesc}.</p>
     */
    public void setValorDesconto(final BigDecimal valorDesconto) {
        this.valorDesconto = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorDesconto, "Valor do Desconto");
    }

    public String getValorOutros() {
        return this.valorOutros;
    }

    /**
     * Outras despesas acessórias
     * <p>Tag {@code vOutro}.</p>
     */
    public void setValorOutros(final BigDecimal valorOutros) {
        this.valorOutros = DFBigDecimalValidador.tamanho15Com2CasasDecimais(valorOutros, "Outras despesas acessórias");
    }

    public String getValorProduto() {
        return this.valorProduto;
    }

    /**
     * Valor total do item
     * <p>Tag {@code vProd}.</p>
     */
    public void setValorProduto(final BigDecimal valorProduto) {
        this.valorProduto = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorProduto, "Valor total do item");
    }

    public String getValorItemLiquido() {
        return this.valorItemLiquido;
    }

    /**
     * Valor unitário do item sem tributos
     * <p>Tag {@code vItemLiq}.</p>
     */
    public void setValorItemLiquido(final BigDecimal valorItemLiquido) {
        this.valorItemLiquido = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorItemLiquido, "Valor unitário do item sem tributos");
    }

    public String getValorProdutoLiquido() {
        return this.valorProdutoLiquido;
    }

    /**
     * Valor líquido total do item sem tributos
     * <p>Tag {@code vProdLiq}.</p>
     */
    public void setValorProdutoLiquido(final BigDecimal valorProdutoLiquido) {
        this.valorProdutoLiquido = DFBigDecimalValidador.tamanho13ComDe2Ate8CasasDecimais(valorProdutoLiquido, "Valor líquido total do item sem tributos");
    }

    public LocalDate getDataExpiracao() {
        return this.dataExpiracao;
    }

    /**
     * Data de expiração de crédito Formato AAAA-MM-DD.
     * <p>Tag {@code dExpiracao}.</p>
     */
    public void setDataExpiracao(final LocalDate dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }

    public String getIndicadorDevolucao() {
        return this.indicadorDevolucao;
    }

    /**
     * Indicador de devolução do valor do item 1 – Devolução do valor do item
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indDevolucao}.</p>
     */
    public void setIndicadorDevolucao(final String indicadorDevolucao) {
        if (indicadorDevolucao != null) {
            DFStringValidador.equals("1", indicadorDevolucao);
        }
        this.indicadorDevolucao = indicadorDevolucao;
    }

    public String getCnpjCobrancaTerceiro() {
        return this.cnpjCobrancaTerceiro;
    }

    /**
     * CNPJ de cobrança de terceiro Informar quando cClass do grupo 110 - Cobrança de terceiros
     * <p>Tag {@code CNPJCobrTerc}.</p>
     */
    public void setCnpjCobrancaTerceiro(final String cnpjCobrancaTerceiro) {
        DFStringValidador.cnpj(cnpjCobrancaTerceiro, "CNPJ de cobrança de terceiro");
        this.cnpjCobrancaTerceiro = cnpjCobrancaTerceiro;
    }

    public NFComInfoItemPagamentoAntecipado getPagamentoAntecipado() {
        return this.pagamentoAntecipado;
    }

    /**
     * Grupo de antecipação de pagamento Permite informar apenas quando tpPagAnt=3 Informado para abater as parcelas
     * de antecipação de pagamento
     * <p>Tag {@code gPagAntecipado}.</p>
     */
    public void setPagamentoAntecipado(final NFComInfoItemPagamentoAntecipado pagamentoAntecipado) {
        this.pagamentoAntecipado = pagamentoAntecipado;
    }

}
