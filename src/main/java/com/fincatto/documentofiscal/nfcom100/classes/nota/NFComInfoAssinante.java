package com.fincatto.documentofiscal.nfcom100.classes.nota;

import com.fincatto.documentofiscal.DFBase;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoAssinante;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoServicoUtilizado;
import com.fincatto.documentofiscal.validadores.DFStringValidador;
import java.time.LocalDate;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/**
 * <h1>Dados do assinante</h1>
 * Grupo {@code assinante} da NFCom.
 */
@Root(name = "assinante")
@Namespace(reference = "http://www.portalfiscal.inf.br/nfcom")
public class NFComInfoAssinante extends DFBase {

    private static final long serialVersionUID = 126559133221550987L;

    @Element(name = "iCodAssinante")
    private String codigoAssinante; // iCodAssinante

    @Element(name = "tpAssinante")
    private NFComTipoAssinante tipoAssinante; // tpAssinante

    @Element(name = "tpServUtil")
    private NFComTipoServicoUtilizado tipoServicoUtilizado; // tpServUtil

    @Element(name = "nContrato", required = false)
    private String numeroContrato; // nContrato

    @Element(name = "dContratoIni", required = false)
    private LocalDate dataInicioContrato; // dContratoIni

    @Element(name = "dContratoFim", required = false)
    private LocalDate dataFimContrato; // dContratoFim

    @Element(name = "NroTermPrinc", required = false)
    private String numeroTerminalPrincipal; // NroTermPrinc

    @Element(name = "cUFPrinc", required = false)
    private DFUnidadeFederativa codigoUFTerminalPrincipal; // cUFPrinc

    @Element(name = "cMunPrinc", required = false)
    private String codigoMunicipioTerminalPrincipal; // cMunPrinc

    @Element(name = "NroTermAdic", required = false)
    private String numeroTerminalAdicional; // NroTermAdic

    @Element(name = "cUFAdic", required = false)
    private DFUnidadeFederativa codigoUFTerminalAdicional; // cUFAdic

    public String getCodigoAssinante() {
        return this.codigoAssinante;
    }

    /**
     * Código único de Identificação do assinante
     * <p>Tag {@code iCodAssinante}.</p>
     */
    public void setCodigoAssinante(final String codigoAssinante) {
        DFStringValidador.validaIntervalo(codigoAssinante, 1, 30, "Código único de Identificação do assinante");
        this.codigoAssinante = codigoAssinante;
    }

    public NFComTipoAssinante getTipoAssinante() {
        return this.tipoAssinante;
    }

    /**
     * Tipo de assinante 1-Comercial; 2-Industrial; 3-Residencial/Pessoa Física; 4-Produtor Rural; 5-Órgão da
     * administração pública estadual direta e suas fundações e autarquias, quando mantidas pelo poder público
     * estadual e regidas por normas de direito público, nos termos do Convênio ICMS 107/95; 6-Prestador de serviço
     * de telecomunicação responsável pelo recolhimento do imposto incidente sobre a cessão dos meios de rede do
     * prestador do serviço ao usuário final, nos termos do Convênio ICMS 17/13 ; 7-Missões Diplomáticas, Repartições
     * Consulares e Organismos Internacionais, nos termos do Convênio ICMS 158/94 ; 8-Igrejas e Templos de qualquer
     * natureza ; 99-Outros não especificados anteriormente
     * <p>Tag {@code tpAssinante}.</p>
     */
    public void setTipoAssinante(final NFComTipoAssinante tipoAssinante) {
        this.tipoAssinante = tipoAssinante;
    }

    public NFComTipoServicoUtilizado getTipoServicoUtilizado() {
        return this.tipoServicoUtilizado;
    }

    /**
     * Tipo de serviço utilizado 1-Telefonia; 2-Comunicação de dados; 3-TV por Assinatura;4 - Provimento de acesso à
     * Internet; 5-Multimídia; 6-Outros; 7-Varios;
     * <p>Tag {@code tpServUtil}.</p>
     */
    public void setTipoServicoUtilizado(final NFComTipoServicoUtilizado tipoServicoUtilizado) {
        this.tipoServicoUtilizado = tipoServicoUtilizado;
    }

