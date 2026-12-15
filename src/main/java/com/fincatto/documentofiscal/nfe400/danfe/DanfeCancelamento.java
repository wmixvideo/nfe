package com.fincatto.documentofiscal.nfe400.danfe;

import com.fincatto.documentofiscal.nfe400.classes.evento.NFInfoEventoRetorno;
import com.fincatto.documentofiscal.nfe400.classes.evento.cancelamento.NFInfoEventoCancelamento;
import com.fincatto.documentofiscal.nfe400.classes.evento.cancelamento.NFProtocoloEventoCancelamento;
import com.fincatto.documentofiscal.utils.DFPersister;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Confere o evento que comprova o cancelamento, para o DANFE da NF-e e o cupom da NFC-e.
 *
 * @author Marcos Lombardi de Andrade
 */
final class DanfeCancelamento {

    private static final String MENSAGEM_EVENTO_NAO_INFORMADO = "XML do evento de cancelamento não informado";
    private static final String MENSAGEM_EVENTO_INVALIDO = "XML do evento de cancelamento inválido: é esperado o procEventoNFe";
    private static final String MENSAGEM_EVENTO_NAO_E_CANCELAMENTO = "O evento não é um cancelamento (tpEvento ";
    private static final String MENSAGEM_CANCELAMENTO_NAO_HOMOLOGADO = "Cancelamento não homologado (cStat diferente de 135 ou 155)";
    private static final String MENSAGEM_EVENTO_DE_OUTRA_NOTA = "O evento de cancelamento é de outra nota (chave diferente)";
    /** tpEvento do cancelamento. */
    static final String CANCELAMENTO = "110111";
    /** tpEvento do cancelamento por substituicao, que so existe na NFC-e. */
    static final String CANCELAMENTO_POR_SUBSTITUICAO = "110112";
    /** tpEvento no XML, com ou sem prefixo de namespace. */
    private static final Pattern TAG_TIPO_EVENTO = Pattern.compile("<(?:\\w+:)?tpEvento>(\\d{6})<");
    /** cStat do evento que comprovam o cancelamento: 135 (registrado e vinculado) e 155 (homologado fora de prazo). */
    private static final Set<Integer> STATUS_CANCELAMENTO = new HashSet<>(Arrays.asList(135, 155));

    private DanfeCancelamento() {
    }

    /**
     * Exige que o XML comprove o cancelamento homologado da NF-e.
     *
     * @param xmlEvento XML do procEventoNFe
     * @param chaveNota chave de acesso da NF-e
     * @param tiposAceitos tpEvento aceitos como cancelamento
     * @throws IllegalArgumentException se o evento for nulo, invalido, nao for um cancelamento homologado ou for de outra nota
     */
    static void validar(final String xmlEvento, final String chaveNota, final String... tiposAceitos) {
        final List<String> tipos = Arrays.asList(tiposAceitos);
        final String naoECancelamento = MENSAGEM_EVENTO_NAO_E_CANCELAMENTO + String.join(" ou ", tipos) + ")";
        if (xmlEvento == null || xmlEvento.trim().isEmpty()) {
            throw new IllegalArgumentException(MENSAGEM_EVENTO_NAO_INFORMADO);
        }
        final NFProtocoloEventoCancelamento protocolo;
        try {
            // modo nao estrito: tags de um leiaute mais novo nao impedem a impressao
            protocolo = new DFPersister(false).read(NFProtocoloEventoCancelamento.class, xmlEvento);
        } catch (final Exception e) {
            // outros eventos (carta de correcao etc.) tem outro detEvento e nem chegam a ser lidos
            final Matcher tipo = TAG_TIPO_EVENTO.matcher(xmlEvento);
            final boolean outroEvento = tipo.find() && !tipos.contains(tipo.group(1));
            throw new IllegalArgumentException(outroEvento ? naoECancelamento : MENSAGEM_EVENTO_INVALIDO, e);
        }
        final NFInfoEventoCancelamento evento = protocolo.getEvento().getInfoEvento();
        final NFInfoEventoRetorno retorno = protocolo.getInfoEventoRetorno().getInfoEventoRetorno();
        // chNFe e tpEvento sao opcionais no retEvento: so conferimos quando informados
        final boolean retornoDeOutroTipo = retorno.getTipoEvento() != null && !retorno.getTipoEvento().equals(evento.getCodigoEvento());
        if (!tipos.contains(evento.getCodigoEvento()) || retornoDeOutroTipo) {
            throw new IllegalArgumentException(naoECancelamento);
        }
        if (!STATUS_CANCELAMENTO.contains(retorno.getCodigoStatus())) {
            throw new IllegalArgumentException(MENSAGEM_CANCELAMENTO_NAO_HOMOLOGADO);
        }
        if (!evento.getChave().equals(chaveNota) || (retorno.getChave() != null && !retorno.getChave().equals(chaveNota))) {
            throw new IllegalArgumentException(MENSAGEM_EVENTO_DE_OUTRA_NOTA);
        }
    }
}
