package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.nfe400.classes.NFEndereco;
import com.fincatto.documentofiscal.nfe400.classes.NFModalidadeFrete;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfo;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoCobranca;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoDestinatario;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoFatura;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoICMSTotal;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoIBSCBSTot;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoIdentificacao;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoLocal;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoParcela;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoTotal;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoTransportador;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoTransporte;
import com.fincatto.documentofiscal.nfe400.classes.nota.NFNotaInfoVolume;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static com.fincatto.documentofiscal.nfe400.danfe.DanfeCanvas.Alinhamento.ESQUERDA;

/**
 * Destinatario, fatura, totais (produtos, ICMS/IPI, IBS/CBS/IS), ISSQN e transporte.
 *
 * @author Marcos Lombardi de Andrade
 */
final class DanfeTotais {

    // rotulos repetidos nos quadros de destinatario, locais de retirada/entrega e transportador
    private static final String ROTULO_CNPJ_CPF = "CNPJ / CPF";
    private static final String ROTULO_ENDERECO = "ENDERE\u00c7O";
    private static final String ROTULO_MUNICIPIO = "MUNIC\u00cdPIO";
    private static final String ROTULO_INSCRICAO_ESTADUAL = "INSCRI\u00c7\u00c3O ESTADUAL";
    private static final String ROTULO_UF = "UF";
    private static final String ROTULO_NOME_RAZAO_SOCIAL = "NOME / RAZ\u00c3O SOCIAL";
    private static final String ROTULO_BAIRRO_DISTRITO = "BAIRRO / DISTRITO";
    private static final String ROTULO_CEP = "CEP";
    private static final String ROTULO_FONE_FAX = "FONE / FAX";
    private static final String TITULO_LOCAL_DE_RETIRADA = "INFORMA\u00c7\u00d5ES DO LOCAL DE RETIRADA";
    private static final String TITULO_LOCAL_DE_ENTREGA = "INFORMA\u00c7\u00d5ES DO LOCAL DE ENTREGA";

    // larguras proporcionais e alinhamentos dos modelos da NT 2026.010; as alturas vem do DanfeLeiaute
    /** Inicio de cada grupo da fatura (e o fim do ultimo). */
    private static final float[] GRUPOS_FATURA = {0f, 0.315f, 0.657f, 1f};
    /** Larguras dos cinco quadros das primeiras linhas de "Total dos produtos" e "Total do ICMS/IPI". */
    private static final float[] PESOS_TOTAIS = {22.3f, 19.7f, 19.9f, 18.2f, 19.9f};
    private static final DateTimeFormatter VENCIMENTO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Classe utilitaria, nao deve ser instanciada.
     */
    private DanfeTotais() {
    }

    /**
     * Quadro com rotulo e valor ja formatado; o valor fica alinhado a esquerda, como no modelo da NT 2026.010.
     */
    private static final class Campo {
        private final String rotulo;
        private final String valor;

        /**
         * @param rotulo rotulo do quadro
         * @param valor valor do quadro, ou null
         */
        private Campo(final String rotulo, final String valor) {
            this.rotulo = rotulo;
            this.valor = valor == null ? "" : valor;
        }
    }

    /**
     * Campo de texto.
     */
    private static Campo texto(final String rotulo, final String valor) {
        return new Campo(rotulo, valor);
    }

    /**
     * Campo numerico, com o valor do XML formatado.
     */
    private static Campo numero(final String rotulo, final String valorXml) {
        return new Campo(rotulo, DanfeFormatador.valor(valorXml));
    }

    /**
     * Desenha destinatario, fatura, totais, ISSQN e transporte.
     *
     * @param canvas area de desenho
     * @param info informacoes da nota
     */
    static void desenhar(final DanfeCanvas canvas, final NFNotaInfo info) {
        destinatario(canvas, info);
        local(canvas, TITULO_LOCAL_DE_RETIRADA, info.getRetirada());
        local(canvas, TITULO_LOCAL_DE_ENTREGA, info.getEntrega());
        fatura(canvas, info.getCobranca());
        totalProdutos(canvas, info.getTotal());
        totalIcms(canvas, info.getTotal() == null ? null : info.getTotal().getIcmsTotal());
        totalIbsCbsIs(canvas, info.getTotal());
        issqn(canvas, info);
        transporte(canvas, info.getTransporte());
    }

