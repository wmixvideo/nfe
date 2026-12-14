package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComFinalidade;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoFaturamento;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoPagamentoAntecipado;
import com.fincatto.documentofiscal.validadores.DFIntegerValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.time.ZonedDateTime;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Identificação da NFCom</h1>
 * Grupo {@code ide} da NFCom.
 */
@Root(name = "ide")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoIdentificacao extends DFBase {

    private static final long serialVersionUID = -3125030969945905317L;

    @Element(name = "cUF")
    private DFUnidadeFederativa codigoUF; // cUF

    @Element(name = "tpAmb")
    private DFAmbiente ambiente; // tpAmb

    @Element(name = "mod")
    private DFModelo modelo; // mod

    @Element(name = "serie")
    private Integer serie; // serie

    @Element(name = "nNF")
    private Integer numero; // nNF

    @Element(name = "cNF")
    private String codigoNumerico; // cNF

    @Element(name = "cDV")
    private String digitoVerificador; // cDV

    @Element(name = "dhEmi")
    private ZonedDateTime dataHoraEmissao; // dhEmi

    @Element(name = "tpEmis")
    private NFComTipoEmissao tipoEmissao; // tpEmis

    @Element(name = "nSiteAutoriz")
    private String numeroSiteAutorizador; // nSiteAutoriz

    @Element(name = "cMunFG")
    private String codigoMunicipioFatoGerador; // cMunFG

    @Element(name = "finNFCom")
    private NFComFinalidade finalidade; // finNFCom

    @Element(name = "tpFat")
    private NFComTipoFaturamento tipoFaturamento; // tpFat

    @Element(name = "verProc")
    private String versaoProcessoEmissao; // verProc

    @Element(name = "indPrePago", required = false)
    private String indicadorPrePago; // indPrePago

    @Element(name = "indCessaoMeiosRede", required = false)
    private String indicadorCessaoMeiosRede; // indCessaoMeiosRede

    @Element(name = "indNotaEntrada", required = false)
    private String indicadorNotaEntrada; // indNotaEntrada

    @Element(name = "dhCont", required = false)
    private ZonedDateTime dataHoraContingencia; // dhCont

    @Element(name = "xJust", required = false)
    private String justificativaContingencia; // xJust

    @Element(name = "gCompraGov", required = false)
    private NFComCompraGovernamental compraGovernamental; // gCompraGov

    @Element(name = "tpPagAnt", required = false)
    private NFComTipoPagamentoAntecipado tipoPagamentoAntecipado; // tpPagAnt

    public DFUnidadeFederativa getCodigoUF() {
        return this.codigoUF;
    }

    /**
     * Código da UF de emissão e autorização da NFCom Código da UF de emissão e autorização do Documento Fiscal.
     * Utilizar a Tabela do IBGE de código de unidades da federação.
     * <p>Tag {@code cUF}.</p>
     */
    public void setCodigoUF(final DFUnidadeFederativa codigoUF) {
        this.codigoUF = codigoUF;
    }

    public DFAmbiente getAmbiente() {
        return this.ambiente;
    }

    /**
     * Tipo do Ambiente 1 - Produção; 2 - Homologação
     * <p>Tag {@code tpAmb}.</p>
     */
    public void setAmbiente(final DFAmbiente ambiente) {
        this.ambiente = ambiente;
    }

    public DFModelo getModelo() {
        return this.modelo;
    }

    /**
     * Modelo da NFCom Utilizar o código 62 para identificação da NFCom
     * <p>Tag {@code mod}.</p>
     */
    public void setModelo(final DFModelo modelo) {
        if (modelo != null && modelo != DFModelo.NFCOM) {
            throw new IllegalArgumentException("O modelo da NFCom deve ser 62, mas foi informado " + modelo.getCodigo());
        }
        this.modelo = modelo;
    }

    public Integer getSerie() {
        return this.serie;
    }

    /**
     * Série do documento fiscal Informar a série do documento fiscal (informar zero para série única).
     * <p>Tag {@code serie}.</p>
     */
    public void setSerie(final Integer serie) {
        DFIntegerValidador.tamanho3(serie, "Série");
        this.serie = serie;
    }

    public Integer getNumero() {
        return this.numero;
    }

    /**
     * Número do documento fiscal Número que identifica o documento fiscal 1 a 999999999.
     * <p>Tag {@code nNF}.</p>
     */
    public void setNumero(final Integer numero) {
        DFIntegerValidador.tamanho9(numero, "Número");
        if (numero != null && numero < 1) {
            throw new IllegalStateException("Número deve ser maior que zero");
        }
        this.numero = numero;
    }

    public String getCodigoNumerico() {
        return this.codigoNumerico;
    }

    /**
     * Código numérico que compõe a Chave de Acesso. Código aleatório gerado pelo emitente, com o objetivo de evitar
     * acessos indevidos ao documento.
     * <p>Tag {@code cNF}.</p>
     */
    public void setCodigoNumerico(final String codigoNumerico) {
        DFStringValidador.validaIntervalo(codigoNumerico, 7, 7, "Código numérico que compõe a Chave de Acesso", true);
        this.codigoNumerico = codigoNumerico;
    }

    public String getDigitoVerificador() {
        return this.digitoVerificador;
    }

    /**
     * Digito verificador da chave de acesso Informar o dígito de controle da chave de acesso documento fiscal, que
     * deve ser calculado com a aplicação do algoritmo módulo 11 (base 2,9) da chave de acesso.
     * <p>Tag {@code cDV}.</p>
     */
    public void setDigitoVerificador(final String digitoVerificador) {
        DFStringValidador.validaIntervalo(digitoVerificador, 1, 1, "Digito verificador da chave de acesso", true);
        this.digitoVerificador = digitoVerificador;
    }

    public ZonedDateTime getDataHoraEmissao() {
        return this.dataHoraEmissao;
    }

    /**
     * Data e hora de emissão do documento fiscal Formato AAAA-MM-DDTHH:MM:DD TZD
     * <p>Tag {@code dhEmi}.</p>
     */
    public void setDataHoraEmissao(final ZonedDateTime dataHoraEmissao) {
        this.dataHoraEmissao = dataHoraEmissao;
    }

    public NFComTipoEmissao getTipoEmissao() {
        return this.tipoEmissao;
    }

    /**
     * Forma de emissão do Documento Fiscal 1 - Normal ; 2 - Contingência
     * <p>Tag {@code tpEmis}.</p>
     */
    public void setTipoEmissao(final NFComTipoEmissao tipoEmissao) {
        this.tipoEmissao = tipoEmissao;
    }

    public String getNumeroSiteAutorizador() {
        return this.numeroSiteAutorizador;
    }

    /**
     * Identificação do número do Site do Autorizador de recepção da NFCom Se o autorizador da NFCom possuir apenas
     * um site deverá ser informado com Zero (0), em caso de Autorizador trabalhar com múltiplos sites indicar o
     * número do site para qual foi endereçada a NFCOM (1 a 9). Observação: o ambiente autorizador que trabalhar com
     * mais de um Site deverá divulgar para cada endereço de site qual número correspondente de nSiteAutoriz o
     * contribuinte pode usar
     * <p>Tag {@code nSiteAutoriz}.</p>
     */
    public void setNumeroSiteAutorizador(final String numeroSiteAutorizador) {
        DFStringValidador.validaIntervalo(numeroSiteAutorizador, 1, 1, "Identificação do número do Site do Autorizador de recepção da NFCom", true);
        this.numeroSiteAutorizador = numeroSiteAutorizador;
    }

    public String getCodigoMunicipioFatoGerador() {
        return this.codigoMunicipioFatoGerador;
    }

    /**
     * Código do município de ocorrência do fato gerador
     * <p>Tag {@code cMunFG}.</p>
     */
    public void setCodigoMunicipioFatoGerador(final String codigoMunicipioFatoGerador) {
        DFStringValidador.validaIntervalo(codigoMunicipioFatoGerador, 7, 7, "Código do município de ocorrência do fato gerador", true);
        this.codigoMunicipioFatoGerador = codigoMunicipioFatoGerador;
    }

    public NFComFinalidade getFinalidade() {
        return this.finalidade;
    }

    /**
     * Finalidade de emissão da NFCom 0 - NFCom Normal; 3 - NFCom de Substituição; 4 - NFCom de Ajuste;
     * <p>Tag {@code finNFCom}.</p>
     */
    public void setFinalidade(final NFComFinalidade finalidade) {
        this.finalidade = finalidade;
    }

    public NFComTipoFaturamento getTipoFaturamento() {
        return this.tipoFaturamento;
    }

    /**
     * Tipo de Faturamento da NFCom 0- Faturamento Normal; 1 - Faturamento centralizado; 2 - Cofaturamento
     * <p>Tag {@code tpFat}.</p>
     */
    public void setTipoFaturamento(final NFComTipoFaturamento tipoFaturamento) {
        this.tipoFaturamento = tipoFaturamento;
    }

    public String getVersaoProcessoEmissao() {
        return this.versaoProcessoEmissao;
    }

    /**
     * Versão do processo de emissão Informar a versão do aplicativo emissor de NFCom.
     * <p>Tag {@code verProc}.</p>
     */
    public void setVersaoProcessoEmissao(final String versaoProcessoEmissao) {
        DFStringValidador.validaIntervalo(versaoProcessoEmissao, 1, 20, "Versão do processo de emissão");
        this.versaoProcessoEmissao = versaoProcessoEmissao;
    }

    public String getIndicadorPrePago() {
        return this.indicadorPrePago;
    }

    /**
     * Indicador de serviço pré-pago 1 – Serviço pré-pago (informar a tag somente se a nota for referente a um
     * serviço exclusivamente pré-pago)
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indPrePago}.</p>
     */
    public void setIndicadorPrePago(final String indicadorPrePago) {
        if (indicadorPrePago != null) {
            DFStringValidador.equals("1", indicadorPrePago);
        }
        this.indicadorPrePago = indicadorPrePago;
    }

    public String getIndicadorCessaoMeiosRede() {
        return this.indicadorCessaoMeiosRede;
    }

    /**
     * Indicador de Sessão de Meios de Rede. Uma vez informado (valor = 1), essa tag dispensa geração do grupo
     * Fatura. Apenas para notas dos tipos Normal e Substituição com tipo de faturamento normal
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indCessaoMeiosRede}.</p>
     */
    public void setIndicadorCessaoMeiosRede(final String indicadorCessaoMeiosRede) {
        if (indicadorCessaoMeiosRede != null) {
            DFStringValidador.equals("1", indicadorCessaoMeiosRede);
        }
        this.indicadorCessaoMeiosRede = indicadorCessaoMeiosRede;
    }

    public String getIndicadorNotaEntrada() {
        return this.indicadorNotaEntrada;
    }

    /**
     * Indicador de nota de entrada 1 – Informar quando for nota de ajuste e possuir itens com CFOP de entrada
     * Valores aceitos pelo XSD: 1
     * <p>Tag {@code indNotaEntrada}.</p>
     */
    public void setIndicadorNotaEntrada(final String indicadorNotaEntrada) {
        if (indicadorNotaEntrada != null) {
            DFStringValidador.equals("1", indicadorNotaEntrada);
        }
        this.indicadorNotaEntrada = indicadorNotaEntrada;
    }

    public ZonedDateTime getDataHoraContingencia() {
        return this.dataHoraContingencia;
    }

    /**
     * Data e Hora da entrada em contingência Informar a data e hora no formato AAAA-MM-DDTHH:MM:SS
     * <p>Tag {@code dhCont}.</p>
     */
    public void setDataHoraContingencia(final ZonedDateTime dataHoraContingencia) {
        this.dataHoraContingencia = dataHoraContingencia;
    }

    public String getJustificativaContingencia() {
        return this.justificativaContingencia;
    }

    /**
     * Justificativa da entrada em contingência
     * <p>Tag {@code xJust}.</p>
     */
    public void setJustificativaContingencia(final String justificativaContingencia) {
        DFStringValidador.validaIntervalo(justificativaContingencia, 15, 256, "Justificativa da entrada em contingência");
        this.justificativaContingencia = justificativaContingencia;
    }

    public NFComCompraGovernamental getCompraGovernamental() {
        return this.compraGovernamental;
    }

    /**
     * Grupo de Compras Governamentais
     * <p>Tag {@code gCompraGov}.</p>
     */
    public void setCompraGovernamental(final NFComCompraGovernamental compraGovernamental) {
        this.compraGovernamental = compraGovernamental;
    }

    public NFComTipoPagamentoAntecipado getTipoPagamentoAntecipado() {
        return this.tipoPagamentoAntecipado;
    }

    /**
     * Tipo Pagamento ou Pagamento Antecipado Informar: 1 - Pagamento Antecipado de Serviços Não Continuados 2 -
     * Pagamento de serviços continuados (antes da prestação) 3 - Fornecimento com pagamento realizado anteriormente
     * Este campo é opcional e apenas deve ser informado em notas de pagamento que ocorre antes da prestação do
     * serviço e na nota de fornecimento associada a esses pagamentos, Notas Normais que retratam a prestação de
     * serviço continuado mensal da nota fatura (contendo ou não itens de serviço não continuado) em que o pagamento
     * não foi antecipado NÃO DEVEM INFORMAR ESSE CAMPO. A tabela cClass terá uma flag que sinaliza se o tipo de item
     * é de prestação continuada ou não continuada
     * <p>Tag {@code tpPagAnt}.</p>
     */
    public void setTipoPagamentoAntecipado(final NFComTipoPagamentoAntecipado tipoPagamentoAntecipado) {
        this.tipoPagamentoAntecipado = tipoPagamentoAntecipado;
    }

}