    public String getNumeroContrato() {
        return this.numeroContrato;
    }

    /**
     * Número do Contrato do assinante
     * <p>Tag {@code nContrato}.</p>
     */
    public void setNumeroContrato(final String numeroContrato) {
        DFStringValidador.validaIntervalo(numeroContrato, 1, 20, "Número do Contrato do assinante");
        this.numeroContrato = numeroContrato;
    }

    public LocalDate getDataInicioContrato() {
        return this.dataInicioContrato;
    }

    /**
     * Data de início do contrato Formato AAAA-MM-DD
     * <p>Tag {@code dContratoIni}.</p>
     */
    public void setDataInicioContrato(final LocalDate dataInicioContrato) {
        this.dataInicioContrato = dataInicioContrato;
    }

    public LocalDate getDataFimContrato() {
        return this.dataFimContrato;
    }

    /**
     * Data de término do contrato Formato AAAA-MM-DD
     * <p>Tag {@code dContratoFim}.</p>
     */
    public void setDataFimContrato(final LocalDate dataFimContrato) {
        this.dataFimContrato = dataFimContrato;
    }

    public String getNumeroTerminalPrincipal() {
        return this.numeroTerminalPrincipal;
    }

    /**
     * Número do Terminal Principal do serviço contratado Em se tratando de plano de prestação de serviço telefônico
     * corporativo, familiar ou similares, informar o número do terminal telefônico principal do plano.
     * <p>Tag {@code NroTermPrinc}.</p>
     */
    public void setNumeroTerminalPrincipal(final String numeroTerminalPrincipal) {
        DFStringValidador.validaIntervalo(numeroTerminalPrincipal, 7, 12, "Número do Terminal Principal do serviço contratado", true);
        this.numeroTerminalPrincipal = numeroTerminalPrincipal;
    }

    public DFUnidadeFederativa getCodigoUFTerminalPrincipal() {
        return this.codigoUFTerminalPrincipal;
    }

    /**
     * Código da UF de habilitação do terminal Utilizar a Tabela do IBGE de código de unidades da federação.
     * <p>Tag {@code cUFPrinc}.</p>
     */
    public void setCodigoUFTerminalPrincipal(final DFUnidadeFederativa codigoUFTerminalPrincipal) {
        this.codigoUFTerminalPrincipal = codigoUFTerminalPrincipal;
    }

    public String getCodigoMunicipioTerminalPrincipal() {
        return this.codigoMunicipioTerminalPrincipal;
    }

    /**
     * Código do município do terminal
     * <p>Tag {@code cMunPrinc}.</p>
     */
    public void setCodigoMunicipioTerminalPrincipal(final String codigoMunicipioTerminalPrincipal) {
        DFStringValidador.validaIntervalo(codigoMunicipioTerminalPrincipal, 7, 7, "Código do município do terminal", true);
        this.codigoMunicipioTerminalPrincipal = codigoMunicipioTerminalPrincipal;
    }

    public String getNumeroTerminalAdicional() {
        return this.numeroTerminalAdicional;
    }

    /**
     * Número dos Terminais adicionais do serviço contratado
     * <p>Tag {@code NroTermAdic}.</p>
     */
    public void setNumeroTerminalAdicional(final String numeroTerminalAdicional) {
        DFStringValidador.validaIntervalo(numeroTerminalAdicional, 7, 12, "Número dos Terminais adicionais do serviço contratado", true);
        this.numeroTerminalAdicional = numeroTerminalAdicional;
    }

    public DFUnidadeFederativa getCodigoUFTerminalAdicional() {
        return this.codigoUFTerminalAdicional;
    }

    /**
     * Código da UF de habilitação do terminal
     * <p>Tag {@code cUFAdic}.</p>
     */
    public void setCodigoUFTerminalAdicional(final DFUnidadeFederativa codigoUFTerminalAdicional) {
        this.codigoUFTerminalAdicional = codigoUFTerminalAdicional;
    }

}