    /**
     * Desenha o titulo do bloco depois do espaco entre blocos, abrindo nova pagina se nao couber o titulo e uma linha.
     */
    private static void titulo(final DanfeCanvas canvas, final String texto) {
        canvas.garantir(canvas.leiaute().espacoEntreBlocos + DanfeCanvas.ALTURA_TITULO + canvas.leiaute().alturaQuadro);
        canvas.avancar(canvas.leiaute().espacoEntreBlocos);
        canvas.titulo(texto);
        canvas.avancar(DanfeCanvas.ALTURA_TITULO);
    }

    /**
     * Desenha uma linha de quadros com larguras proporcionais aos pesos.
     */
    private static void linha(final DanfeCanvas canvas, final float[] pesos, final Campo... campos) {
        canvas.garantir(canvas.leiaute().alturaQuadro);
        float soma = 0;
        for (final float peso : pesos) {
            soma += peso;
        }
        float x = 0;
        for (int i = 0; i < campos.length; i++) {
            final float largura = canvas.larguraUtil() * pesos[i] / soma;
            canvas.caixa(x, largura, canvas.leiaute().alturaQuadro, campos[i].rotulo, campos[i].valor, ESQUERDA);
            x += largura;
        }
        canvas.avancar(canvas.leiaute().alturaQuadro);
    }

    /**
     * Desenha linhas de ate quatro quadros de largura igual; recebe apenas os campos que existem.
     */
    private static void linhasIguais(final DanfeCanvas canvas, final List<Campo> campos) {
        for (int i = 0; i < campos.size(); i += 4) {
            final Campo[] linha = campos.subList(i, Math.min(i + 4, campos.size())).toArray(new Campo[0]);
            final float[] pesos = new float[linha.length];
            java.util.Arrays.fill(pesos, 1f);
            linha(canvas, pesos, linha);
        }
    }

    /**
     * Acrescenta o campo somente se o valor existir no XML.
     */
    private static void adicionarSePresente(final List<Campo> campos, final String rotulo, final String valorXml) {
        if (valorXml != null) {
            campos.add(numero(rotulo, valorXml));
        }
    }

    /**
     * Desenha o bloco do destinatario/remetente.
     */
    private static void destinatario(final DanfeCanvas canvas, final NFNotaInfo info) {
        final NFNotaInfoDestinatario destinatario = info.getDestinatario();
        final NFNotaInfoIdentificacao identificacao = info.getIdentificacao();
        final NFEndereco endereco = destinatario == null ? null : destinatario.getEndereco();
        titulo(canvas, "DESTINAT\u00c1RIO / REMETENTE");
        linha(canvas, new float[]{56, 25.5f, 18.5f},
                texto(ROTULO_NOME_RAZAO_SOCIAL, destinatario == null ? "" : destinatario.getRazaoSocial()),
                texto(ROTULO_CNPJ_CPF, destinatario == null ? "" : DanfeFormatador.cnpjOuCpf(destinatario.getCpfj())),
                texto("DATA DE EMISS\u00c3O", identificacao == null ? "" : DanfeFormatador.data(identificacao.getDataHoraEmissao())));
        linha(canvas, new float[]{46, 24, 11.5f, 18.5f},
                texto(ROTULO_ENDERECO, endereco == null ? "" : junta(endereco.getLogradouro(), endereco.getNumero(), endereco.getComplemento())),
                texto(ROTULO_BAIRRO_DISTRITO, endereco == null ? "" : endereco.getBairro()),
                texto(ROTULO_CEP, endereco == null ? "" : DanfeFormatador.cep(endereco.getCep())),
                texto("DATA DE ENTRADA / SA\u00cdDA", identificacao == null ? "" : DanfeFormatador.data(identificacao.getDataHoraSaidaOuEntrada())));
        linha(canvas, new float[]{30, 18, 8, 25.5f, 18.5f},
                texto(ROTULO_MUNICIPIO, endereco == null ? "" : endereco.getDescricaoMunicipio()),
                texto(ROTULO_FONE_FAX, endereco == null ? "" : DanfeFormatador.telefone(endereco.getTelefone())),
                texto(ROTULO_UF, endereco == null ? "" : endereco.getUf()),
                texto(ROTULO_INSCRICAO_ESTADUAL, destinatario == null ? "" : destinatario.getInscricaoEstadual()),
                texto("HORA DE SA\u00cdDA", identificacao == null ? "" : DanfeFormatador.hora(identificacao.getDataHoraSaidaOuEntrada())));
    }

