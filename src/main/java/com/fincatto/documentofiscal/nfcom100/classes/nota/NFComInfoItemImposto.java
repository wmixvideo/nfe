package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.util.List;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Tributos incidentes no Produto ou Serviço</h1>
 * Grupo {@code imposto} da NFCom.
 */
@Root(name = "imposto")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoItemImposto extends DFBase {

    private static final long serialVersionUID = 854314348588471102L;

    @Element(name = "ICMS00", required = false)
    private NFComInfoItemImpostoICMS00 icms00; // ICMS00

    @Element(name = "ICMS20", required = false)
    private NFComInfoItemImpostoICMS20 icms20; // ICMS20

    @Element(name = "ICMS40", required = false)
    private NFComInfoItemImpostoICMS40 icms40; // ICMS40

    @Element(name = "ICMS51", required = false)
    private NFComInfoItemImpostoICMS51 icms51; // ICMS51

    @Element(name = "ICMS90", required = false)
    private NFComInfoItemImpostoICMS90 icms90; // ICMS90

    @Element(name = "ICMSSN", required = false)
    private NFComInfoItemImpostoICMSSN icmsSimplesNacional; // ICMSSN

    @Element(name = "gICMSPrevistoPagtoAntecip", required = false)
    private NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado icmsPrevistoPagamentoAntecipado; // gICMSPrevistoPagtoAntecip

    @ElementList(entry = "ICMSUFDest", inline = true, required = false)
    private List<NFComInfoItemImpostoICMSUFDestino> icmsUFDestino; // ICMSUFDest

    @Element(name = "indSemCST", required = false)
    private String indicadorSemCST; // indSemCST

    @Element(name = "PIS", required = false)
    private NFComInfoItemImpostoPIS pis; // PIS

    @Element(name = "COFINS", required = false)
    private NFComInfoItemImpostoCOFINS cofins; // COFINS

    @Element(name = "FUST", required = false)
    private NFComInfoItemImpostoFUST fust; // FUST

    @Element(name = "FUNTTEL", required = false)
    private NFComInfoItemImpostoFUNTTEL funttel; // FUNTTEL

    @Element(name = "retTrib", required = false)
    private NFComInfoItemImpostoRetencao retencoesTributos; // retTrib

    @Element(name = "IBSCBS", required = false)
    private NFComTributacaoIBSCBS ibsCbs; // IBSCBS

    public NFComInfoItemImpostoICMS00 getIcms00() {
        return this.icms00;
    }

    /**
     * Prestação sujeito à tributação normal do ICMS Tributada integralmente
     * <p>Tag {@code ICMS00}.</p>
     */
    public void setIcms00(final NFComInfoItemImpostoICMS00 icms00) {
        this.icms00 = icms00;
    }

    public NFComInfoItemImpostoICMS20 getIcms20() {
        return this.icms20;
    }

    /**
     * Prestação sujeito à tributação com redução de BC do ICMS
     * <p>Tag {@code ICMS20}.</p>
     */
    public void setIcms20(final NFComInfoItemImpostoICMS20 icms20) {
        this.icms20 = icms20;
    }

    public NFComInfoItemImpostoICMS40 getIcms40() {
        return this.icms40;
    }

    /**
     * Tributação Isenta, Não tributada
     * <p>Tag {@code ICMS40}.</p>
     */
    public void setIcms40(final NFComInfoItemImpostoICMS40 icms40) {
        this.icms40 = icms40;
    }

    public NFComInfoItemImpostoICMS51 getIcms51() {
        return this.icms51;
    }

    /**
     * Tributação com Diferimento A exigência do preenchimento das informações do ICMS diferido fica a critério de
     * cada UF
     * <p>Tag {@code ICMS51}.</p>
     */
    public void setIcms51(final NFComInfoItemImpostoICMS51 icms51) {
        this.icms51 = icms51;
    }

    public NFComInfoItemImpostoICMS90 getIcms90() {
        return this.icms90;
    }

    /**
     * ICMS Outros
     * <p>Tag {@code ICMS90}.</p>
     */
    public void setIcms90(final NFComInfoItemImpostoICMS90 icms90) {
        this.icms90 = icms90;
    }

    public NFComInfoItemImpostoICMSSN getIcmsSimplesNacional() {
        return this.icmsSimplesNacional;
    }

    /**
     * Simples Nacional
     * <p>Tag {@code ICMSSN}.</p>
     */
    public void setIcmsSimplesNacional(final NFComInfoItemImpostoICMSSN icmsSimplesNacional) {
        this.icmsSimplesNacional = icmsSimplesNacional;
    }

    public NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado getIcmsPrevistoPagamentoAntecipado() {
        return this.icmsPrevistoPagamentoAntecipado;
    }

    /**
     * Grupo utilizado exclusivamente na determinação da BC de IBS e CBS em cenários específicos de pagamento
     * antecipado informar nas hipóteses: - tpPagAnt = 1 - Pagamento Antecipado - tpOperGov = 4-Recebimento do
     * pagamento com fornecimento posterior.
     * <p>Tag {@code gICMSPrevistoPagtoAntecip}.</p>
     */
    public void setIcmsPrevistoPagamentoAntecipado(final NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado icmsPrevistoPagamentoAntecipado) {
        this.icmsPrevistoPagamentoAntecipado = icmsPrevistoPagamentoAntecipado;
    }

    public List<NFComInfoItemImpostoICMSUFDestino> getIcmsUFDestino() {
        return this.icmsUFDestino;
    }

    /**
     * Informações do ICMS de partilha com a UF destinatária
     * <p>Tag {@code ICMSUFDest}.</p>
     */
    public void setIcmsUFDestino(final List<NFComInfoItemImpostoICMSUFDestino> icmsUFDestino) {
        this.icmsUFDestino = icmsUFDestino;
    }

    public String getIndicadorSemCST() {
        return this.indicadorSemCST;
    }

    /**
     * Sem Situação Tributária para o ICMS Informar para itens que não tenham nenhuma relação com o ICMS. Quando
     * informado o item NÃO PODE ter CFOP informado Se informado esse grupo o schema não permite informar nenhum dos
     * grupos de ICMSXX
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indSemCST}.</p>
     */
    public void setIndicadorSemCST(final String indicadorSemCST) {
        if (indicadorSemCST != null) {
            DFStringValidador.equals("1", indicadorSemCST);
        }
        this.indicadorSemCST = indicadorSemCST;
    }

    public NFComInfoItemImpostoPIS getPis() {
        return this.pis;
    }

    /**
     * Dados do PIS
     * <p>Tag {@code PIS}.</p>
     */
    public void setPis(final NFComInfoItemImpostoPIS pis) {
        this.pis = pis;
    }

    public NFComInfoItemImpostoCOFINS getCofins() {
        return this.cofins;
    }

    /**
     * Dados do COFINS
     * <p>Tag {@code COFINS}.</p>
     */
    public void setCofins(final NFComInfoItemImpostoCOFINS cofins) {
        this.cofins = cofins;
    }

    public NFComInfoItemImpostoFUST getFust() {
        return this.fust;
    }

    /**
     * Dados do FUST
     * <p>Tag {@code FUST}.</p>
     */
    public void setFust(final NFComInfoItemImpostoFUST fust) {
        this.fust = fust;
    }

    public NFComInfoItemImpostoFUNTTEL getFunttel() {
        return this.funttel;
    }

    /**
     * Dados do FUNTTEL
     * <p>Tag {@code FUNTTEL}.</p>
     */
    public void setFunttel(final NFComInfoItemImpostoFUNTTEL funttel) {
        this.funttel = funttel;
    }

    public NFComInfoItemImpostoRetencao getRetencoesTributos() {
        return this.retencoesTributos;
    }

    /**
     * Grupo de informações de retenção de tributos federais
     * <p>Tag {@code retTrib}.</p>
     */
    public void setRetencoesTributos(final NFComInfoItemImpostoRetencao retencoesTributos) {
        this.retencoesTributos = retencoesTributos;
    }

    public NFComTributacaoIBSCBS getIbsCbs() {
        return this.ibsCbs;
    }

    /**
     * Grupo de informações do IBS e CBS
     * <p>Tag {@code IBSCBS}.</p>
     */
    public void setIbsCbs(final NFComTributacaoIBSCBS ibsCbs) {
        this.ibsCbs = ibsCbs;
    }

}
