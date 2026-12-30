Nota Fiscal Eletrônica
===
Biblioteca Java para gerar, assinar, validar e transmitir documentos fiscais eletrônicos para os webservices da SEFAZ: **NF-e**, **NFC-e**, **CT-e**, **MDF-e** e **NFCom**.

[![Java CI](https://github.com/wmixvideo/nfe/actions/workflows/maven.yml/badge.svg)](https://github.com/wmixvideo/nfe/actions/workflows/maven.yml)
[![Coverage Status](https://coveralls.io/repos/github/wmixvideo/nfe/badge.svg?branch=master)](https://coveralls.io/github/wmixvideo/nfe?branch=master)
[![Maven Central](https://img.shields.io/maven-central/v/com.github.wmixvideo/nfe)](https://central.sonatype.com/artifact/com.github.wmixvideo/nfe)
[![Apache 2.0 License](https://img.shields.io/badge/license-apache%202.0-green.svg)](https://github.com/wmixvideo/nfe/blob/master/LICENSE)

Este é um projeto colaborativo: sinta-se à vontade para usar e contribuir. Temos um [grupo de WhatsApp](https://chat.whatsapp.com/LFmqpkoiIYc6Zy3d4TnZGU) para discussões sobre o desenvolvimento da biblioteca.

## Antes de usar
A biblioteca cuida da parte técnica (montar o XML, assinar, validar contra os schemas e conversar com a SEFAZ), mas **não decide o conteúdo fiscal** do documento: CFOP, CST, alíquotas e afins dependem da operação e da legislação. Na dúvida, consulte um contador.

A documentação oficial é a melhor fonte de informação:
- NF-e e NFC-e: [Portal Nacional da NF-e](https://www.nfe.fazenda.gov.br/portal/principal.aspx)
- CT-e: [Portal Nacional do CT-e](https://www.cte.fazenda.gov.br/portal/)
- MDF-e: [Portal do MDF-e](https://dfe-portal.svrs.rs.gov.br/Mdfe)
- NFCom: [Portal da NFCom](https://dfe-portal.svrs.rs.gov.br/NFCom)

Veja também as [dúvidas comuns de quem está começando](docs/mais_info.md).

## Requisitos
- Java 11 ou superior
- Certificado digital A1 (arquivo `.pfx`/`.p12`) ou A3 do emitente, inclusive para o ambiente de homologação

## Instalação
Adicione a dependência ao seu `pom.xml`, trocando `VERSAO` pela [última versão publicada](https://central.sonatype.com/artifact/com.github.wmixvideo/nfe):

```xml
<dependency>
    <groupId>com.github.wmixvideo</groupId>
    <artifactId>nfe</artifactId>
    <version>VERSAO</version>
</dependency>
```

As mudanças de cada versão estão nas [releases do GitHub](https://github.com/wmixvideo/nfe/releases).

Para usar a versão em desenvolvimento, compile a partir do código-fonte:

```bash
git clone https://github.com/wmixvideo/nfe.git
cd nfe
mvn clean install
```

## Como funciona
O uso segue sempre o mesmo caminho:

1. **Configuração:** você estende `NFeConfig` (ou `CTeConfig`, `MDFeConfig`, `NFComConfig`) informando UF, ambiente, certificado e cadeia de certificados.
2. **Documento:** você monta o documento com as classes Java da biblioteca, que espelham o XML oficial (`NFNota`, `CTeNota`, `MDFe`, `NFCom`...).
3. **Envio:** o `WSFacade` assina, valida contra o XSD e transmite para a SEFAZ, devolvendo a resposta já convertida em objetos Java.

Cada documento tem o seu `WSFacade`, no pacote da versão vigente:

| Documento | Configuração | Facade |
|---|---|---|
| NF-e / NFC-e | `com.fincatto.documentofiscal.nfe.NFeConfig` | `com.fincatto.documentofiscal.nfe400.webservices.WSFacade` |
| CT-e | `com.fincatto.documentofiscal.cte.CTeConfig` | `com.fincatto.documentofiscal.cte400.webservices.WSFacade` |
| MDF-e | `com.fincatto.documentofiscal.mdfe3.MDFeConfig` | `com.fincatto.documentofiscal.mdfe3.webservices.WSFacade` |
| NFCom | `com.fincatto.documentofiscal.nfcom100.NFComConfig` | `com.fincatto.documentofiscal.nfcom100.webservices.WSFacade` |

## Configuração
Crie uma classe que estenda `NFeConfig`. Os métodos obrigatórios são os da UF, do certificado e da cadeia de certificados; os demais têm valores padrão que você pode sobrescrever.

> **Atenção:** o ambiente padrão é **homologação**. Para emitir notas com valor fiscal, sobrescreva `getAmbiente()` e retorne `DFAmbiente.PRODUCAO`.

```java
public class MinhaConfig extends NFeConfig {

    private KeyStore keyStoreCertificado;
    private KeyStore keyStoreCadeia;

    @Override
    public DFUnidadeFederativa getCUF() {
        return DFUnidadeFederativa.SC;
    }

    @Override
    public DFAmbiente getAmbiente() {
        return DFAmbiente.HOMOLOGACAO;
    }

    @Override
    public String getCertificadoSenha() {
        return "senha_do_certificado";
    }

    @Override
    public String getCadeiaCertificadosSenha() {
        return "senha_da_cadeia";
    }

    @Override
    public KeyStore getCertificadoKeyStore() throws KeyStoreException {
        if (this.keyStoreCertificado == null) {
            this.keyStoreCertificado = this.carrega("PKCS12", "/caminho/certificado.pfx", this.getCertificadoSenha());
        }
        return this.keyStoreCertificado;
    }

    @Override
    public KeyStore getCadeiaCertificadosKeyStore() throws KeyStoreException {
        if (this.keyStoreCadeia == null) {
            this.keyStoreCadeia = this.carrega("JKS", "/caminho/cadeia.jks", this.getCadeiaCertificadosSenha());
        }
        return this.keyStoreCadeia;
    }

    private KeyStore carrega(final String tipo, final String arquivo, final String senha) throws KeyStoreException {
        final KeyStore keyStore = KeyStore.getInstance(tipo);
        try (InputStream stream = new FileInputStream(arquivo)) {
            keyStore.load(stream, senha.toCharArray());
            return keyStore;
        } catch (CertificateException | NoSuchAlgorithmException | IOException e) {
            throw new KeyStoreException("Não foi possível carregar o KeyStore " + arquivo, e);
        }
    }
}
```

Outros métodos que você pode sobrescrever:

| Método | Para que serve | Padrão |
|---|---|---|
| `getAmbiente()` | Homologação ou produção | `HOMOLOGACAO` |
| `getTipoEmissao()` | Emissão normal ou contingência (não existe na NFCom, que usa o `tpEmis` da nota) | `EMISSAO_NORMAL` |
| `getCertificadoAlias()` | Alias do certificado dentro do KeyStore | primeiro alias encontrado |
| `getCodigoSegurancaContribuinte()` e `getCodigoSegurancaContribuinteID()` | CSC e seu ID, obrigatórios para NFC-e | `null` |
| `getTimeZone()` | Fuso horário usado nas datas | fuso horário da JVM |
| `getTimeoutRequisicaoEmMillis()` e `getSoTimeoutEmMillis()` | Tempo limite das chamadas à SEFAZ | ver `DFConfig` |

### Cadeia de certificados da SEFAZ
Além do certificado do emitente, a comunicação usa a cadeia de certificados dos servidores da SEFAZ. A biblioteca baixa essa cadeia e gera o arquivo JKS para você:

```java
byte[] producao = DFCadeiaCertificados.geraCadeiaCertificados(DFAmbiente.PRODUCAO, "senha_da_cadeia");
Files.write(Paths.get("/caminho/cadeia-producao.jks"), producao);

byte[] homologacao = DFCadeiaCertificados.geraCadeiaCertificados(DFAmbiente.HOMOLOGACAO, "senha_da_cadeia");
Files.write(Paths.get("/caminho/cadeia-homologacao.jks"), homologacao);
```

O arquivo segue o tipo padrão de `KeyStore` do JDK (PKCS12 a partir do Java 9, JKS no Java 8); a extensão `.jks` é só o nome. Ele pode ser carregado como `"JKS"`, como no exemplo da configuração, ou como `"PKCS12"`, porque o JDK mantém a compatibilidade entre os dois formatos (`keystore.type.compat=true`, o padrão).

As SEFAZ trocam seus certificados de tempos em tempos. Se aparecerem erros de SSL/handshake, gere a cadeia novamente. Lembre-se também de que o certificado A1 do emitente costuma valer apenas um ano.

### Certificado instalado no Windows (A1 ou A3)
Para usar um certificado do repositório do Windows, carregue o KeyStore `Windows-MY` e informe qual certificado usar pelo alias:

```java
@Override
public KeyStore getCertificadoKeyStore() throws KeyStoreException {
    try {
        final KeyStore keyStore = KeyStore.getInstance("Windows-MY", "SunMSCAPI");
        keyStore.load(null, null);
        return keyStore;
    } catch (Exception e) {
        throw new KeyStoreException("Não foi possível acessar os certificados do Windows", e);
    }
}

@Override
public String getCertificadoAlias() {
    return "alias do certificado escolhido";
}
```

Para listar os certificados instalados e deixar o usuário escolher, use `keyStore.aliases()`.

## NF-e e NFC-e
Nos exemplos abaixo, `config` é uma instância da sua implementação de `NFeConfig`.

O `WSFacade` mantém um pool de conexões HTTP com a SEFAZ. Crie uma instância, reaproveite-a enquanto precisar e feche-a no fim (ele implementa `Closeable`, então funciona com *try-with-resources*):

```java
try (WSFacade facade = new WSFacade(config)) {
    // chamadas à SEFAZ
}
```

### Consultar o status do serviço
```java
NFStatusServicoConsultaRetorno retorno = facade.consultaStatus(DFUnidadeFederativa.SC, DFModelo.NFE);
System.out.println(retorno.getStatus() + " - " + retorno.getMotivo());
```

Se o serviço estiver no ar, o resultado será:
```
107 - Servico em operacao
```

### Montar a nota
A nota é uma árvore de objetos que espelha o XML (`NFNota` → `NFNotaInfo` → identificação, emitente, destinatário, itens, total, transporte e pagamento). O exemplo abaixo monta o mínimo para uma NF-e de **Simples Nacional** com um item, em **homologação**. Ele gera um XML que passa na validação contra o XSD, mas os valores são só ilustrativos: CFOP, NCM, CSOSN, PIS/COFINS e os demais campos fiscais dependem da sua operação.

Os tipos estão em `com.fincatto.documentofiscal` (`DFAmbiente`, `DFModelo`, `DFUnidadeFederativa`), `com.fincatto.documentofiscal.nfe` (`NFTipoEmissao`) e `com.fincatto.documentofiscal.nfe400.classes` (enums e `nota`, `lote.envio`).

```java
NFEndereco endereco = new NFEndereco();
endereco.setLogradouro("Rua Exemplo");
endereco.setNumero("100");
endereco.setBairro("Centro");
endereco.setCodigoMunicipio("4205407");
endereco.setDescricaoMunicipio("Florianopolis");
endereco.setUf(DFUnidadeFederativa.SC);
endereco.setCep("88010000");

NFNotaInfoEmitente emitente = new NFNotaInfoEmitente();
emitente.setCnpj("12345678000195");
emitente.setRazaoSocial("Empresa Exemplo Ltda");
emitente.setEndereco(endereco);
emitente.setInscricaoEstadual("123456789");
emitente.setRegimeTributario(NFRegimeTributario.SIMPLES_NACIONAL);

NFNotaInfoDestinatario destinatario = new NFNotaInfoDestinatario();
destinatario.setCpf("12345678909");
destinatario.setRazaoSocial("NF-E EMITIDA EM AMBIENTE DE HOMOLOGACAO - SEM VALOR FISCAL");
destinatario.setEndereco(endereco);
destinatario.setIndicadorIEDestinatario(NFIndicadorIEDestinatario.NAO_CONTRIBUINTE);

// Produto
NFNotaInfoItemProduto produto = new NFNotaInfoItemProduto();
produto.setCodigo("001");
produto.setCodigoDeBarrasGtin("SEM GTIN");
produto.setCodigoDeBarrasGtinTributavel("SEM GTIN");
produto.setDescricao("Produto de exemplo");
produto.setNcm("04061010");
produto.setCfop("5102");
produto.setUnidadeComercial("UN");
produto.setQuantidadeComercial(new BigDecimal("2"));
produto.setValorUnitario(new BigDecimal("50.00"));
produto.setValorTotalBruto(new BigDecimal("100.00"));
produto.setUnidadeTributavel("UN");
produto.setQuantidadeTributavel(new BigDecimal("2"));
produto.setValorUnitarioTributavel(new BigDecimal("50.00"));
produto.setCompoeValorNota(NFProdutoCompoeValorNota.SIM);

// Impostos do item: ICMS (CSOSN 102), PIS e COFINS não tributados (CST 07)
NFNotaInfoItemImpostoICMSSN102 icmsSn = new NFNotaInfoItemImpostoICMSSN102();
icmsSn.setOrigem(NFOrigem.NACIONAL);
icmsSn.setSituacaoOperacaoSN(NFNotaSituacaoOperacionalSimplesNacional.CSOSN_102);
NFNotaInfoItemImpostoICMS icms = new NFNotaInfoItemImpostoICMS();
icms.setIcmssn102(icmsSn);

NFNotaInfoItemImpostoPISNaoTributado pisNt = new NFNotaInfoItemImpostoPISNaoTributado();
pisNt.setSituacaoTributaria(NFNotaInfoSituacaoTributariaPIS.CST_07);
NFNotaInfoItemImpostoPIS pis = new NFNotaInfoItemImpostoPIS();
pis.setNaoTributado(pisNt);

NFNotaInfoItemImpostoCOFINSNaoTributavel cofinsNt = new NFNotaInfoItemImpostoCOFINSNaoTributavel();
cofinsNt.setSituacaoTributaria(NFNotaInfoSituacaoTributariaCOFINS.CST_07);
NFNotaInfoItemImpostoCOFINS cofins = new NFNotaInfoItemImpostoCOFINS();
cofins.setNaoTributavel(cofinsNt);

NFNotaInfoItemImposto imposto = new NFNotaInfoItemImposto();
imposto.setIcms(icms);
imposto.setPis(pis);
imposto.setCofins(cofins);

NFNotaInfoItem item = new NFNotaInfoItem();
item.setNumeroItem(1);
item.setProduto(produto);
item.setImposto(imposto);

// Totais
NFNotaInfoICMSTotal icmsTotal = new NFNotaInfoICMSTotal();
icmsTotal.setBaseCalculoICMS(BigDecimal.ZERO);
icmsTotal.setValorTotalICMS(BigDecimal.ZERO);
icmsTotal.setValorICMSDesonerado(BigDecimal.ZERO);
icmsTotal.setBaseCalculoICMSST(BigDecimal.ZERO);
icmsTotal.setValorTotalICMSST(BigDecimal.ZERO);
icmsTotal.setValorTotalDosProdutosServicos(new BigDecimal("100.00"));
icmsTotal.setValorTotalFrete(BigDecimal.ZERO);
icmsTotal.setValorTotalSeguro(BigDecimal.ZERO);
icmsTotal.setValorTotalDesconto(BigDecimal.ZERO);
icmsTotal.setValorTotalII(BigDecimal.ZERO);
icmsTotal.setValorTotalIPI(BigDecimal.ZERO);
icmsTotal.setValorPIS(BigDecimal.ZERO);
icmsTotal.setValorCOFINS(BigDecimal.ZERO);
icmsTotal.setOutrasDespesasAcessorias(BigDecimal.ZERO);
icmsTotal.setValorTotalFundoCombatePobreza(BigDecimal.ZERO);
icmsTotal.setValorTotalFundoCombatePobrezaST(BigDecimal.ZERO);
icmsTotal.setValorTotalFundoCombatePobrezaSTRetido(BigDecimal.ZERO);
icmsTotal.setValorTotalIPIDevolvido(BigDecimal.ZERO);
icmsTotal.setValorTotalNFe(new BigDecimal("100.00"));
NFNotaInfoTotal total = new NFNotaInfoTotal();
total.setIcmsTotal(icmsTotal);

// Transporte e pagamento
NFNotaInfoTransporte transporte = new NFNotaInfoTransporte();
transporte.setModalidadeFrete(NFModalidadeFrete.SEM_OCORRENCIA_TRANSPORTE);

NFNotaInfoFormaPagamento forma = new NFNotaInfoFormaPagamento();
forma.setMeioPagamento(NFMeioPagamento.DINHEIRO);
forma.setValorPagamento(new BigDecimal("100.00"));
NFNotaInfoPagamento pagamento = new NFNotaInfoPagamento();
pagamento.setDetalhamentoFormasPagamento(Collections.singletonList(forma));

// Identificação da nota
NFNotaInfoIdentificacao identificacao = new NFNotaInfoIdentificacao();
identificacao.setUf(DFUnidadeFederativa.SC);
identificacao.setNaturezaOperacao("Venda de mercadoria");
identificacao.setModelo(DFModelo.NFE);
identificacao.setSerie("1");
identificacao.setNumeroNota("1");
identificacao.setDataHoraEmissao(ZonedDateTime.now());
identificacao.setTipo(NFTipo.SAIDA);
identificacao.setIdentificadorLocalDestinoOperacao(NFIdentificadorLocalDestinoOperacao.OPERACAO_INTERNA);
identificacao.setCodigoMunicipio("4205407");
identificacao.setTipoImpressao(NFTipoImpressao.DANFE_NORMAL_RETRATO);
identificacao.setTipoEmissao(NFTipoEmissao.EMISSAO_NORMAL);
identificacao.setAmbiente(DFAmbiente.HOMOLOGACAO);
identificacao.setFinalidade(NFFinalidade.NORMAL);
identificacao.setOperacaoConsumidorFinal(NFOperacaoConsumidorFinal.SIM);
identificacao.setIndicadorPresencaComprador(NFIndicadorPresencaComprador.OPERACAO_PRESENCIAL);
identificacao.setIndIntermed(NFIndicadorIntermediador.OPERACAO_SEM_INTERMEDIADOR);
identificacao.setProgramaEmissor(NFProcessoEmissor.CONTRIBUINTE);
identificacao.setVersaoEmissor("1.0");

NFNotaInfo info = new NFNotaInfo();
info.setVersao(new BigDecimal("4.00"));
info.setIdentificacao(identificacao);
info.setEmitente(emitente);
info.setDestinatario(destinatario);
info.setItens(Collections.singletonList(item));
info.setTotal(total);
info.setTransporte(transporte);
info.setPagamento(pagamento);

NFNota nota = new NFNota();
nota.setInfo(info);
```

Você não precisa preencher a chave de acesso, o código numérico nem o dígito verificador: o `enviaLote` gera os três antes de assinar. Se um campo obrigatório ficar sem valor, o `toString()` falha e diz qual (por exemplo, `Value for @Element(name="vFCP") ... is null`); campos opcionais simplesmente não aparecem no XML.

Para um exemplo com todos os campos preenchidos, veja `FabricaDeObjetosFake` em `src/test/java/.../nfe400`.

### Enviar uma nota
Coloque a nota montada acima em um lote. O `enviaLote` assina, valida contra o XSD e envia; para NFC-e, também gera o QR Code.

```java
NFLoteEnvio lote = new NFLoteEnvio();
lote.setIdLote("1");
lote.setVersao("4.00");
lote.setIndicadorProcessamento(NFLoteIndicadorProcessamento.PROCESSAMENTO_SINCRONO);
lote.setNotas(Collections.singletonList(nota));

NFLoteEnvioRetornoDados resultado = facade.enviaLote(lote);
NFLoteEnvioRetorno retorno = resultado.getRetorno();
```

O retorno depende do modo de processamento:

- **Síncrono** (uma nota por lote): a SEFAZ responde na hora com o protocolo da nota.
  ```java
  NFProtocoloInfo protocolo = retorno.getProtocoloInfo();
  System.out.println(protocolo.getStatus() + " - " + protocolo.getMotivo()); // 100 = autorizada
  ```
- **Assíncrono** (`PROCESSAMENTO_ASSINCRONO`, até 50 notas): a SEFAZ devolve um recibo, e o resultado é consultado depois.
  ```java
  String recibo = retorno.getInfoRecebimento().getRecibo();

  NFLoteConsultaRetorno consulta = facade.consultaLote(recibo, DFModelo.NFE);
  for (NFProtocolo protocolo : consulta.getProtocolos()) {
      System.out.println(protocolo.getProtocoloInfo().getChave() + ": " + protocolo.getProtocoloInfo().getMotivo());
  }
  ```

### Guardar a nota autorizada
Por lei, o XML da nota autorizada deve ser guardado, e é ele que gera o DANFE. Esse XML (`nfeProc`) junta a nota **assinada** e o protocolo de autorização, nessa forma:

```java
NFNotaProcessada notaProcessada = NFNotaProcessada.gera(
        resultado.getLoteAssinado().getNotas().get(0),
        retorno.getProtocoloInfo());

String xmlParaGuardar = notaProcessada.toString();
```

Use a nota que veio em `getLoteAssinado()`: o XML assinado não pode ser alterado depois da assinatura, senão a SEFAZ rejeita com "Assinatura difere do calculado". No modo assíncrono, o protocolo vem de `consultaLote` (`NFProtocolo` já pronto).

### Gerar o DANFE em PDF
O DANFE (NF-e modelo 55, A4 retrato ou paisagem, leiautes da NT 2026.010) é gerado a partir do XML autorizado (`nfeProc`), sem acessar a SEFAZ. Se a nota não tiver o protocolo de autorização, o método lança `IllegalArgumentException`.

A orientação vem do `tpImp` do XML: `2` gera **paisagem**, e qualquer outro valor gera retrato. Para ignorar o `tpImp`, informe `DanfeOrientacao.PAISAGEM` ou `DanfeOrientacao.RETRATO`; o XML não é alterado:

```java
byte[] pdf = facade.geraDanfe(notaProcessada, logo, creditos, DanfeOrientacao.PAISAGEM);
byte[] mesmo = new NFGeraDanfe(DanfeOrientacao.PAISAGEM).gerar(xmlParaGuardar, logo);
```

> **Atenção:** notas emitidas com `tpImp=2`, que antes saíam em retrato, agora saem em paisagem.

Na paisagem, o canhoto fica em pé na lateral direita da primeira folha.

Fontes, negritos, alinhamentos e medidas seguem os modelos vertical e horizontal da NT 2026.010. Quando a nota ocupa mais de uma folha, o topo de cada folha repete a identificação do emitente e da nota, e o quadro DANFE traz o número e o total de folhas ao lado da série (`SÉRIE 001   FOLHA 2/5`), como pede o MOC 7.0, Anexo II, itens 3.5 e 3.10.2.

```java
byte[] pdf = facade.geraDanfe(xmlParaGuardar);
Files.write(Paths.get("/caminho/danfe.pdf"), pdf);
```

Também é possível passar a `NFNotaProcessada` no lugar do XML, e informar o logotipo do emitente (PNG, JPEG etc.). O logotipo ocupa o lado esquerdo do quadro do emitente, reduzido para caber sem distorcer, e os dados do emitente ficam alinhados à esquerda, depois dele. Sem logotipo, ou com uma imagem inválida, os dados do emitente ficam centralizados no quadro, como no modelo da NT:

```java
byte[] logo = Files.readAllBytes(Paths.get("/caminho/logo.png"));
byte[] pdf = facade.geraDanfe(notaProcessada, logo);
```

Para imprimir um texto na base de **todas** as páginas, como a identificação do seu sistema, informe um `DanfeCreditos` com o texto da esquerda e o da direita (qualquer um pode ser `null`). Textos longos são cortados para caber:

```java
DanfeCreditos creditos = new DanfeCreditos("Desenvolvido por Minha Empresa - (11) 99999-0000", "www.minhaempresa.com.br");
byte[] pdf = facade.geraDanfe(notaProcessada, logo, creditos);
```

Notas emitidas em homologação saem com a marca d'água "SEM VALOR FISCAL". Se não precisar do `WSFacade`, use direto `new NFGeraDanfe().gerar(...)`, que não exige `NFeConfig` nem certificado.

Além dos quadros usuais, o DANFE traz:

- os quadros de **local de retirada** e de **local de entrega**, quando os grupos existem no XML;
- em cada item, o **código do produto** antes da descrição (`COD - descrição`) e o **EAN** (`cEAN`) antes do NCM; EAN vazio ou `SEM GTIN` não é impresso.

**NF-e cancelada.** O `nfeProc` de uma nota cancelada continua com a autorização, então informe também o XML do evento de cancelamento (`procEventoNFe`). O DANFE sai com a marca d'água "CANCELADA" em todas as folhas:

```java
byte[] pdf = facade.geraDanfeCancelada(xmlParaGuardar, xmlEventoCancelamento, logo, creditos);

// forçando a orientação
byte[] paisagem = facade.geraDanfeCancelada(xmlParaGuardar, xmlEventoCancelamento, logo, creditos, DanfeOrientacao.PAISAGEM);
```

O evento precisa ser um cancelamento (`tpEvento` 110111) homologado (`cStat` 135 ou 155) dessa mesma nota; caso contrário, o método lança `IllegalArgumentException`. `logo` e `creditos` podem ser `null`.

### Gerar o cupom DANFE NFC-e (modelo 65)
O cupom da NFC-e (leiaute do Manual de Padrões do DANFE NFC-e e QR Code, versão 3.3) sai em papel térmico de **80 mm**, sem logotipo e em uma página só, com a altura do conteúdo. Se o cupom passar de 14400 pt (cerca de 5 m, o maior tamanho de página que os leitores de PDF aceitam), por exemplo com anexos muito longos, ele continua em novas páginas de 80 mm, sem partir uma linha ao meio, e a última página é cortada na altura do que foi impresso. As impressoras térmicas não imprimem rente à borda, então o texto respeita 1 mm de margem de cada lado (78 mm de área útil). O QR Code vem do `infNFeSupl` do XML:

```java
byte[] pdf = facade.geraDanfeNfce(xmlParaGuardar);
Files.write(Paths.get("/caminho/cupom.pdf"), pdf);
```

Para imprimir os créditos do seu sistema no fim do cupom (qualquer texto de `DanfeCreditos` pode ser `null`):

```java
DanfeCreditos creditos = new DanfeCreditos("Desenvolvido por Minha Empresa", "www.minhaempresa.com.br");
byte[] pdf = facade.geraDanfeNfce(xmlParaGuardar, creditos);
```

Para imprimir o comprovante do cartão (TEF), a confissão de dívida ou qualquer outro texto do seu sistema **depois do cupom**, na mesma página e separado por uma linha de corte, passe uma lista de `DanfeNfceAnexo`. O texto já vem pronto (por exemplo, o recibo que o TEF devolveu) e sai em fonte monoespaçada, com os espaços e as quebras de linha preservados (cerca de 48 colunas):

```java
List<DanfeNfceAnexo> anexos = Arrays.asList(
        DanfeNfceAnexo.viaEstabelecimento(reciboLojaDoTef),
        DanfeNfceAnexo.viaCliente(reciboClienteDoTef),
        DanfeNfceAnexo.confissaoDeDivida(textoDaConfissao),
        new DanfeNfceAnexo("OBSERVAÇÃO", "Qualquer outro texto"));
byte[] pdf = facade.geraDanfeNfce(xmlParaGuardar, creditos, anexos);
```

**Margens laterais.** Cada modelo de impressora térmica tem uma área não imprimível diferente, então dá para informar a margem esquerda e a direita, em milímetros, pelo `WSFacade`. As margens são os dois últimos parâmetros de `geraDanfeNfce`, depois de `creditos` e `anexos` (passe `null` nos que não for usar):

```java
// margem esquerda de 3 mm e direita de 2 mm, sem créditos nem anexos
byte[] pdf = facade.geraDanfeNfce(xmlParaGuardar, null, null, 3f, 2f);

// com créditos e anexos
byte[] pdf = facade.geraDanfeNfce(xmlParaGuardar, creditos, anexos, 3f, 2f);

// também aceita a NFNotaProcessada no lugar do XML
byte[] pdf = facade.geraDanfeNfce(notaProcessada, creditos, anexos, 3f, 2f);
```

- Valores de 0 a 10 mm. Sem informar margem, o padrão é 1 mm de cada lado (78 mm de área útil).
- Os parâmetros são `Float`: `null`, valor fora da faixa ou `NaN` usa o padrão de 1 mm. Assim você pode repassar direto uma margem opcional do seu cadastro, sem decidir o padrão antes: `facade.geraDanfeNfce(xml, creditos, anexos, cadastro.getMargemEsquerda(), cadastro.getMargemDireita())`.

**Margens pelo `NFGeraDanfeNfce`.** Sem o `WSFacade` (sem `NFeConfig` nem certificado), as margens vão no construtor, e o `gerar` não muda. O objeto guarda as margens, então dá para criá-lo uma vez e reutilizá-lo:

```java
// margem esquerda de 3 mm e direita de 2 mm
NFGeraDanfeNfce gerador = new NFGeraDanfeNfce(3f, 2f);

byte[] pdf = gerador.gerar(xmlParaGuardar, creditos);                    // só o cupom
byte[] pdf = gerador.gerar(xmlParaGuardar, creditos, anexos);            // com anexos
byte[] pdf = gerador.gerar(notaProcessada, creditos, anexos);            // com a NFNotaProcessada

// margem opcional (null usa o padrão de 1 mm)
Float esquerda = cadastro.getMargemEsquerda();
Float direita = cadastro.getMargemDireita();
byte[] pdf = new NFGeraDanfeNfce(esquerda, direita).gerar(xmlParaGuardar, null);

// sem informar margem: 1 mm de cada lado
byte[] pdf = new NFGeraDanfeNfce().gerar(xmlParaGuardar, null);
```

As mesmas regras valem aqui: de 0 a 10 mm (`NFGeraDanfeNfce.MARGEM_LATERAL_MAXIMA_MM`), e `null`, valor fora da faixa ou `NaN` usa `NFGeraDanfeNfce.MARGEM_LATERAL_MM` (1 mm).

A lib não confere o conteúdo dos anexos. Cada UF tem suas regras para o comprovante: no RS (IN RE 81/2022) e no CE (IN 87/2025), por exemplo, se o DANFE NFC-e for impresso, o comprovante sai no mesmo equipamento, então basta passar os anexos na mesma chamada; na BA o comprovante pode sair em outro equipamento, desde que traga o CNPJ do estabelecimento. Confirme a regra vigente na legislação da sua UF.

Só aceita o modelo 65 e exige o protocolo de autorização. A exceção é a contingência off-line (`tpEmis=9`), em que o cupom sai da `NFe` ainda sem protocolo, com a mensagem "EMITIDA EM CONTINGÊNCIA". Em homologação, sai "EMITIDA EM AMBIENTE DE HOMOLOGAÇÃO – SEM VALOR FISCAL". Também dá para usar direto `new NFGeraDanfeNfce().gerar(...)`, sem `NFeConfig` nem certificado.

**NFC-e cancelada.** Informe o `nfeProc` e o `procEventoNFe` do cancelamento (110111) ou do cancelamento por substituição (110112). O cupom sai com os avisos "NOTA CANCELADA PELO EMITENTE", "DOCUMENTO INVÁLIDO - SEM VALOR FISCAL" e "I N V Á L I D O":

```java
byte[] pdf = facade.geraDanfeNfceCancelada(xmlParaGuardar, xmlEventoCancelamento, creditos);

// com margens laterais, em milímetros
byte[] pdf2 = facade.geraDanfeNfceCancelada(xmlParaGuardar, xmlEventoCancelamento, creditos, 3f, 2f);
```

O evento precisa estar homologado (`cStat` 135 ou 155) e ser da mesma nota. O cupom cancelado exige o protocolo de autorização, mesmo em contingência, e não imprime anexos.

### Consultar uma nota pela chave de acesso
```java
NFNotaConsultaRetorno retorno = facade.consultaNota(chaveDeAcesso);
System.out.println(retorno.getStatus() + " - " + retorno.getMotivo());
```

### Cancelar
```java
NFCancelamentoRetornoDados retorno = facade.cancelaNota(chaveDeAcesso, numeroProtocolo, "Motivo do cancelamento com pelo menos 15 caracteres");
NFInfoEventoRetorno info = retorno.getRetorno().getEventoRetorno().get(0).getInfoEventoRetorno();
System.out.println(info.getCodigoStatus() + " - " + info.getMotivo()); // 135 = evento registrado
```

### Carta de correção
O número sequencial começa em 1 e aumenta a cada nova correção da mesma nota.

```java
NFEnviaEventoRetorno retorno = facade.corrigeNota(chaveDeAcesso, "Texto da correção com pelo menos 15 caracteres", 1);
```

### Inutilizar numeração
```java
NFRetornoEventoInutilizacao retorno = facade.inutilizaNota(2026, cnpjEmitente, "1", "100", "110", "Justificativa com pelo menos 15 caracteres", DFModelo.NFE);
System.out.println(retorno.getDados().getStatus() + " - " + retorno.getDados().getMotivo());
```

### Manifestação do destinatário
```java
NFEnviaEventoRetorno retorno = facade.manifestaDestinatarioNota(chaveDeAcesso, NFTipoEventoManifestacaoDestinatario.CIENCIA_DA_EMISSAO, null, cnpjDestinatario);
```

### Baixar notas emitidas contra o seu CNPJ (distribuição DF-e)
Informe uma chave de acesso, um NSU específico ou o último NSU já recebido (os outros parâmetros ficam `null`):

```java
NFDistribuicaoIntRetorno retorno = facade.consultarDistribuicaoDFe(cnpj, DFUnidadeFederativa.SC, null, null, ultimoNsu);
```

### Outros serviços
O `WSFacade` também tem consulta de cadastro (`consultaCadastro`), EPEC (`enviaEpec`) e os eventos da Reforma Tributária (`enviaInformacaoEfetivoPagamentoIntegral`, `enviaSolicitacaoApropriacaoCreditoPresumido`, entre outros).

Os métodos terminados em `Assinado`/`Assinada` recebem um XML que você já assinou, como no caso de certificados A3 assinados fora da biblioteca.

## CT-e
O uso é o mesmo da NF-e, com `CTeConfig` e o facade do pacote `cte400`:

```java
try (WSFacade facade = new WSFacade(configCTe)) {
    CTeConsStatServRet status = facade.consultaStatus(DFUnidadeFederativa.SC);

    CTeEnvioRetornoDados envio = facade.enviaCTe(cte);

    CTDistribuicaoIntRetorno distribuicao = facade.consultarDistribuicaoCTe(cnpj, DFUnidadeFederativa.SC, null, ultimoNsu);
}
```

Também estão disponíveis CT-e OS e CT-e Simplificado (`enviaCTe` com `CTeOS` ou `CTeNotaSimp`), cancelamento, carta de correção, comprovante e insucesso de entrega, prestação em desacordo, EPEC e GTV.

## MDF-e
Com `MDFeConfig` e o facade do pacote `mdfe3`:

```java
try (WSFacade facade = new WSFacade(configMDFe)) {
    MDFEnvioRetornoDados envio = facade.envioRecepcaoSinc(mdfe);

    MDFeRetorno encerramento = facade.encerramento(chaveDeAcesso, numeroProtocolo, codigoMunicipio, dataEncerramento, DFUnidadeFederativa.SC);

    MDFeConsultaNaoEncerradosRetorno naoEncerrados = facade.consultaNaoEncerrados(cnpj);
}
```

Também estão disponíveis cancelamento, inclusão de condutor, inclusão de DF-e, pagamento do transporte e distribuição.

### Gerar o DAMDFE em PDF
O DAMDFE do **modal rodoviário**, em A4 retrato, é gerado a partir do XML autorizado (`mdfeProc`), sem acessar a SEFAZ nem exigir certificado. O leiaute segue o modelo de emissão normal do MOC MDF-e 3.00B, Anexo II, item 2.7.1:

```java
MDFProcessado processado = new MDFProcessado();
processado.setVersao(new BigDecimal(MDFe.VERSAO));
processado.setMdfe(envio.getMDFEAssinado());
processado.setProtocolo(envio.getRetorno().getMdfProtocolo());
String xmlDoManifesto = processado.toString(); // guarde este XML

byte[] logo = Files.readAllBytes(Paths.get("/caminho/logo.png")); // ou null
byte[] pdf = new MDFGeraDamdfe().gerar(xmlDoManifesto, logo);
Files.write(Paths.get("/caminho/damdfe.pdf"), pdf);
```

Também é possível passar o `MDFProcessado` no lugar do XML. Manifestos emitidos em homologação saem com o aviso "EMITIDO EM AMBIENTE DE HOMOLOGAÇÃO – SEM VALOR FISCAL".

- Lança `IllegalArgumentException` se o XML for de outro modal, não tiver o protocolo ou não estiver autorizado (`cStat` 100).
- Não gera o DAMDFE em contingência antes da autorização, nem o de manifesto cancelado ou encerrado: o PDF não informa esses eventos.
- Veículo sem proprietário no XML sai com o RNTRC do emitente, e vale-pedágio sem responsável sai com o CNPJ ou CPF do emitente.
- Tags que a biblioteca ainda não conhece são ignoradas, sem aviso.

## NFCom
A Nota Fiscal Fatura de Serviço de Comunicação Eletrônica (modelo 62) usa `NFComConfig` e o facade do pacote `nfcom100`. Na assinatura, o facade calcula a chave de acesso, o dígito verificador e o QR Code a partir dos dados da nota (o `cNF` informado é mantido; se vier vazio, é sorteado):

```java
try (WSFacade facade = new WSFacade(configNFCom)) {
    NFComConsStatServRet status = facade.consultaStatus(DFUnidadeFederativa.SC);

    NFComEnvioRetornoDados envio = facade.enviaNFCom(nfcom);
    NFComEnvioRetorno retorno = envio.getRetorno();
    if (!"100".equals(retorno.getStatus())) {
        // rejeicao: o protocolo nao vem
        throw new IllegalStateException(retorno.getStatus() + " - " + retorno.getMotivo());
    }
    String chaveDeAcesso = envio.getNfcomAssinada().getInfo().getChaveAcesso();
    String numeroProtocolo = retorno.getProtocolo().getProtocoloInfo().getNumeroProtocolo();

    NFComNotaConsultaRetorno consulta = facade.consultaNota(chaveDeAcesso);

    NFComEventoRetorno cancelamento = facade.cancelaNota(chaveDeAcesso, numeroProtocolo, "Motivo do cancelamento com pelo menos 15 caracteres");
}
```

O envio é síncrono: quando a nota é autorizada, o retorno já traz o protocolo. Na emissão em contingência off-line, assine a nota com `getNFComAssinada(nfcom)`, guarde o XML e transmita depois com `enviaNFComAssinada(xmlAssinado)`; o mesmo método serve para notas assinadas com certificado A3. Também estão disponíveis a vinculação de pagamento e o seu cancelamento (`vinculaPagamento`, `cancelaVinculacaoPagamento`). Os eventos de tributação do Simples Nacional são gerados pela própria administração tributária e chegam na consulta da nota, em `getProtocoloEvento()`.

## Erros comuns
Os problemas aparecem em momentos diferentes, e saber onde ocorreu já indica a causa:

| Quando | O que acontece | Causa provável |
|---|---|---|
| Ao preencher um campo (`setXxx`) | `IllegalStateException` ou `NumberFormatException` com a mensagem do campo | Valor fora do formato do XSD: tamanho de texto, número negativo, casas decimais demais |
| Ao gerar o XML (`toString()`) | `IllegalStateException: Falha ao serializar ...`, causada por um `ElementException` ou `AttributeException` | Campo obrigatório sem valor; a causa traz o nome da tag |
| Ao enviar (`enviaLote`), antes de falar com a SEFAZ | `SAXParseException` com `cvc-...` | O XML não passa no XSD, por exemplo um elemento obrigatório ausente ou fora de ordem |
| Ao enviar | `IllegalArgumentException` | Lote vazio, notas de modelos diferentes ou sem URL de autorização para a UF/ambiente |
| Na comunicação | `ClientProtocolException: SEFAZ respondeu HTTP ...`, `DFSoapFaultException` ou erro de SSL/handshake | Serviço fora do ar, resposta de erro da SEFAZ ou cadeia de certificados desatualizada |
| Resposta da SEFAZ | **Nenhuma exceção.** O status vem no retorno | A nota foi **rejeitada**: veja `getStatus()` e `getMotivo()` |

Rejeição não é exceção. A SEFAZ responde normalmente com um código de status (`cStat`) e um motivo, e é preciso lê-los:

```java
NFProtocoloInfo protocolo = resultado.getRetorno().getProtocoloInfo();
switch (protocolo.getStatus()) { // texto, como devolvido pela SEFAZ
    case "100": // autorizada
    case "120": // autorizada, com alerta
    case "150": // autorizada, fora de prazo
        break;
    case "110": // uso denegado
        break;
    default:    // rejeitada: o motivo diz o que corrigir
        System.err.println(protocolo.getStatus() + " - " + protocolo.getMotivo());
}
```

Alguns códigos frequentes:

| Código | Significado | O que fazer |
|---|---|---|
| 100 | Autorizado o uso da NF-e | Guardar o `nfeProc` |
| 120 | Autorizado o uso da NF-e, com alerta (NT 2026.002, inicialmente só na NFC-e) | A nota está autorizada: guarde o `nfeProc`. O alerta avisa de uma inconsistência, mas não exige corrigir nem reenviar |
| 150 | Autorizado o uso da NF-e, autorização fora de prazo | A nota está autorizada: guarde o `nfeProc` |
| 110 | Uso denegado | A situação do emitente ou do destinatário impede a autorização; não adianta reenviar |
| 204 | Duplicidade de NF-e | A nota já foi enviada; consulte pela chave de acesso em vez de reenviar |
| 539 | Duplicidade de NF-e, com diferença na chave de acesso | A numeração já foi usada em outra nota: use outro número ou inutilize a faixa |

As rejeições mudam conforme a UF e o leiaute, então a **lista completa e atualizada** está no manual de orientação do contribuinte do [Portal Nacional da NF-e](https://www.nfe.fazenda.gov.br/portal/principal.aspx).

Na manifestação do destinatário, um evento não processado lança `DFEventoNaoProcessadoException`, que expõe `getCodigoStatus()` e `getMotivo()` sem precisar ler a mensagem. Nos demais eventos, confira o status no retorno, como no exemplo acima.

## Trabalhando com o XML
Qualquer objeto da biblioteca que representa um XML gera o seu conteúdo pelo `toString()`:

```java
String xml = nota.toString();
```

Para o caminho inverso, transformar um XML em objeto Java, use o `DFPersister`:

```java
NFNota nota = new DFPersister().read(NFNota.class, xmlNota);
NFNotaProcessada notaProcessada = new DFPersister().read(NFNotaProcessada.class, xmlNotaProcessada);
```

Por padrão a leitura é estrita e falha se o XML tiver tags que a biblioteca não conhece. Para ignorá-las:

```java
NFNota nota = new DFPersister(false).read(NFNota.class, xmlNota);
```

Para validar um XML contra os schemas oficiais sem enviá-lo, use `DFXMLValidador.validaNota400(xml)`. Para assinar um XML manualmente, use `new DFAssinaturaDigital(config).assinarDocumento(xml)`.

## Funcionalidades
- Validação de tamanho e formato dos campos já no momento em que são preenchidos.
- Validação do XML contra os schemas (XSD) oficiais antes do envio.
- Assinatura digital automática com certificado A1, e métodos que aceitam XML já assinado para A3.
- Geração automática do QR Code da NFC-e e da NFCom.
- Geração do DANFE da NF-e em PDF, em retrato ou paisagem, nos leiautes da NT 2026.010, com logotipo, créditos opcionais, identificação e numeração em todas as folhas e marca d'água de cancelamento.
- Geração do cupom DANFE da NFC-e em PDF (80 mm), com créditos e anexos opcionais, como o comprovante do TEF, e versão com avisos de cancelamento.
- Geração da cadeia de certificados da SEFAZ.
- Conversão entre objetos Java e XML nos dois sentidos.
- Suporte a fuso horário configurável (`getTimeZone()`).

## Serviços disponíveis

| Serviço | NF-e / NFC-e | CT-e | MDF-e | NFCom |
|---|:---:|:---:|:---:|:---:|
| Envio | ✔ | ✔ | ✔ | ✔ |
| Consulta de recibo (lote) | ✔ |  | ✔ |  |
| Consulta de status do serviço | ✔ | ✔ | ✔ | ✔ |
| Consulta por chave de acesso | ✔ | ✔ | ✔ | ✔ |
| Cancelamento | ✔ | ✔ | ✔ | ✔ |
| Carta de correção | ✔ | ✔ |  |  |
| Inutilização | ✔ |  |  |  |
| Consulta de cadastro | ✔ |  |  |  |
| Manifestação do destinatário | ✔ |  |  |  |
| Distribuição DF-e | ✔ | ✔ | ✔ |  |
| EPEC | ✔ | ✔ |  |  |
| Encerramento e inclusão de condutor |  |  | ✔ |  |
| Vinculação de pagamento |  |  |  | ✔ |

## Contribuindo
Contribuições são bem-vindas. Antes de abrir um pull request:

- Siga a estrutura e o estilo do código existente. Código novo vai no pacote da versão vigente (`nfe400`, `cte400`, `mdfe3`, `nfcom100`).
- Ao implementar uma Nota Técnica, use o XSD oficial como referência e informe no PR a NT e a versão.
- Inclua testes unitários que mostrem que a funcionalidade funciona como esperado.
- Garanta que o build passa com `mvn clean package`.
- Escreva commits e PRs em português.

Mais detalhes sobre as convenções do projeto estão no [AGENTS.md](AGENTS.md).

## Licença
Distribuído sob a [licença Apache 2.0](LICENSE).