    /**
     * Desenha o quadro do local de retirada ou de entrega (NT 2018.005, itens 5.2 e 5.3), somente se o grupo existir no XML.
     */
    private static void local(final DanfeCanvas canvas, final String titulo, final NFNotaInfoLocal local) {
        if (local == null) {
            return;
        }
        titulo(canvas, titulo);
        linha(canvas, new float[]{56, 25.5f, 18.5f},
                texto(ROTULO_NOME_RAZAO_SOCIAL, local.getNome()),
                texto(ROTULO_CNPJ_CPF, DanfeFormatador.cnpjOuCpf(StringUtils.defaultIfBlank(local.getCnpj(), local.getCpf()))),
                texto(ROTULO_INSCRICAO_ESTADUAL, local.getInscricaoEstadual()));
        linha(canvas, new float[]{46, 35.5f, 18.5f},
                texto(ROTULO_ENDERECO, junta(local.getLogradouro(), local.getNumero(), local.getComplemento())),
                texto(ROTULO_BAIRRO_DISTRITO, local.getBairro()),
                texto(ROTULO_CEP, DanfeFormatador.cep(local.getCep())));
        linha(canvas, new float[]{56, 8, 36},
                texto(ROTULO_MUNICIPIO, local.getNomeMunicipio()),
                texto(ROTULO_UF, local.getUf()),
                texto(ROTULO_FONE_FAX, DanfeFormatador.telefone(local.getTelefone())));
    }

    /**
     * Junta as partes nao vazias com virgula.
     */
    private static String junta(final String... partes) {
        final StringBuilder resultado = new StringBuilder();
        for (final String parte : partes) {
            if (parte != null && !parte.isEmpty()) {
                resultado.append(resultado.length() == 0 ? "" : ", ").append(parte);
            }
        }
        return resultado.toString();
    }

    /**
     * Desenha as duplicatas ou, se a cobranca so tiver a fatura, os dados da fatura; sem nenhuma das duas, o quadro e suprimido.
     */
    private static void fatura(final DanfeCanvas canvas, final NFNotaInfoCobranca cobranca) {
        final boolean comParcelas = cobranca != null && cobranca.getParcelas() != null && !cobranca.getParcelas().isEmpty();
        final NFNotaInfoFatura dadosDaFatura = cobranca == null ? null : cobranca.getFatura();
        if (!comParcelas && dadosDaFatura == null) {
            return;
        }
        titulo(canvas, "FATURA / DUPLICATAS");
        if (!comParcelas) {
            // fat e dup sao independentes no XSD; o quadro impresso deve trazer os dados das suas tags (MOC 7.0, Anexo II, item 3.3.2)
            linha(canvas, new float[]{1, 1, 1, 1},
                    texto("NÚMERO DA FATURA", dadosDaFatura.getNumeroFatura()),
                    numero("VALOR ORIGINAL", dadosDaFatura.getValorOriginalFatura()),
                    numero("VALOR DO DESCONTO", dadosDaFatura.getValorDesconto()),
                    numero("VALOR LÍQUIDO", dadosDaFatura.getValorLiquidoFatura()));
            return;
        }
        final List<NFNotaInfoParcela> parcelas = cobranca.getParcelas();
        for (int i = 0; i < parcelas.size(); i += 3) {
            canvas.garantir(canvas.leiaute().alturaQuadro);
            for (int j = 0; j < 3 && i + j < parcelas.size(); j++) {
                final NFNotaInfoParcela parcela = parcelas.get(i + j);
                final float x = canvas.larguraUtil() * GRUPOS_FATURA[j];
                final float grupo = canvas.larguraUtil() * (GRUPOS_FATURA[j + 1] - GRUPOS_FATURA[j]);
                canvas.caixa(x, grupo * 0.42f, canvas.leiaute().alturaQuadro, "FATURA/DUPLICATA", parcela.getNumeroParcela(), ESQUERDA);
                canvas.caixa(x + grupo * 0.42f, grupo * 0.31f, canvas.leiaute().alturaQuadro, "VENCIMENTO",
                        parcela.getDataVencimento() == null ? "" : VENCIMENTO.format(parcela.getDataVencimento()), ESQUERDA);
                canvas.caixa(x + grupo * 0.73f, grupo * 0.27f, canvas.leiaute().alturaQuadro, "VALOR", DanfeFormatador.valor(parcela.getValorParcela()), ESQUERDA);
            }
            canvas.avancar(canvas.leiaute().alturaQuadro);
        }
    }

