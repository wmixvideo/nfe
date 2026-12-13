package com.fincatto.documentofiscal.nfcom100;

import com.fincatto.documentofiscal.DFAmbiente;
import com.fincatto.documentofiscal.DFModelo;
import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocolo;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocoloInfo;
import com.fincatto.documentofiscal.nfcom100.classes.NFComProtocoloInfoFisco;
import com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico.NFComConsStatServ;
import com.fincatto.documentofiscal.nfcom100.classes.consultastatusservico.NFComConsStatServRet;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComFinalidade;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComIndicadorIEDestinatario;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComModeloNotaReferenciada;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComMotivoSubstituicao;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComRegimeTributario;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaICMS;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComSituacaoTributariaPISCOFINS;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoAssinante;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEmissao;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoEnteGovernamental;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoFaturamento;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoOperacaoCompraGovernamental;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoProcesso;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoReceitaBrutaSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoRessarcimento;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComTipoServicoUtilizado;
import com.fincatto.documentofiscal.nfcom100.classes.def.NFComUnidadeMedida;
import com.fincatto.documentofiscal.nfcom100.classes.envio.NFComEnvioRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComDetalhamentoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEvento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.NFComInfoEventoRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.evento.cancelamento.NFComEnviaEventoCancelamento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComEventoCancelamentoTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComEventoTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComTotalTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.tributacaosimplesnacional.NFComTributacaoItemSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoCancelamentoVinculacaoPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.evento.vinculacaopagamento.NFComEnviaEventoVinculacaoPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComCBSSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComCBSZonaFrancaManaus;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComCompraGovernamental;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComDevolucaoTributo;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComDiferimento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComEndereco;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComEnderecoDestinatario;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComEstornoCredito;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComIBSCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComIBSMunicipio;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComIBSSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComIBSUF;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfo;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoAssinante;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoAutorizacaoDownload;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoCofaturamento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoDestinatario;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoEmitente;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoFatura;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoFaturaPIX;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoFaturamentoCentralizado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoFidelidade;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoIdentificacao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoInformacoesAdicionais;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItem;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImposto;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoCOFINS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoFUNTTEL;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoFUST;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMS00;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMS20;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMS40;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMS51;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMS90;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMSSN;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoICMSUFDestino;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoPIS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemImpostoRetencao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemPagamentoAntecipado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemProcesso;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemProcessoReferenciado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemProcessoReferenciadoIBSCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemProduto;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoItemRessarcimento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoNotaReferenciada;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoPagamentoVinculado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoSubstituicao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoSuplementar;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoTotal;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoTotalICMS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComInfoTotalRetencao;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComPagamento;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComProcessado;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComReducaoAliquota;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComResponsavelTecnico;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalEstornoCredito;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalIBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalIBSCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalIBSMunicipio;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalIBSUF;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTotalSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTributacaoCompraGovernamental;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTributacaoIBSCBS;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTributacaoRegular;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFComTributacaoSimplesNacional;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsulta;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComNotaConsultaRetorno;
import com.fincatto.documentofiscal.nfcom100.classes.nota.consulta.NFComProtocoloEvento;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraChave;
import com.fincatto.documentofiscal.nfcom100.utils.NFComGeraQRCode;
import com.fincatto.documentofiscal.nfe400.classes.NFNotaInfoImpostoTributacaoIBSCBS;
import com.fincatto.documentofiscal.utils.DFAssinaturaDigital;
import com.fincatto.documentofiscal.utils.DFPersister;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Collections;

public class FabricaDeObjetosFakeNFCom {

    public static NFComInfoIdentificacao getNFComInfoIdentificacao() {
        final NFComInfoIdentificacao ide = new NFComInfoIdentificacao();
        ide.setCodigoUF(DFUnidadeFederativa.RS);
        ide.setAmbiente(DFAmbiente.HOMOLOGACAO);
        ide.setModelo(DFModelo.NFCOM);
        ide.setSerie(1);
        ide.setNumero(123);
        ide.setCodigoNumerico("1234567");
        ide.setDigitoVerificador("4");
        ide.setDataHoraEmissao(ZonedDateTime.of(2026, 5, 10, 10, 30, 0, 0, ZoneId.of("America/Sao_Paulo")));
        ide.setTipoEmissao(NFComTipoEmissao.NORMAL);
        ide.setNumeroSiteAutorizador("0");
        ide.setCodigoMunicipioFatoGerador("4314902");
        ide.setFinalidade(NFComFinalidade.NORMAL);
        ide.setTipoFaturamento(NFComTipoFaturamento.FATURAMENTO_NORMAL);
        ide.setVersaoProcessoEmissao("java-nfe-1.0");
        return ide;
    }

    public static NFComEndereco getNFComEndereco() {
        final NFComEndereco endereco = new NFComEndereco();
        endereco.setLogradouro("Rua dos Andradas");
        endereco.setNumero("1000");
        endereco.setBairro("Centro Historico");
        endereco.setCodigoMunicipio("4314902");
        endereco.setDescricaoMunicipio("Porto Alegre");
        endereco.setCep("90020000");
        endereco.setUf("RS");
        endereco.setTelefone("5132101000");
        endereco.setEmail("fiscal@empresa.com.br");
        return endereco;
    }

    public static NFComInfoEmitente getNFComInfoEmitente() {
        final NFComInfoEmitente emitente = new NFComInfoEmitente();
        emitente.setCnpj("12345678000195");
        emitente.setInscricaoEstadual("0961234567");
        emitente.setRegimeTributario(NFComRegimeTributario.REGIME_NORMAL);
        emitente.setRazaoSocial("TELECOM TESTE LTDA");
        emitente.setNomeFantasia("TELECOM TESTE");
        emitente.setEndereco(getNFComEndereco());
        return emitente;
    }

    public static NFComInfoDestinatario getNFComInfoDestinatario() {
        final NFComEnderecoDestinatario endereco = new NFComEnderecoDestinatario();
        endereco.setLogradouro("Avenida Ipiranga");
        endereco.setNumero("6681");
        endereco.setBairro("Partenon");
        endereco.setCodigoMunicipio("4314902");
        endereco.setDescricaoMunicipio("Porto Alegre");
        endereco.setCep("90619900");
        endereco.setUf("RS");

        final NFComInfoDestinatario destinatario = new NFComInfoDestinatario();
        destinatario.setRazaoSocial("NF-E EMITIDA EM AMBIENTE DE HOMOLOGACAO - SEM VALOR FISCAL");
        destinatario.setCpf("12345678909");
        destinatario.setIndicadorIEDestinatario(NFComIndicadorIEDestinatario.NAO_CONTRIBUINTE);
        destinatario.setEndereco(endereco);
        return destinatario;
    }

    public static NFComInfoAssinante getNFComInfoAssinante() {
        final NFComInfoAssinante assinante = new NFComInfoAssinante();
        assinante.setCodigoAssinante("998877");
        assinante.setTipoAssinante(NFComTipoAssinante.RESIDENCIAL_PESSOA_FISICA);
        assinante.setTipoServicoUtilizado(NFComTipoServicoUtilizado.PROVIMENTO_ACESSO_INTERNET);
        assinante.setNumeroContrato("CT-2026-0001");
        assinante.setDataInicioContrato(LocalDate.of(2026, 1, 1));
        return assinante;
    }

