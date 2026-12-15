package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Detalhamento de Produtos e Serviços</h1>
 * Grupo {@code det} da NFCom.
 */
@Root(name = "det")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItem extends DFBase {

    private static final long serialVersionUID = 2405096448928420604L;

    @Element(name = "prod")
    private NFComInfoItemProduto produto; // prod

    @Element(name = "imposto")
    private NFComInfoItemImposto imposto; // imposto

    @Element(name = "gProcRef", required = false)
    private NFComInfoItemProcessoReferenciado processoReferenciado; // gProcRef

    @Element(name = "gRessarc", required = false)
    private NFComInfoItemRessarcimento ressarcimento; // gRessarc

    @Element(name = "infAdProd", required = false)
    private String informacoesAdicionais; // infAdProd

    @Attribute(name = "nItem")
    private String numeroItem; // nItem

    @Attribute(name = "chNFComAnt", required = false)
    private String chaveNFComAnterior; // chNFComAnt

    @Attribute(name = "nItemAnt", required = false)
    private String numeroItemAnterior; // nItemAnt

    @Attribute(name = "indNFComAntPapelFatCentral", required = false)
    private String indicadorNFComAnteriorFaturamentoCentralizado; // indNFComAntPapelFatCentral

    public NFComInfoItemProduto getProduto() {
        return this.produto;
    }

    /**
     * Dados do Produto ou Serviço
     * <p>Tag {@code prod}.</p>
     */
    public void setProduto(final NFComInfoItemProduto produto) {
        this.produto = produto;
    }

    public NFComInfoItemImposto getImposto() {
        return this.imposto;
    }

    /**
     * Tributos incidentes no Produto ou Serviço
     * <p>Tag {@code imposto}.</p>
     */
    public void setImposto(final NFComInfoItemImposto imposto) {
        this.imposto = imposto;
    }

    public NFComInfoItemProcessoReferenciado getProcessoReferenciado() {
        return this.processoReferenciado;
    }

    /**
     * Grupo Processo referenciado Este grupo somente deverá ser preenchido quando houver processo judicial ou
     * administrativo que altere valores.
     * <p>Tag {@code gProcRef}.</p>
     */
    public void setProcessoReferenciado(final NFComInfoItemProcessoReferenciado processoReferenciado) {
        this.processoReferenciado = processoReferenciado;
    }

    public NFComInfoItemRessarcimento getRessarcimento() {
        return this.ressarcimento;
    }

    /**
     * Grupo de Informações detalhadas de item de cClass de Ressarcimento
     * <p>Tag {@code gRessarc}.</p>
     */
    public void setRessarcimento(final NFComInfoItemRessarcimento ressarcimento) {
        this.ressarcimento = ressarcimento;
    }

    public String getInformacoesAdicionais() {
        return this.informacoesAdicionais;
    }

    /**
     * Informações adicionais do produto (norma referenciada, informações complementares, etc)
     * <p>Tag {@code infAdProd}.</p>
     */
    public void setInformacoesAdicionais(final String informacoesAdicionais) {
        DFStringValidador.validaIntervalo(informacoesAdicionais, 1, 500, "Informações adicionais do produto");
        this.informacoesAdicionais = informacoesAdicionais;
    }

    public String getNumeroItem() {
        return this.numeroItem;
    }

    /**
     * Número do item da NFCom
     * <p>Tag {@code nItem}.</p>
     */
    public void setNumeroItem(final String numeroItem) {
        DFStringValidador.validaIntervalo(numeroItem, 1, 4, "Número do item da NFCom", true);
        if (numeroItem != null && !numeroItem.matches("[1-9][0-9]{0,3}")) {
            throw new IllegalStateException(String.format("Número do item da NFCom (%s) fora do padrao do XSD", numeroItem));
        }
        this.numeroItem = numeroItem;
    }

    public String getChaveNFComAnterior() {
        return this.chaveNFComAnterior;
    }

    /**
     * Chave de Acesso da NFCom anterior Informar chave de acesso de referencia anterior TAG OPCIONAL, DEVE SER
     * INFORMADA APENAS NOS CASOS PREVISTOS DE NOTA ANTERIOR REFERENCIADA
     * <p>Tag {@code chNFComAnt}.</p>
     */
    public void setChaveNFComAnterior(final String chaveNFComAnterior) {
        DFStringValidador.validaIntervalo(chaveNFComAnterior, 44, 44, "Chave de Acesso da NFCom anterior");
        this.chaveNFComAnterior = chaveNFComAnterior;
    }

    public String getNumeroItemAnterior() {
        return this.numeroItemAnterior;
    }

    /**
     * Número do item da NFCom anterior Informar nro do item da chave de acesso de referencia anterior TAG OPCIONAL,
     * DEVE SER INFORMADA APENAS NOS CASOS PREVISTOS DE NOTA ANTERIOR REFERENCIADA
     * <p>Tag {@code nItemAnt}.</p>
     */
    public void setNumeroItemAnterior(final String numeroItemAnterior) {
        DFStringValidador.validaIntervalo(numeroItemAnterior, 1, 4, "Número do item da NFCom anterior", true);
        if (numeroItemAnterior != null && !numeroItemAnterior.matches("[1-9][0-9]{0,3}")) {
            throw new IllegalStateException(String.format("Número do item da NFCom anterior (%s) fora do padrao do XSD", numeroItemAnterior));
        }
        this.numeroItemAnterior = numeroItemAnterior;
    }

    public String getIndicadorNFComAnteriorFaturamentoCentralizado() {
        return this.indicadorNFComAnteriorFaturamentoCentralizado;
    }

    /**
     * Indicador de Nota anterior em papel no faturamento centralizado Informa que a NFCom Anterior de Faturamento
     * centralizado não é eletrônica
     * <p>Tag {@code indNFComAntPapelFatCentral}.</p>
     */
    public void setIndicadorNFComAnteriorFaturamentoCentralizado(final String indicadorNFComAnteriorFaturamentoCentralizado) {
        if (indicadorNFComAnteriorFaturamentoCentralizado != null) {
            DFStringValidador.equals("1", indicadorNFComAnteriorFaturamentoCentralizado);
        }
        this.indicadorNFComAnteriorFaturamentoCentralizado = indicadorNFComAnteriorFaturamentoCentralizado;
    }

}