    /**
     * Desenha os totais dos produtos e o total da nota: vNFTot (com IBS/CBS/IS) quando informado, senao ICMSTot.vNF.
     */
    private static void totalProdutos(final DanfeCanvas canvas, final NFNotaInfoTotal total) {
        final NFNotaInfoICMSTotal icms = total == null ? null : total.getIcmsTotal();
        final String vNFTot = total == null ? null : total.getVNFTot();
        final String valorNota = vNFTot == null || vNFTot.trim().isEmpty() ? (icms == null ? null : icms.getValorTotalNFe()) : vNFTot;
        titulo(canvas, "TOTAL DOS PRODUTOS E TOTAL DA NOTA");
        linha(canvas, PESOS_TOTAIS,
                numero("VALOR TOTAL DOS PRODUTOS", icms == null ? null : icms.getValorTotalDosProdutosServicos()),
                numero("VALOR DO FRETE", icms == null ? null : icms.getValorTotalFrete()),
                numero("VALOR DO SEGURO", icms == null ? null : icms.getValorTotalSeguro()),
                numero("DESCONTO", icms == null ? null : icms.getValorTotalDesconto()),
                numero("OUTRAS DESPESAS", icms == null ? null : icms.getOutrasDespesasAcessorias()));
        linha(canvas, new float[]{1}, numero("VALOR TOTAL DA NOTA", valorNota));
    }

    /**
     * Desenha o total do ICMS/IPI e, quando existirem no XML, os campos facultativos (FCP, DIFAL e monofasicos).
     */
    private static void totalIcms(final DanfeCanvas canvas, final NFNotaInfoICMSTotal icms) {
        titulo(canvas, "TOTAL DO ICMS / IPI");
        linha(canvas, PESOS_TOTAIS,
                numero("BASE DE C\u00c1LCULO DO ICMS", icms == null ? null : icms.getBaseCalculoICMS()),
                numero("VALOR DO ICMS", icms == null ? null : icms.getValorTotalICMS()),
                numero("BASE DE C\u00c1LCULO DO ICMS ST", icms == null ? null : icms.getBaseCalculoICMSST()),
                numero("VALOR DO ICMS ST", icms == null ? null : icms.getValorTotalICMSST()),
                numero("VALOR DO IPI", icms == null ? null : icms.getValorTotalIPI()));
        if (icms == null) {
            return;
        }
        final List<Campo> facultativos = new ArrayList<>();
        adicionarSePresente(facultativos, "VALOR DO FCP", icms.getValorTotalFundoCombatePobreza());
        adicionarSePresente(facultativos, "VALOR DO FCP RETIDO POR ST", icms.getValorTotalFundoCombatePobrezaST());
        adicionarSePresente(facultativos, "VALOR DO DIFAL NA UF DE DESTINO", icms.getValorICMSPartilhaDestinatario());
        adicionarSePresente(facultativos, "VALOR DO FCP NA UF DE DESTINO", icms.getValorICMSFundoCombatePobreza());
        adicionarSePresente(facultativos, "BC DO ICMS MONOF\u00c1SICO", icms.getQuantidadeTributadaIcmsMonofasico());
        adicionarSePresente(facultativos, "VALOR DO ICMS MONOF\u00c1SICO", icms.getValorTotalIcmsMonofasico());
        adicionarSePresente(facultativos, "BC DO ICMS MONOF\u00c1SICO POR RETEN\u00c7\u00c3O", icms.getQuantidadeTributadaMonofasicoSujeitoRetencao());
        adicionarSePresente(facultativos, "VALOR DO ICMS MONOF\u00c1SICO POR RETEN\u00c7\u00c3O", icms.getValorTotalIcmsSujeitoRetencao());
        linhasIguais(canvas, facultativos);
    }

