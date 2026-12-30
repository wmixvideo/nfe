package com.fincatto.documentofiscal.nfe400.classes.evento.atualizacaodataprevisaoentrega;

import com.fincatto.documentofiscal.DFUnidadeFederativa;
import com.fincatto.documentofiscal.nfe400.classes.evento.NFEventoTipoAutor;
import com.fincatto.documentofiscal.nfe400.classes.evento.ValidadorDetEventoXSD;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class NFInfoAtualizacaoDataPrevisaoEntregaTest {

    @Test
    public void deveObterTipoAutorComoFoiSetado() {
        final NFInfoAtualizacaoDataPrevisaoEntrega infoAtualizacaoDataPrevisaoEntrega = new NFInfoAtualizacaoDataPrevisaoEntrega();
        final NFEventoTipoAutor tpAutor = NFEventoTipoAutor.EMPRESA_EMITENTE;
        infoAtualizacaoDataPrevisaoEntrega.setTipoAutor(tpAutor);
        Assertions.assertEquals(tpAutor, infoAtualizacaoDataPrevisaoEntrega.getTipoAutor());
    }

    @Test
    public void deveObterCodigoOrgaoAutorComoFoiSetado() {
        final NFInfoAtualizacaoDataPrevisaoEntrega infoAtualizacaoDataPrevisaoEntrega = new NFInfoAtualizacaoDataPrevisaoEntrega();
        final DFUnidadeFederativa ufAutorEvento = DFUnidadeFederativa.PR;
        infoAtualizacaoDataPrevisaoEntrega.setUfAutorEvento(ufAutorEvento);
        Assertions.assertEquals(ufAutorEvento, infoAtualizacaoDataPrevisaoEntrega.getUfAutorEvento());
    }

    @Test
    public void deveObterDataPrevisaoEntregaComoFoiSetado() {
        final NFInfoAtualizacaoDataPrevisaoEntrega infoAtualizacaoDataPrevisaoEntrega = new NFInfoAtualizacaoDataPrevisaoEntrega();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-dd-MM");
        LocalDate data = LocalDate.parse("2025-11-12", formatter);

        infoAtualizacaoDataPrevisaoEntrega.setDataPrevisaoEntrega(data);
        Assertions.assertEquals(data, infoAtualizacaoDataPrevisaoEntrega.getDataPrevisaoEntrega());
    }

    @Test
    public void deveGerarXmlDeAcordoComOPadraoEstabelecidoEValidoNoXSD() throws Exception {
        final NFInfoAtualizacaoDataPrevisaoEntrega info = NFInfoAtualizacaoDataPrevisaoEntregaTest.getInfo(NFEventoTipoAutor.EMPRESA_EMITENTE);
        final String xmlEsperado = "<NFInfoAtualizacaoDataPrevisaoEntrega versao=\"1.00\"><descEvento>Atualiza\u00e7\u00e3o da Data de Previs\u00e3o de Entrega</descEvento><cOrgaoAutor>42</cOrgaoAutor><tpAutor>1</tpAutor><verAplic>app-1.0</verAplic><dPrevEntrega>2026-12-30</dPrevEntrega></NFInfoAtualizacaoDataPrevisaoEntrega>";
        Assertions.assertEquals(xmlEsperado, info.toString());
        ValidadorDetEventoXSD.valida("112150", info.toString());
    }

    @Test
    public void xsdDeveRejeitarTipoAutorDiferenteDeEmitente() {
        final NFInfoAtualizacaoDataPrevisaoEntrega info = NFInfoAtualizacaoDataPrevisaoEntregaTest.getInfo(NFEventoTipoAutor.EMPRESA_DESTINADA);
        Assertions.assertThrows(SAXException.class, () -> ValidadorDetEventoXSD.valida("112150", info.toString()));
    }

    private static NFInfoAtualizacaoDataPrevisaoEntrega getInfo(final NFEventoTipoAutor tipoAutor) {
        final NFInfoAtualizacaoDataPrevisaoEntrega info = new NFInfoAtualizacaoDataPrevisaoEntrega();
        info.setVersao(new BigDecimal("1.00"));
        info.setDescricaoEvento("Atualiza\u00e7\u00e3o da Data de Previs\u00e3o de Entrega");
        info.setUfAutorEvento(DFUnidadeFederativa.SC);
        info.setTipoAutor(tipoAutor);
        info.setVersaoAplicativo("app-1.0");
        info.setDataPrevisaoEntrega(LocalDate.of(2026, 12, 30));
        return info;
    }
}
