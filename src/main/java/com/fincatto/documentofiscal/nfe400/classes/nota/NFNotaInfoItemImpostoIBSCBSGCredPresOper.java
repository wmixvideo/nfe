package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.validadores.DFBigDecimalValidador;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import org.simpleframework.xml.Element;

import java.math.BigDecimal;

/**
 * UB120 - gCredPresOper - Crédito Presumido da Operação
 */
public class NFNotaInfoItemImpostoIBSCBSGCredPresOper extends DFBase {

    /**
     * UB122a - Declaração de pagamento ao fornecedor (xDecPag), texto com acentuação aceito pelo XSD.
     */
    public static final String DECLARACAO_PAGAMENTO = "Declaro, para fins de apropriação do crédito presumido solicitado, relativo à operação registrada no documento fiscal eletrônico: I - já ter efetuado o pagamento integral do valor da operação ao fornecedor, nos termos do art. 126, § 5º, II, da Lei Complementar nº 214, de 16 de janeiro de 2025; II - estar ciente de que a prestação de declaração falsa sujeita-me às penalidades administrativas e sanções penais previstas na legislação, sem prejuízo do estorno do crédito indevidamente apropriado com os acréscimos legais.";

    /**
     * UB122a - Declaração de pagamento ao fornecedor (xDecPag), texto sem acentuação aceito pelo XSD.
     */
    public static final String DECLARACAO_PAGAMENTO_SEM_ACENTUACAO = "Declaro, para fins de apropriacao do credito presumido solicitado, relativo a operacao registrada no documento fiscal eletronico: I - ja ter efetuado o pagamento integral do valor da operacao ao fornecedor, nos termos do art. 126, paragrafo 5o, II, da Lei Complementar no 214, de 16 de janeiro de 2025; II - estar ciente de que a prestacao de declaracao falsa sujeita-me as penalidades administrativas e sancoes penais previstas na legislacao, sem prejuizo do estorno do credito indevidamente apropriado com os acrescimos legais.";

    /**
     * UB121 - Valor da Base de cálculo do crédito presumido.
     */
    @Element(name = "vBCCredPres")
    private String valorBaseCalculoCreditoPresumido;

    /**
     * UB122 - Alíquota do crédito presumido.
     */
    @Element(name = "cCredPres")
    private String classificacaoCreditoPresumido;

    /**
     * UB122a - Declaração de Pagamento ao Fornecedor.
     */
    @Element(name = "xDecPag", required = false)
    private String declaracaoPagamento;

    /**
     * UB123 - grupo de informações do crédito presumido referente ao CBS
     */
    @Element(name = "gIBSCredPres")
    private GCredPres grupoIBSCreditoPresumido;

    /**
     * UB127 - grupo de informações do crédito presumido referente ao CBS
     */
    @Element(name = "gCBSCredPres")
    private GCredPres grupoCBSCreditoPresumido;

    public String getValorBaseCalculoCreditoPresumido() {
        return valorBaseCalculoCreditoPresumido;
    }

    public void setValorBaseCalculoCreditoPresumido(BigDecimal valorBaseCalculoCreditoPresumido) {
        this.valorBaseCalculoCreditoPresumido = DFBigDecimalValidador.tamanho13Com2CasasDecimais(
                valorBaseCalculoCreditoPresumido,
                "Valor da Base de Cálculo do Crédito Presumido"
        );
    }

    public String getClassificacaoCreditoPresumido() {
        return classificacaoCreditoPresumido;
    }

    public void setClassificacaoCreditoPresumido(String classificacaoCreditoPresumido) {
        DFStringValidador.tamanho2N(classificacaoCreditoPresumido, "Classificação do Crédito Presumido");
        this.classificacaoCreditoPresumido = classificacaoCreditoPresumido;
    }

    public String getDeclaracaoPagamento() {
        return declaracaoPagamento;
    }

    /**
     * Aceita somente {@link #DECLARACAO_PAGAMENTO} ou {@link #DECLARACAO_PAGAMENTO_SEM_ACENTUACAO}, os dois textos do XSD.
     */
    public void setDeclaracaoPagamento(String declaracaoPagamento) {
        if (declaracaoPagamento != null && !DECLARACAO_PAGAMENTO.equals(declaracaoPagamento) && !DECLARACAO_PAGAMENTO_SEM_ACENTUACAO.equals(declaracaoPagamento)) {
            throw new IllegalArgumentException("Declaracao de pagamento (xDecPag) deve ser um dos textos do XSD");
        }
        this.declaracaoPagamento = declaracaoPagamento;
    }

    public GCredPres getGrupoIBSCreditoPresumido() {
        return grupoIBSCreditoPresumido;
    }

    public void setGrupoIBSCreditoPresumido(GCredPres grupoIBSCreditoPresumido) {
        this.grupoIBSCreditoPresumido = grupoIBSCreditoPresumido;
    }

    public GCredPres getGrupoCBSCreditoPresumido() {
        return grupoCBSCreditoPresumido;
    }

    public void setGrupoCBSCreditoPresumido(GCredPres grupoCBSCreditoPresumido) {
        this.grupoCBSCreditoPresumido = grupoCBSCreditoPresumido;
    }

    /**
     * UB123 &amp; UB127 - gIBSCredPres &amp; gCBSCredPres - Grupo de informações do crédito presumido referente ao IBS e CBS
     */
    public static class GCredPres extends DFBase {

        private static final long serialVersionUID = -366528394939456792L;

        /**
         * UB124 &amp; UB128 - Percentual do crédito presumido.
         */
        @Element(required = true)
        private String pCredPres;

        /**
         * UB125 &amp; UB129 - Valor do crédito presumido.
         * VCredPres e VCredPresCondSus sao mutuamente exclusivos
         **/
        @Element(required = false)
        private String vCredPres;

        /**
         * UB126 &amp; UB130 - Valor do crédito presumido em condição suspensiva.
         */
        @Element(required = false)
        private String vCredPresCondSus;

        public String getPCredPres() {
            return pCredPres;
        }

        public void setPCredPres(BigDecimal pCredPres) {
            this.pCredPres = DFBigDecimalValidador.tamanho7ComAte4CasasDecimais(pCredPres, "Percentual do Crédito Presumido");
        }

        public String getVCredPres() {
            return vCredPres;
        }

        public void setVCredPres(BigDecimal vCredPres) {
            this.vCredPres = DFBigDecimalValidador.tamanho13Com2CasasDecimais(vCredPres, "Valor do Crédito Presumido");
        }

        public String getVCredPresCondSus() {
            return vCredPresCondSus;
        }

        public void setVCredPresCondSus(BigDecimal vCredPresCondSus) {
            this.vCredPresCondSus = DFBigDecimalValidador.tamanho13Com2CasasDecimais(
                    vCredPresCondSus,
                    "Valor do Crédito Presumido em condição suspensiva"
            );
        }

    }
}