    /** Bloco da NT 2026.010 (4.1): os quatro quadros fixos sempre aparecem; os monofasicos so com o grupo gMono. */
    private static void totalIbsCbsIs(final DanfeCanvas canvas, final NFNotaInfoTotal total) {
        final NFNotaInfoIBSCBSTot ibscbs = total == null ? null : total.getIbscbsTot();
        final NFNotaInfoIBSCBSTot.GIBS gibs = ibscbs == null ? null : ibscbs.getGIBS();
        titulo(canvas, "TOTAL DO IBS / CBS / IS");
        linha(canvas, new float[]{26.9f, 24.3f, 24.6f, 24.2f},
                numero("VALOR DA CBS", ibscbs == null || ibscbs.getGCBS() == null ? null : ibscbs.getGCBS().getVCBS()),
                numero("VALOR DO IBS UF", gibs == null || gibs.getGIBSUF() == null ? null : gibs.getGIBSUF().getVIBSUF()),
                numero("VALOR DO IBS MUNIC\u00cdPIO", gibs == null || gibs.getGIBSMun() == null ? null : gibs.getGIBSMun().getVIBSMun()),
                numero("VALOR DO IMPOSTO SELETIVO", total == null || total.getIsTot() == null ? null : total.getIsTot().getVIS()));
        if (ibscbs != null && ibscbs.getGMono() != null) {
            final NFNotaInfoIBSCBSTot.GMono mono = ibscbs.getGMono();
            linha(canvas, new float[]{25, 17.3f, 32.7f, 25},
                    numero("VALOR DO IBS MONOF\u00c1SICO", mono.getVIBSMono()),
                    numero("VALOR DA CBS MONOF\u00c1SICA", mono.getVCBSMono()),
                    numero("VALOR DO IBS MONOF\u00c1SICO POR RETEN\u00c7\u00c3O", mono.getVIBSMonoReten()),
                    numero("VALOR DA CBS MONOF\u00c1SICA POR RETEN\u00c7\u00c3O", mono.getVCBSMonoReten()));
        }
    }

    /**
     * Desenha o calculo do ISSQN, somente se o total do ISSQN existir.
     */
    private static void issqn(final DanfeCanvas canvas, final NFNotaInfo info) {
        final NFNotaInfoTotal total = info.getTotal();
        if (total == null || total.getIssqnTotal() == null) {
            return;
        }
        titulo(canvas, "C\u00c1LCULO DO ISSQN");
        linha(canvas, new float[]{28, 24, 24, 24},
                texto("INSCRI\u00c7\u00c3O MUNICIPAL", info.getEmitente() == null ? "" : info.getEmitente().getInscricaoMunicipal()),
                numero("VALOR TOTAL DOS SERVI\u00c7OS", total.getIssqnTotal().getValorTotalServicosSobNaoIncidenciaNaoTributadosICMS()),
                numero("BASE DE C\u00c1LCULO DO ISSQN", total.getIssqnTotal().getBaseCalculoISS()),
                numero("VALOR DO ISSQN", total.getIssqnTotal().getValorTotalISS()));
    }