    public static NFComInfoItem getNFComInfoItem() {
        final NFComInfoItemProduto produto = new NFComInfoItemProduto();
        produto.setCodigo("PLANO100");
        produto.setDescricao("Plano de internet 100 Mbps");
        produto.setCodigoClassificacao("0400401");
        produto.setCfop("5307");
        produto.setUnidadeMedida(NFComUnidadeMedida.UN);
        produto.setQuantidadeFaturada(new BigDecimal("1.0000"));
        produto.setValorItem(new BigDecimal("100.00"));
        produto.setValorProduto(new BigDecimal("100.00"));

        final NFComInfoItemImpostoICMS00 icms = new NFComInfoItemImpostoICMS00();
        icms.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_00);
        icms.setValorBaseCalculo(new BigDecimal("100.00"));
        icms.setAliquotaICMS(new BigDecimal("17.00"));
        icms.setValorICMS(new BigDecimal("17.00"));

        final NFComInfoItemImpostoPIS pis = new NFComInfoItemImpostoPIS();
        pis.setSituacaoTributaria(NFComSituacaoTributariaPISCOFINS.CST_01);
        pis.setValorBaseCalculo(new BigDecimal("100.00"));
        pis.setAliquotaPIS(new BigDecimal("0.65"));
        pis.setValorPIS(new BigDecimal("0.65"));

        final NFComInfoItemImpostoCOFINS cofins = new NFComInfoItemImpostoCOFINS();
        cofins.setSituacaoTributaria(NFComSituacaoTributariaPISCOFINS.CST_01);
        cofins.setValorBaseCalculo(new BigDecimal("100.00"));
        cofins.setAliquotaCOFINS(new BigDecimal("3.00"));
        cofins.setValorCOFINS(new BigDecimal("3.00"));

        final NFComInfoItemImposto imposto = new NFComInfoItemImposto();
        imposto.setIcms00(icms);
        imposto.setPis(pis);
        imposto.setCofins(cofins);