    /**
     * Desenha transportador e volumes, somente se o grupo de transporte existir.
     */
    private static void transporte(final DanfeCanvas canvas, final NFNotaInfoTransporte transporte) {
        if (transporte == null) {
            return;
        }
        final NFNotaInfoTransportador transportador = transporte.getTransportador();
        titulo(canvas, "TRANSPORTADOR / VOLUMES TRANSPORTADOS");
        linha(canvas, new float[]{30, 14, 14, 14, 8, 20},
                texto("RAZ\u00c3O SOCIAL", transportador == null ? "" : transportador.getRazaoSocial()),
                texto("FRETE POR CONTA", frete(transporte.getModalidadeFrete())),
                texto("C\u00d3DIGO ANTT", transporte.getVeiculo() == null ? "" : transporte.getVeiculo().getRegistroNacionalTransportadorCarga()),
                texto("PLACA DO VE\u00cdCULO", transporte.getVeiculo() == null ? "" : transporte.getVeiculo().getPlacaVeiculo()),
                texto(ROTULO_UF, transporte.getVeiculo() == null ? "" : transporte.getVeiculo().getUf()),
                texto(ROTULO_CNPJ_CPF, transportador == null ? "" : DanfeFormatador.cnpjOuCpf(transportador.getCnpj() != null ? transportador.getCnpj() : transportador.getCpf())));
        linha(canvas, new float[]{40, 24, 8, 28},
                texto(ROTULO_ENDERECO, transportador == null ? "" : transportador.getEnderecoComplemento()),
                texto(ROTULO_MUNICIPIO, transportador == null ? "" : transportador.getNomeMunicipio()),
                texto(ROTULO_UF, transportador == null ? "" : transportador.getUf()),
                texto(ROTULO_INSCRICAO_ESTADUAL, transportador == null ? "" : transportador.getInscricaoEstadual()));
        volumes(canvas, transporte.getVolumes());
    }

    /**
     * Desenha uma linha para todos os volumes: quantidades e pesos somados; especie, marca e numeracao do primeiro.
     */
    private static void volumes(final DanfeCanvas canvas, final List<NFNotaInfoVolume> volumes) {
        if (volumes == null || volumes.isEmpty()) {
            return;
        }
        BigInteger quantidade = BigInteger.ZERO;
        BigDecimal bruto = BigDecimal.ZERO;
        BigDecimal liquido = BigDecimal.ZERO;
        for (final NFNotaInfoVolume volume : volumes) {
            quantidade = volume.getQuantidadeVolumesTransportados() == null ? quantidade : quantidade.add(volume.getQuantidadeVolumesTransportados());
            bruto = volume.getPesoBruto() == null ? bruto : bruto.add(new BigDecimal(volume.getPesoBruto()));
            liquido = volume.getPesoLiquido() == null ? liquido : liquido.add(new BigDecimal(volume.getPesoLiquido()));
        }
        final NFNotaInfoVolume primeiro = volumes.get(0);
        linha(canvas, new float[]{16, 20, 16, 18, 15, 15},
                texto("QUANTIDADE", quantidade.toString()),
                texto("ESP\u00c9CIE", primeiro.getEspecieVolumesTransportados()),
                texto("MARCA", primeiro.getMarca()),
                texto("NUMERA\u00c7\u00c3O", primeiro.getNumeracaoVolumesTransportados()),
                texto("PESO BRUTO", DanfeFormatador.valor(bruto.toPlainString()) + " kg"),
                texto("PESO L\u00cdQUIDO", DanfeFormatador.valor(liquido.toPlainString()) + " kg"));
    }

    /**
     * @return codigo e modalidade do frete abreviada, como no modelo da NT 2026.010 ("0 - Remetente"), ou vazio se nula
     */
    private static String frete(final NFModalidadeFrete modalidade) {
        if (modalidade == null) {
            return "";
        }
        switch (modalidade) {
            case CONTRATACAO_POR_CONTA_DO_REMETENTE:
                return "0 - Remetente";
            case CONTRATACAO_POR_CONTA_DO_DESTINATARIO:
                return "1 - Destinat\u00e1rio";
            case CONTRATACAO_POR_CONTA_DE_TERCEIROS:
                return "2 - Terceiros";
            case PROPRIO_POR_CONTA_DO_REMETENTE:
                return "3 - Pr\u00f3prio remetente";
            case PROPRIO_POR_CONTA_DO_DESTINATARIO:
                return "4 - Pr\u00f3prio destinat\u00e1rio";
            case SEM_OCORRENCIA_TRANSPORTE:
                return "9 - Sem frete";
            default:
                return modalidade.getCodigo() + " - " + modalidade.getDescricao();
        }
    }
}