        final NFComInfoItem item = new NFComInfoItem();
        item.setNumeroItem("1");
        item.setProduto(produto);
        item.setImposto(imposto);
        return item;
    }

    public static NFComInfoTotal getNFComInfoTotal() {
        final NFComInfoTotalICMS icmsTot = new NFComInfoTotalICMS();
        icmsTot.setValorTotalBaseCalculo(new BigDecimal("100.00"));
        icmsTot.setValorTotalICMS(new BigDecimal("17.00"));
        icmsTot.setValorTotalICMSDesonerado(BigDecimal.ZERO);
        icmsTot.setValorTotalFundoCombatePobreza(BigDecimal.ZERO);

        final NFComInfoTotalRetencao retencao = new NFComInfoTotalRetencao();
        retencao.setValorRetidoPIS(BigDecimal.ZERO);
        retencao.setValorRetidoCOFINS(BigDecimal.ZERO);
        retencao.setValorRetidoCSLL(BigDecimal.ZERO);
        retencao.setValorRetidoIRRF(BigDecimal.ZERO);

        final NFComInfoTotal total = new NFComInfoTotal();
        total.setValorTotalProdutos(new BigDecimal("100.00"));
        total.setIcmsTotal(icmsTot);
        total.setValorTotalCOFINS(new BigDecimal("3.00"));
        total.setValorTotalPIS(new BigDecimal("0.65"));
        total.setValorTotalFUNTTEL(BigDecimal.ZERO);
        total.setValorTotalFUST(BigDecimal.ZERO);
        total.setRetencoesTributos(retencao);
        total.setValorTotalDesconto(BigDecimal.ZERO);
        total.setValorTotalOutros(BigDecimal.ZERO);
        total.setValorTotalNF(new BigDecimal("100.00"));
        return total;
    }

    public static NFComInfoFatura getNFComInfoFatura() {
        final NFComInfoFatura fatura = new NFComInfoFatura();
        fatura.setCompetencia("202605");
        fatura.setDataVencimento(LocalDate.of(2026, 6, 10));
        fatura.setDataInicioPeriodoUso(LocalDate.of(2026, 4, 1));
        fatura.setDataFimPeriodoUso(LocalDate.of(2026, 4, 30));
        fatura.setCodigoBarras("23790000000000000000000000000000000000000000");
        return fatura;
    }

    /**
     * NFCom minima, sem assinatura, com chave e QR Code calculados.
     */
    public static NFCom getNFCom() throws Exception {
        final NFComInfo info = new NFComInfo();
        info.setVersao(NFComConfig.VERSAO);
        info.setIdentificacao(getNFComInfoIdentificacao());
        info.setEmitente(getNFComInfoEmitente());
        info.setDestinatario(getNFComInfoDestinatario());
        info.setAssinante(getNFComInfoAssinante());
        info.setItens(Collections.singletonList(getNFComInfoItem()));
        info.setTotal(getNFComInfoTotal());
        info.setFatura(getNFComInfoFatura());

        final NFCom nfcom = new NFCom();
        nfcom.setInfo(info);

        final NFComGeraChave geraChave = new NFComGeraChave(nfcom);
        info.getIdentificacao().setDigitoVerificador(String.valueOf(geraChave.getDV()));
        info.setIdentificador(geraChave.getChaveAcesso());

        final NFComInfoSuplementar suplementar = new NFComInfoSuplementar();
        suplementar.setQrCode(new NFComGeraQRCode(nfcom, new NFComConfigFake()).getQRCode());
        nfcom.setInfoSuplementar(suplementar);
        return nfcom;
    }

    /**
     * NFCom com o grupo de IBS/CBS da reforma tributaria no item e no total.
     */
    public static NFCom getNFComComIBSCBS() throws Exception {
        final NFCom nfcom = getNFCom();

        final NFComIBSUF ibsUF = new NFComIBSUF();
        ibsUF.setAliquotaIBSUF(new BigDecimal("0.10"));
        ibsUF.setValorIBSUF(new BigDecimal("0.10"));
        final NFComIBSMunicipio ibsMun = new NFComIBSMunicipio();
        ibsMun.setAliquotaIBSMunicipio(BigDecimal.ZERO);
        ibsMun.setValorIBSMunicipio(BigDecimal.ZERO);
        final NFComCBS cbs = new NFComCBS();
        cbs.setAliquotaCBS(new BigDecimal("0.90"));
        cbs.setValorCBS(new BigDecimal("0.90"));
        final NFComIBSCBS grupo = new NFComIBSCBS();
        grupo.setValorBaseCalculo(new BigDecimal("100.00"));
        grupo.setIbsUF(ibsUF);
        grupo.setIbsMunicipio(ibsMun);
        grupo.setValorIBS(new BigDecimal("0.10"));
        grupo.setCbs(cbs);
        final NFComTributacaoIBSCBS tributacao = new NFComTributacaoIBSCBS();
        tributacao.setSituacaoTributaria(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        tributacao.setClassificacaoTributaria("000001");
        tributacao.setIbsCbs(grupo);
        nfcom.getInfo().getItens().get(0).getImposto().setIbsCbs(tributacao);

        final NFComTotalIBSUF totalUF = new NFComTotalIBSUF();
        totalUF.setValorDiferimento(BigDecimal.ZERO);
        totalUF.setValorDevolucaoTributo(BigDecimal.ZERO);
        totalUF.setValorIBSUF(new BigDecimal("0.10"));
        final NFComTotalIBSMunicipio totalMun = new NFComTotalIBSMunicipio();
        totalMun.setValorDiferimento(BigDecimal.ZERO);
        totalMun.setValorDevolucaoTributo(BigDecimal.ZERO);
        totalMun.setValorIBSMunicipio(BigDecimal.ZERO);
        final NFComTotalIBS totalIBS = new NFComTotalIBS();
        totalIBS.setIbsUF(totalUF);
        totalIBS.setIbsMunicipio(totalMun);
        totalIBS.setValorIBS(new BigDecimal("0.10"));
        final NFComTotalCBS totalCBS = new NFComTotalCBS();
        totalCBS.setValorDiferimento(BigDecimal.ZERO);
        totalCBS.setValorDevolucaoTributo(BigDecimal.ZERO);
        totalCBS.setValorCBS(new BigDecimal("0.90"));
        final NFComTotalIBSCBS totalIBSCBS = new NFComTotalIBSCBS();
        totalIBSCBS.setValorBaseCalculo(new BigDecimal("100.00"));
        totalIBSCBS.setIbs(totalIBS);
        totalIBSCBS.setCbs(totalCBS);
        nfcom.getInfo().getTotal().setIbsCbsTotal(totalIBSCBS);
        nfcom.getInfo().getTotal().setValorTotalDFe(new BigDecimal("101.00"));
        return nfcom;
    }

    /**
     * NFCom assinada com o protocolo de autorizacao (nfcomProc).
     */
    public static NFComProcessado getNFComProcessado() throws Exception {
        final String xmlAssinado = new DFAssinaturaDigital(new NFComConfigFake()).assinarDocumento(getNFCom().toString(), "infNFCom");
        final NFCom nfcomAssinada = new DFPersister().read(NFCom.class, xmlAssinado);

        final NFComProtocoloInfo protocoloInfo = new NFComProtocoloInfo();
        protocoloInfo.setAmbiente(DFAmbiente.HOMOLOGACAO);
        protocoloInfo.setVersaoAplicacao("RS20260510103000");
        protocoloInfo.setChave(nfcomAssinada.getInfo().getChaveAcesso());
        protocoloInfo.setDataRecebimento(ZonedDateTime.of(2026, 5, 10, 10, 30, 5, 0, ZoneId.of("America/Sao_Paulo")));
        protocoloInfo.setNumeroProtocolo("3432600000012345");
        protocoloInfo.setValidador(nfcomAssinada.getAssinatura().getSignedInfo().getReference().getDigestValue());
        protocoloInfo.setStatus("100");
        protocoloInfo.setMotivo("Autorizado o uso da NFCom");

        final NFComProtocolo protocolo = new NFComProtocolo();
        protocolo.setVersao(NFComConfig.VERSAO);
        protocolo.setProtocoloInfo(protocoloInfo);

        final NFComProcessado processado = new NFComProcessado();
        processado.setVersao(NFComConfig.VERSAO);
        processado.setNfcom(nfcomAssinada);
        processado.setProtocolo(protocolo);
        return processado;
    }

    // ---- objetos completos por classe, usados nos testes de cada classe ----

    public static NFComCBS getNFComCBS() {
        final NFComCBS objeto = new NFComCBS();
        objeto.setAliquotaCBS(new BigDecimal("17.50"));
        objeto.setDiferimento(FabricaDeObjetosFakeNFCom.getNFComDiferimento());
        objeto.setDevolucaoTributo(FabricaDeObjetosFakeNFCom.getNFComDevolucaoTributo());
        objeto.setReducaoAliquota(FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota());
        objeto.setCbsZonaFrancaManaus(FabricaDeObjetosFakeNFCom.getNFComCBSZonaFrancaManaus());
        objeto.setValorCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComCBSSimplesNacional getNFComCBSSimplesNacional() {
        final NFComCBSSimplesNacional objeto = new NFComCBSSimplesNacional();
        objeto.setAliquotaCBS(new BigDecimal("17.50"));
        objeto.setValorCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComCBSZonaFrancaManaus getNFComCBSZonaFrancaManaus() {
        final NFComCBSZonaFrancaManaus objeto = new NFComCBSZonaFrancaManaus();
        objeto.setAliquotaEfetivaRegularCBS(new BigDecimal("17.50"));
        objeto.setValorTributoRegularCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComCompraGovernamental getNFComCompraGovernamental() {
        final NFComCompraGovernamental objeto = new NFComCompraGovernamental();
        objeto.setTipoEnteGovernamental(NFComTipoEnteGovernamental.UNIAO);
        objeto.setPercentualRedutor(new BigDecimal("17.50"));
        objeto.setTipoOperacaoGovernamental(NFComTipoOperacaoCompraGovernamental.FORNECIMENTO_PAGAMENTO_POSTERIOR);
        objeto.setChavesDFeAnteriores(Collections.singletonList("43260512345678000195620010000001231012345673"));
        return objeto;
    }

    public static NFComDevolucaoTributo getNFComDevolucaoTributo() {
        final NFComDevolucaoTributo objeto = new NFComDevolucaoTributo();
        objeto.setPercentualDevolucaoTributo(new BigDecimal("17.50"));
        objeto.setValorDevolucaoTributo(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComDiferimento getNFComDiferimento() {
        final NFComDiferimento objeto = new NFComDiferimento();
        objeto.setPercentualDiferimento(new BigDecimal("17.50"));
        objeto.setValorDiferimento(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComEnderecoDestinatario getNFComEnderecoDestinatario() {
        final NFComEnderecoDestinatario objeto = new NFComEnderecoDestinatario();
        objeto.setLogradouro("ABCDEFGH");
        objeto.setNumero("ABCDEFGH");
        objeto.setComplemento("ABCDEFGH");
        objeto.setBairro("ABCDEFGH");
        objeto.setCodigoMunicipio("1234567");
        objeto.setDescricaoMunicipio("ABCDEFGH");
        objeto.setCep("12345678");
        objeto.setUf("AB");
        objeto.setCodigoPais("1234");
        objeto.setDescricaoPais("ABCDEFGH");
        objeto.setTelefone("5132101000");
        objeto.setEmail("fiscal@empresa.com.br");
        return objeto;
    }

    public static NFComEstornoCredito getNFComEstornoCredito() {
        final NFComEstornoCredito objeto = new NFComEstornoCredito();
        objeto.setValorIBSEstornado(new BigDecimal("100.00"));
        objeto.setValorCBSEstornado(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComIBSCBS getNFComIBSCBS() {
        final NFComIBSCBS objeto = new NFComIBSCBS();
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setIbsUF(FabricaDeObjetosFakeNFCom.getNFComIBSUF());
        objeto.setIbsMunicipio(FabricaDeObjetosFakeNFCom.getNFComIBSMunicipio());
        objeto.setValorIBS(new BigDecimal("100.00"));
        objeto.setCbs(FabricaDeObjetosFakeNFCom.getNFComCBS());
        objeto.setTributacaoRegular(FabricaDeObjetosFakeNFCom.getNFComTributacaoRegular());
        objeto.setTributacaoCompraGovernamental(FabricaDeObjetosFakeNFCom.getNFComTributacaoCompraGovernamental());
        return objeto;
    }

    public static NFComIBSMunicipio getNFComIBSMunicipio() {
        final NFComIBSMunicipio objeto = new NFComIBSMunicipio();
        objeto.setAliquotaIBSMunicipio(new BigDecimal("17.50"));
        objeto.setDiferimento(FabricaDeObjetosFakeNFCom.getNFComDiferimento());
        objeto.setDevolucaoTributo(FabricaDeObjetosFakeNFCom.getNFComDevolucaoTributo());
        objeto.setReducaoAliquota(FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota());
        objeto.setValorIBSMunicipio(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComIBSSimplesNacional getNFComIBSSimplesNacional() {
        final NFComIBSSimplesNacional objeto = new NFComIBSSimplesNacional();
        objeto.setAliquotaIBS(new BigDecimal("17.50"));
        objeto.setValorIBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComIBSUF getNFComIBSUF() {
        final NFComIBSUF objeto = new NFComIBSUF();
        objeto.setAliquotaIBSUF(new BigDecimal("17.50"));
        objeto.setDiferimento(FabricaDeObjetosFakeNFCom.getNFComDiferimento());
        objeto.setDevolucaoTributo(FabricaDeObjetosFakeNFCom.getNFComDevolucaoTributo());
        objeto.setReducaoAliquota(FabricaDeObjetosFakeNFCom.getNFComReducaoAliquota());
        objeto.setValorIBSUF(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfo getNFComInfo() {
        final NFComInfo objeto = new NFComInfo();
        objeto.setIdentificacao(FabricaDeObjetosFakeNFCom.getNFComInfoIdentificacao());
        objeto.setEmitente(FabricaDeObjetosFakeNFCom.getNFComInfoEmitente());
        objeto.setDestinatario(FabricaDeObjetosFakeNFCom.getNFComInfoDestinatario());
        objeto.setAssinante(FabricaDeObjetosFakeNFCom.getNFComInfoAssinante());
        objeto.setSubstituicao(FabricaDeObjetosFakeNFCom.getNFComInfoSubstituicao());
        objeto.setCofaturamento(FabricaDeObjetosFakeNFCom.getNFComInfoCofaturamento());
        objeto.setItens(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComInfoItem()));
        objeto.setPagamentoVinculado(FabricaDeObjetosFakeNFCom.getNFComInfoPagamentoVinculado());
        objeto.setTotal(FabricaDeObjetosFakeNFCom.getNFComInfoTotal());
        objeto.setFidelidade(FabricaDeObjetosFakeNFCom.getNFComInfoFidelidade());
        objeto.setFatura(FabricaDeObjetosFakeNFCom.getNFComInfoFatura());
        objeto.setFaturamentoCentralizado(FabricaDeObjetosFakeNFCom.getNFComInfoFaturamentoCentralizado());
        objeto.setAutorizacaoDownload(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComInfoAutorizacaoDownload()));
        objeto.setInformacoesAdicionais(FabricaDeObjetosFakeNFCom.getNFComInfoInformacoesAdicionais());
        objeto.setResponsavelTecnico(FabricaDeObjetosFakeNFCom.getNFComResponsavelTecnico());
        objeto.setVersao("1.00");
        objeto.setIdentificador("43260512345678000195620010000001231012345673");
        return objeto;
    }

    public static NFComInfoAutorizacaoDownload getNFComInfoAutorizacaoDownload() {
        final NFComInfoAutorizacaoDownload objeto = new NFComInfoAutorizacaoDownload();
        objeto.setCnpj("12345678000195");
        objeto.setCpf("12345678909");
        return objeto;
    }

    public static NFComInfoCofaturamento getNFComInfoCofaturamento() {
        final NFComInfoCofaturamento objeto = new NFComInfoCofaturamento();
        objeto.setChaveNFComLocal("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD");
        objeto.setNotaReferenciada(FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada());
        return objeto;
    }

    public static NFComInfoFaturaPIX getNFComInfoFaturaPIX() {
        final NFComInfoFaturaPIX objeto = new NFComInfoFaturaPIX();
        objeto.setUrlQRCode("ABCDEFGH");
        return objeto;
    }

    public static NFComInfoFaturamentoCentralizado getNFComInfoFaturamentoCentralizado() {
        final NFComInfoFaturamentoCentralizado objeto = new NFComInfoFaturamentoCentralizado();
        objeto.setCnpj("12345678000195");
        objeto.setCodigoUF(DFUnidadeFederativa.RS);
        return objeto;
    }

    public static NFComInfoFidelidade getNFComInfoFidelidade() {
        final NFComInfoFidelidade objeto = new NFComInfoFidelidade();
        objeto.setQuantidadeSaldoPontos("12345678");
        objeto.setDataReferenciaSaldoPontos(LocalDate.of(2026, 1, 15));
        objeto.setQuantidadePontosResgatados("12345678");
        objeto.setDataReferenciaResgatePontos(LocalDate.of(2026, 1, 15));
        return objeto;
    }

    public static NFComInfoInformacoesAdicionais getNFComInfoInformacoesAdicionais() {
        final NFComInfoInformacoesAdicionais objeto = new NFComInfoInformacoesAdicionais();
        objeto.setInformacoesAdicionaisFisco("ABCDEFGH");
        objeto.setInformacoesComplementares(Collections.singletonList("Informacao complementar"));
        return objeto;
    }

    public static NFComInfoItemImposto getNFComInfoItemImposto() {
        final NFComInfoItemImposto objeto = new NFComInfoItemImposto();
        objeto.setIcms00(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS00());
        objeto.setIcms20(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS20());
        objeto.setIcms40(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS40());
        objeto.setIcms51(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS51());
        objeto.setIcms90(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMS90());
        objeto.setIcmsSimplesNacional(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSSN());
        objeto.setIcmsPrevistoPagamentoAntecipado(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSPrevistoPagamentoAntecipado());
        objeto.setIcmsUFDestino(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoICMSUFDestino()));
        objeto.setIndicadorSemCST("A");
        objeto.setPis(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoPIS());
        objeto.setCofins(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoCOFINS());
        objeto.setFust(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUST());
        objeto.setFunttel(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoFUNTTEL());
        objeto.setRetencoesTributos(FabricaDeObjetosFakeNFCom.getNFComInfoItemImpostoRetencao());
        objeto.setIbsCbs(FabricaDeObjetosFakeNFCom.getNFComTributacaoIBSCBS());
        return objeto;
    }

    public static NFComInfoItemImpostoCOFINS getNFComInfoItemImpostoCOFINS() {
        final NFComInfoItemImpostoCOFINS objeto = new NFComInfoItemImpostoCOFINS();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaPISCOFINS.CST_01);
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaCOFINS(new BigDecimal("17.50"));
        objeto.setValorCOFINS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoFUNTTEL getNFComInfoItemImpostoFUNTTEL() {
        final NFComInfoItemImpostoFUNTTEL objeto = new NFComInfoItemImpostoFUNTTEL();
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaFUNTTEL(new BigDecimal("17.50"));
        objeto.setValorFUNTTEL(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoFUST getNFComInfoItemImpostoFUST() {
        final NFComInfoItemImpostoFUST objeto = new NFComInfoItemImpostoFUST();
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaFUST(new BigDecimal("17.50"));
        objeto.setValorFUST(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoICMS00 getNFComInfoItemImpostoICMS00() {
        final NFComInfoItemImpostoICMS00 objeto = new NFComInfoItemImpostoICMS00();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_00);
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaICMS(new BigDecimal("10.00"));
        objeto.setValorICMS(new BigDecimal("100.00"));
        objeto.setPercentualFundoCombatePobreza(new BigDecimal("17.50"));
        objeto.setValorFundoCombatePobreza(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoICMS20 getNFComInfoItemImpostoICMS20() {
        final NFComInfoItemImpostoICMS20 objeto = new NFComInfoItemImpostoICMS20();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_20);
        objeto.setPercentualReducaoBaseCalculo(new BigDecimal("10.00"));
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaICMS(new BigDecimal("10.00"));
        objeto.setValorICMS(new BigDecimal("100.00"));
        objeto.setValorICMSDesonerado(new BigDecimal("100.00"));
        objeto.setCodigoBeneficioFiscal("ABCDEFGH");
        objeto.setPercentualFundoCombatePobreza(new BigDecimal("17.50"));
        objeto.setValorFundoCombatePobreza(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoICMS40 getNFComInfoItemImpostoICMS40() {
        final NFComInfoItemImpostoICMS40 objeto = new NFComInfoItemImpostoICMS40();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_40);
        objeto.setValorICMSDesonerado(new BigDecimal("100.00"));
        objeto.setCodigoBeneficioFiscal("ABCDEFGH");
        return objeto;
    }

    public static NFComInfoItemImpostoICMS51 getNFComInfoItemImpostoICMS51() {
        final NFComInfoItemImpostoICMS51 objeto = new NFComInfoItemImpostoICMS51();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_51);
        objeto.setValorICMSDesonerado(new BigDecimal("100.00"));
        objeto.setCodigoBeneficioFiscal("ABCDEFGH");
        return objeto;
    }

    public static NFComInfoItemImpostoICMS90 getNFComInfoItemImpostoICMS90() {
        final NFComInfoItemImpostoICMS90 objeto = new NFComInfoItemImpostoICMS90();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_90);
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaICMS(new BigDecimal("10.00"));
        objeto.setValorICMS(new BigDecimal("100.00"));
        objeto.setValorICMSDesonerado(new BigDecimal("100.00"));
        objeto.setCodigoBeneficioFiscal("ABCDEFGH");
        objeto.setPercentualFundoCombatePobreza(new BigDecimal("17.50"));
        objeto.setValorFundoCombatePobreza(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado getNFComInfoItemImpostoICMSPrevistoPagamentoAntecipado() {
        final NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado objeto = new NFComInfoItemImpostoICMSPrevistoPagamentoAntecipado();
        objeto.setValorICMSPrevisto(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoICMSSN getNFComInfoItemImpostoICMSSN() {
        final NFComInfoItemImpostoICMSSN objeto = new NFComInfoItemImpostoICMSSN();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaICMS.CST_90);
        objeto.setIndicadorSimplesNacional("A");
        return objeto;
    }

    public static NFComInfoItemImpostoICMSUFDestino getNFComInfoItemImpostoICMSUFDestino() {
        final NFComInfoItemImpostoICMSUFDestino objeto = new NFComInfoItemImpostoICMSUFDestino();
        objeto.setValorBaseCalculoDestino(new BigDecimal("100.00"));
        objeto.setPercentualFundoCombatePobrezaDestino(new BigDecimal("10.00"));
        objeto.setAliquotaInternaDestino(new BigDecimal("10.00"));
        objeto.setValorFundoCombatePobrezaDestino(new BigDecimal("100.00"));
        objeto.setValorICMSDestino(new BigDecimal("100.00"));
        objeto.setValorICMSEmitente(new BigDecimal("100.00"));
        objeto.setCodigoBeneficioFiscalDestino("ABCDEFGH");
        objeto.setCodigoUFDestino(DFUnidadeFederativa.RS);
        return objeto;
    }

    public static NFComInfoItemImpostoPIS getNFComInfoItemImpostoPIS() {
        final NFComInfoItemImpostoPIS objeto = new NFComInfoItemImpostoPIS();
        objeto.setSituacaoTributaria(NFComSituacaoTributariaPISCOFINS.CST_01);
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaPIS(new BigDecimal("17.50"));
        objeto.setValorPIS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemImpostoRetencao getNFComInfoItemImpostoRetencao() {
        final NFComInfoItemImpostoRetencao objeto = new NFComInfoItemImpostoRetencao();
        objeto.setValorRetidoPIS(new BigDecimal("1.2345"));
        objeto.setValorRetidoCOFINS(new BigDecimal("1.2345"));
        objeto.setValorRetidoCSLL(new BigDecimal("1.2345"));
        objeto.setValorBaseCalculoIRRF(new BigDecimal("1.2345"));
        objeto.setValorRetidoIRRF(new BigDecimal("1.2345"));
        return objeto;
    }

    public static NFComInfoItemPagamentoAntecipado getNFComInfoItemPagamentoAntecipado() {
        final NFComInfoItemPagamentoAntecipado objeto = new NFComInfoItemPagamentoAntecipado();
        objeto.setChaveDFePagamentoAntecipado("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD");
        objeto.setNumeroItemPagamentoAntecipado("ABC");
        return objeto;
    }

    public static NFComInfoItemProcesso getNFComInfoItemProcesso() {
        final NFComInfoItemProcesso objeto = new NFComInfoItemProcesso();
        objeto.setTipoProcesso(NFComTipoProcesso.SEFAZ);
        objeto.setNumeroProcesso("ABCDEFGH");
        return objeto;
    }

    public static NFComInfoItemProcessoReferenciado getNFComInfoItemProcessoReferenciado() {
        final NFComInfoItemProcessoReferenciado objeto = new NFComInfoItemProcessoReferenciado();
        objeto.setValorItem(new BigDecimal("1.2345"));
        objeto.setQuantidadeFaturada(new BigDecimal("1.2345"));
        objeto.setValorProduto(new BigDecimal("1.2345"));
        objeto.setValorDesconto(new BigDecimal("100.00"));
        objeto.setValorOutros(new BigDecimal("100.00"));
        objeto.setIndicadorDevolucao("A");
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setAliquotaICMS(new BigDecimal("10.00"));
        objeto.setValorICMS(new BigDecimal("100.00"));
        objeto.setValorPIS(new BigDecimal("100.00"));
        objeto.setValorCOFINS(new BigDecimal("100.00"));
        objeto.setValorFundoCombatePobreza(new BigDecimal("100.00"));
        objeto.setIbsCbs(FabricaDeObjetosFakeNFCom.getNFComInfoItemProcessoReferenciadoIBSCBS());
        objeto.setProcessos(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComInfoItemProcesso()));
        return objeto;
    }

    public static NFComInfoItemProcessoReferenciadoIBSCBS getNFComInfoItemProcessoReferenciadoIBSCBS() {
        final NFComInfoItemProcessoReferenciadoIBSCBS objeto = new NFComInfoItemProcessoReferenciadoIBSCBS();
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setValorIBSUF(new BigDecimal("100.00"));
        objeto.setValorIBSMunicipio(new BigDecimal("100.00"));
        objeto.setValorCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoItemProduto getNFComInfoItemProduto() {
        final NFComInfoItemProduto objeto = new NFComInfoItemProduto();
        objeto.setCodigo("ABCDEFGH");
        objeto.setDescricao("ABCDEFGH");
        objeto.setCodigoClassificacao("1234567");
        objeto.setCfop("1234");
        objeto.setCnpjLongaDistancia("12345678000195");
        objeto.setUnidadeMedida(NFComUnidadeMedida.MINUTO);
        objeto.setQuantidadeFaturada(new BigDecimal("1.2345"));
        objeto.setValorItem(new BigDecimal("1.2345"));
        objeto.setValorDesconto(new BigDecimal("100.00"));
        objeto.setValorOutros(new BigDecimal("100.00"));
        objeto.setValorProduto(new BigDecimal("1.2345"));
        objeto.setValorItemLiquido(new BigDecimal("1.2345"));
        objeto.setValorProdutoLiquido(new BigDecimal("1.2345"));
        objeto.setDataExpiracao(LocalDate.of(2026, 1, 15));
        objeto.setIndicadorDevolucao("A");
        objeto.setCnpjCobrancaTerceiro("12345678000195");
        objeto.setPagamentoAntecipado(FabricaDeObjetosFakeNFCom.getNFComInfoItemPagamentoAntecipado());
        return objeto;
    }

    public static NFComInfoItemRessarcimento getNFComInfoItemRessarcimento() {
        final NFComInfoItemRessarcimento objeto = new NFComInfoItemRessarcimento();
        objeto.setTipoRessarcimento(NFComTipoRessarcimento.COBRANCA_INDEVIDA);
        objeto.setDataReferencia(LocalDate.of(2026, 1, 15));
        objeto.setNumeroProcesso("ABCDEFGH");
        objeto.setNumeroProtocoloReclamacao("ABCDEFGH");
        objeto.setObservacao("ABCDEFGHIJABCDE");
        return objeto;
    }

    public static NFComInfoNotaReferenciada getNFComInfoNotaReferenciada() {
        final NFComInfoNotaReferenciada objeto = new NFComInfoNotaReferenciada();
        objeto.setCnpj("12345678000195");
        objeto.setModelo(NFComModeloNotaReferenciada.NOTA_FISCAL_SERVICO_COMUNICACAO);
        objeto.setSerie("ABC");
        objeto.setNumero("12345678");
        objeto.setCompetenciaEmissao("123456");
        objeto.setHashConvenio115("aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==");
        return objeto;
    }

    public static NFComInfoPagamentoVinculado getNFComInfoPagamentoVinculado() {
        final NFComInfoPagamentoVinculado objeto = new NFComInfoPagamentoVinculado();
        objeto.setPagamentos(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComPagamento()));
        return objeto;
    }

    public static NFComInfoSubstituicao getNFComInfoSubstituicao() {
        final NFComInfoSubstituicao objeto = new NFComInfoSubstituicao();
        objeto.setChaveNFCom("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCD");
        objeto.setNotaReferenciada(FabricaDeObjetosFakeNFCom.getNFComInfoNotaReferenciada());
        objeto.setMotivoSubstituicao(NFComMotivoSubstituicao.ERRO_DE_PRECO);
        return objeto;
    }

    public static NFComInfoSuplementar getNFComInfoSuplementar() {
        final NFComInfoSuplementar objeto = new NFComInfoSuplementar();
        objeto.setQrCode("ABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJABCDEFGHIJ");
        return objeto;
    }

    public static NFComInfoTotalICMS getNFComInfoTotalICMS() {
        final NFComInfoTotalICMS objeto = new NFComInfoTotalICMS();
        objeto.setValorTotalBaseCalculo(new BigDecimal("100.00"));
        objeto.setValorTotalICMS(new BigDecimal("100.00"));
        objeto.setValorTotalICMSDesonerado(new BigDecimal("100.00"));
        objeto.setValorTotalFundoCombatePobreza(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComInfoTotalRetencao getNFComInfoTotalRetencao() {
        final NFComInfoTotalRetencao objeto = new NFComInfoTotalRetencao();
        objeto.setValorRetidoPIS(new BigDecimal("100.00"));
        objeto.setValorRetidoCOFINS(new BigDecimal("100.00"));
        objeto.setValorRetidoCSLL(new BigDecimal("100.00"));
        objeto.setValorRetidoIRRF(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComPagamento getNFComPagamento() {
        final NFComPagamento objeto = new NFComPagamento();
        objeto.setTipoMeioPagamento("12");
        objeto.setCnpjRecebedor("12345678000195");
        objeto.setCnpjBasePSP("ABCDEFGH");
        objeto.setNumeroPagamento("12");
        objeto.setIdentificadorTransacao("ABCDEFGH");
        return objeto;
    }

    public static NFComReducaoAliquota getNFComReducaoAliquota() {
        final NFComReducaoAliquota objeto = new NFComReducaoAliquota();
        objeto.setPercentualReducaoAliquota(new BigDecimal("17.50"));
        objeto.setAliquotaEfetiva(new BigDecimal("17.50"));
        return objeto;
    }

    public static NFComResponsavelTecnico getNFComResponsavelTecnico() {
        final NFComResponsavelTecnico objeto = new NFComResponsavelTecnico();
        objeto.setCnpj("12345678000195");
        objeto.setContatoNome("ABCDEFGH");
        objeto.setEmail("fiscal@empresa.com.br");
        objeto.setTelefone("5132101000");
        objeto.setIdentificadorCSRT("123");
        objeto.setHashCSRT("aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==");
        return objeto;
    }

    public static NFComTotalCBS getNFComTotalCBS() {
        final NFComTotalCBS objeto = new NFComTotalCBS();
        objeto.setValorDiferimento(new BigDecimal("100.00"));
        objeto.setValorDevolucaoTributo(new BigDecimal("100.00"));
        objeto.setValorCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTotalEstornoCredito getNFComTotalEstornoCredito() {
        final NFComTotalEstornoCredito objeto = new NFComTotalEstornoCredito();
        objeto.setValorIBSEstornado(new BigDecimal("100.00"));
        objeto.setValorCBSEstornado(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTotalIBS getNFComTotalIBS() {
        final NFComTotalIBS objeto = new NFComTotalIBS();
        objeto.setIbsUF(FabricaDeObjetosFakeNFCom.getNFComTotalIBSUF());
        objeto.setIbsMunicipio(FabricaDeObjetosFakeNFCom.getNFComTotalIBSMunicipio());
        objeto.setValorIBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTotalIBSCBS getNFComTotalIBSCBS() {
        final NFComTotalIBSCBS objeto = new NFComTotalIBSCBS();
        objeto.setValorBaseCalculo(new BigDecimal("100.00"));
        objeto.setIbs(FabricaDeObjetosFakeNFCom.getNFComTotalIBS());
        objeto.setCbs(FabricaDeObjetosFakeNFCom.getNFComTotalCBS());
        objeto.setSimplesNacional(FabricaDeObjetosFakeNFCom.getNFComTotalSimplesNacional());
        objeto.setEstornoCredito(FabricaDeObjetosFakeNFCom.getNFComTotalEstornoCredito());
        return objeto;
    }

    public static NFComTotalIBSMunicipio getNFComTotalIBSMunicipio() {
        final NFComTotalIBSMunicipio objeto = new NFComTotalIBSMunicipio();
        objeto.setValorDiferimento(new BigDecimal("100.00"));
        objeto.setValorDevolucaoTributo(new BigDecimal("100.00"));
        objeto.setValorIBSMunicipio(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTotalIBSUF getNFComTotalIBSUF() {
        final NFComTotalIBSUF objeto = new NFComTotalIBSUF();
        objeto.setValorDiferimento(new BigDecimal("100.00"));
        objeto.setValorDevolucaoTributo(new BigDecimal("100.00"));
        objeto.setValorIBSUF(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTotalSimplesNacional getNFComTotalSimplesNacional() {
        final NFComTotalSimplesNacional objeto = new NFComTotalSimplesNacional();
        objeto.setValorIBS(new BigDecimal("100.00"));
        objeto.setValorCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTributacaoCompraGovernamental getNFComTributacaoCompraGovernamental() {
        final NFComTributacaoCompraGovernamental objeto = new NFComTributacaoCompraGovernamental();
        objeto.setAliquotaIBSUF(new BigDecimal("17.50"));
        objeto.setValorTributoIBSUF(new BigDecimal("100.00"));
        objeto.setAliquotaIBSMunicipio(new BigDecimal("17.50"));
        objeto.setValorTributoIBSMunicipio(new BigDecimal("100.00"));
        objeto.setAliquotaCBS(new BigDecimal("17.50"));
        objeto.setValorTributoCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTributacaoIBSCBS getNFComTributacaoIBSCBS() {
        final NFComTributacaoIBSCBS objeto = new NFComTributacaoIBSCBS();
        objeto.setSituacaoTributaria(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        objeto.setClassificacaoTributaria("123456");
        objeto.setIndicadorDoacao("A");
        objeto.setIbsCbs(FabricaDeObjetosFakeNFCom.getNFComIBSCBS());
        objeto.setSimplesNacional(FabricaDeObjetosFakeNFCom.getNFComTributacaoSimplesNacional());
        objeto.setEstornoCredito(FabricaDeObjetosFakeNFCom.getNFComEstornoCredito());
        return objeto;
    }

    public static NFComTributacaoRegular getNFComTributacaoRegular() {
        final NFComTributacaoRegular objeto = new NFComTributacaoRegular();
        objeto.setSituacaoTributariaRegular(NFNotaInfoImpostoTributacaoIBSCBS.CST_000);
        objeto.setClassificacaoTributariaRegular("123456");
        objeto.setAliquotaEfetivaRegularIBSUF(new BigDecimal("17.50"));
        objeto.setValorTributoRegularIBSUF(new BigDecimal("100.00"));
        objeto.setAliquotaEfetivaRegularIBSMunicipio(new BigDecimal("17.50"));
        objeto.setValorTributoRegularIBSMunicipio(new BigDecimal("100.00"));
        objeto.setAliquotaEfetivaRegularCBS(new BigDecimal("17.50"));
        objeto.setValorTributoRegularCBS(new BigDecimal("100.00"));
        return objeto;
    }

    public static NFComTributacaoSimplesNacional getNFComTributacaoSimplesNacional() {
        final NFComTributacaoSimplesNacional objeto = new NFComTributacaoSimplesNacional();
        objeto.setIbs(FabricaDeObjetosFakeNFCom.getNFComIBSSimplesNacional());
        objeto.setCbs(FabricaDeObjetosFakeNFCom.getNFComCBSSimplesNacional());
        return objeto;
    }

    // ---- mensagens dos webservices (status, consulta, envio e eventos) ----

    public static final String CHAVE_ACESSO = "42260512345678000195620010000001231000000016";

    private static ZonedDateTime getDataHora() {
        return ZonedDateTime.of(2026, 5, 10, 10, 30, 5, 0, ZoneId.of("America/Sao_Paulo"));
    }

    public static NFComConsStatServ getNFComConsStatServ() {
        final NFComConsStatServ objeto = new NFComConsStatServ();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setServico("STATUS");
        return objeto;
    }

    public static NFComConsStatServRet getNFComConsStatServRet() {
        final NFComConsStatServRet objeto = new NFComConsStatServRet();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setVersaoAplicacao("RS20260510103000");
        objeto.setStatus("107");
        objeto.setMotivo("Servico em Operacao");
        objeto.setCodigoUF(DFUnidadeFederativa.SC);
        objeto.setDataRecebimento(FabricaDeObjetosFakeNFCom.getDataHora());
        objeto.setTempoMedio("1");
        objeto.setDataRetorno(FabricaDeObjetosFakeNFCom.getDataHora());
        objeto.setObservacao("Observacao");
        return objeto;
    }

    public static NFComNotaConsulta getNFComNotaConsulta() {
        final NFComNotaConsulta objeto = new NFComNotaConsulta();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setServico("CONSULTAR");
        objeto.setChave(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        return objeto;
    }

    public static NFComProtocoloInfo getNFComProtocoloInfo() {
        final NFComProtocoloInfo protocoloInfo = new NFComProtocoloInfo();
        protocoloInfo.setAmbiente(DFAmbiente.HOMOLOGACAO);
        protocoloInfo.setVersaoAplicacao("RS20260510103000");
        protocoloInfo.setChave(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        protocoloInfo.setDataRecebimento(FabricaDeObjetosFakeNFCom.getDataHora());
        protocoloInfo.setNumeroProtocolo("3432600000012345");
        protocoloInfo.setValidador("aWV4ZW1wbG9kZWhhc2gxMjM0NTY3OA==");
        protocoloInfo.setStatus("100");
        protocoloInfo.setMotivo("Autorizado o uso da NFCom");
        return protocoloInfo;
    }

    public static NFComProtocolo getNFComProtocolo() {
        final NFComProtocolo objeto = new NFComProtocolo();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setProtocoloInfo(FabricaDeObjetosFakeNFCom.getNFComProtocoloInfo());
        return objeto;
    }

    public static NFComProtocoloInfoFisco getNFComProtocoloInfoFisco() {
        final NFComProtocoloInfoFisco objeto = new NFComProtocoloInfoFisco();
        objeto.setCodigoMensagem("200");
        objeto.setMensagem("Mensagem do fisco para o emissor");
        return objeto;
    }

    public static NFComNotaConsultaRetorno getNFComNotaConsultaRetorno() {
        final NFComNotaConsultaRetorno objeto = new NFComNotaConsultaRetorno();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setVersaoAplicacao("RS20260510103000");
        objeto.setStatus("100");
        objeto.setMotivo("Autorizado o uso da NFCom");
        objeto.setCodigoUF(DFUnidadeFederativa.SC);
        objeto.setProtocolo(FabricaDeObjetosFakeNFCom.getNFComProtocolo());
        objeto.setProtocoloEvento(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComProtocoloEvento()));
        return objeto;
    }

    public static NFComProtocoloEvento getNFComProtocoloEvento() {
        final NFComProtocoloEvento objeto = new NFComProtocoloEvento();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setIpTransmissor("200.198.1.1");
        objeto.setPortaConexao("443");
        objeto.setDataHoraConexao(FabricaDeObjetosFakeNFCom.getDataHora());
        objeto.setEvento(FabricaDeObjetosFakeNFCom.getNFComEvento());
        objeto.setEventoRetorno(FabricaDeObjetosFakeNFCom.getNFComEventoRetorno());
        return objeto;
    }

    public static NFComEnvioRetorno getNFComEnvioRetorno() {
        final NFComEnvioRetorno objeto = new NFComEnvioRetorno();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setCodigoUF(DFUnidadeFederativa.SC);
        objeto.setVersaoAplicacao("RS20260510103000");
        objeto.setStatus("100");
        objeto.setMotivo("Autorizado o uso da NFCom");
        objeto.setProtocolo(FabricaDeObjetosFakeNFCom.getNFComProtocolo());
        return objeto;
    }

    public static NFComEnviaEventoCancelamento getNFComEnviaEventoCancelamento() {
        final NFComEnviaEventoCancelamento objeto = new NFComEnviaEventoCancelamento();
        objeto.setDescricaoEvento("Cancelamento");
        objeto.setProtocoloAutorizacao("3432600000012345");
        objeto.setJustificativa("Erro na emissao da fatura");
        return objeto;
    }

    public static NFComDetalhamentoEvento getNFComDetalhamentoEvento() {
        final NFComDetalhamentoEvento objeto = new NFComDetalhamentoEvento();
        objeto.setVersaoEvento(NFComConfig.VERSAO);
        objeto.setEvento(FabricaDeObjetosFakeNFCom.getNFComEnviaEventoCancelamento());
        return objeto;
    }

    public static NFComInfoEvento getNFComInfoEvento() {
        final NFComInfoEvento objeto = new NFComInfoEvento();
        objeto.setIdentificador("ID110111" + FabricaDeObjetosFakeNFCom.CHAVE_ACESSO + "001");
        objeto.setOrgao(DFUnidadeFederativa.SC);
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setCnpj("12345678000195");
        objeto.setChave(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        objeto.setDataHoraEvento(FabricaDeObjetosFakeNFCom.getDataHora());
        objeto.setCodigoEvento("110111");
        objeto.setNumeroSequencialEvento(1);
        objeto.setDetalheEvento(FabricaDeObjetosFakeNFCom.getNFComDetalhamentoEvento());
        return objeto;
    }

    public static NFComEvento getNFComEvento() {
        final NFComEvento objeto = new NFComEvento();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setInfoEvento(FabricaDeObjetosFakeNFCom.getNFComInfoEvento());
        return objeto;
    }

    public static NFComInfoEventoRetorno getNFComInfoEventoRetorno() {
        final NFComInfoEventoRetorno objeto = new NFComInfoEventoRetorno();
        objeto.setIdentificador("ID3432600000012346");
        objeto.setAmbiente(DFAmbiente.HOMOLOGACAO);
        objeto.setVersaoAplicacao("RS20260510103000");
        objeto.setOrgao(DFUnidadeFederativa.SC);
        objeto.setStatus("135");
        objeto.setMotivo("Evento registrado e vinculado a NFCom");
        objeto.setChave(FabricaDeObjetosFakeNFCom.CHAVE_ACESSO);
        objeto.setCodigoEvento("110111");
        objeto.setDescricaoEvento("Cancelamento");
        objeto.setNumeroSequencialEvento(1);
        objeto.setDataHoraRegistro(FabricaDeObjetosFakeNFCom.getDataHora());
        objeto.setNumeroProtocolo("3432600000012346");
        return objeto;
    }

    public static NFComEventoRetorno getNFComEventoRetorno() {
        final NFComEventoRetorno objeto = new NFComEventoRetorno();
        objeto.setVersao(NFComConfig.VERSAO);
        objeto.setInfoEventoRetorno(FabricaDeObjetosFakeNFCom.getNFComInfoEventoRetorno());
        return objeto;
    }

    public static NFComEnviaEventoVinculacaoPagamento getNFComEnviaEventoVinculacaoPagamento() {
        final NFComEnviaEventoVinculacaoPagamento objeto = new NFComEnviaEventoVinculacaoPagamento();
        objeto.setDescricaoEvento("Vincula\u00E7\u00E3o do Pagamento");
        objeto.setProtocoloAutorizacao("3432600000012345");
        objeto.setPagamento(FabricaDeObjetosFakeNFCom.getNFComPagamento());
        return objeto;
    }

    public static NFComEnviaEventoCancelamentoVinculacaoPagamento getNFComEnviaEventoCancelamentoVinculacaoPagamento() {
        final NFComEnviaEventoCancelamentoVinculacaoPagamento objeto = new NFComEnviaEventoCancelamentoVinculacaoPagamento();
        objeto.setDescricaoEvento("Cancelamento da vincula\u00E7\u00E3o do pagamento");
        objeto.setProtocoloAutorizacao("3432600000012345");
        objeto.setProtocoloVinculacaoPagamento("3432600000012347");
        return objeto;
    }

    public static NFComTributacaoItemSimplesNacional getNFComTributacaoItemSimplesNacional() {
        final NFComTributacaoItemSimplesNacional objeto = new NFComTributacaoItemSimplesNacional();
        objeto.setNumeroItem("1");
        objeto.setValorReceitaBruta(new BigDecimal("1000.00"));
        objeto.setTipoReceitaBruta(NFComTipoReceitaBrutaSimplesNacional.RECEITA_BRUTA_INTERNA);
        objeto.setAliquotaIBS(new BigDecimal("0.10"));
        objeto.setValorIBS(new BigDecimal("1.00"));
        objeto.setAliquotaCBS(new BigDecimal("0.90"));
        objeto.setValorCBS(new BigDecimal("9.00"));
        objeto.setValorIBSPendenteSuspenso(new BigDecimal("0.50"));
        objeto.setValorCBSPendenteSuspenso(new BigDecimal("4.50"));
        return objeto;
    }

    public static NFComTotalTributacaoSimplesNacional getNFComTotalTributacaoSimplesNacional() {
        final NFComTotalTributacaoSimplesNacional objeto = new NFComTotalTributacaoSimplesNacional();
        objeto.setValorTotalReceitaBruta(new BigDecimal("1000.00"));
        objeto.setValorTotalIBS(new BigDecimal("1.00"));
        objeto.setValorTotalIBSPendenteSuspenso(new BigDecimal("0.50"));
        objeto.setValorTotalCBS(new BigDecimal("9.00"));
        objeto.setValorTotalCBSPendenteSuspenso(new BigDecimal("4.50"));
        return objeto;
    }

    public static NFComEventoTributacaoSimplesNacional getNFComEventoTributacaoSimplesNacional() {
        final NFComEventoTributacaoSimplesNacional objeto = new NFComEventoTributacaoSimplesNacional();
        objeto.setDescricaoEvento("Tributa\u00E7\u00E3o do Simples Nacional");
        objeto.setProtocoloAutorizacao("3432600000012345");
        objeto.setTributacaoItens(Collections.singletonList(FabricaDeObjetosFakeNFCom.getNFComTributacaoItemSimplesNacional()));
        objeto.setTotal(FabricaDeObjetosFakeNFCom.getNFComTotalTributacaoSimplesNacional());
        return objeto;
    }

    public static NFComEventoCancelamentoTributacaoSimplesNacional getNFComEventoCancelamentoTributacaoSimplesNacional() {
        final NFComEventoCancelamentoTributacaoSimplesNacional objeto = new NFComEventoCancelamentoTributacaoSimplesNacional();
        objeto.setDescricaoEvento("Cancelamento da Tributa\u00E7\u00E3o do Simples Nacional");
        objeto.setProtocoloAutorizacao("3432600000012345");
        objeto.setProtocoloEventoTributacao("3432600000012348");
        return objeto;
    }
}
