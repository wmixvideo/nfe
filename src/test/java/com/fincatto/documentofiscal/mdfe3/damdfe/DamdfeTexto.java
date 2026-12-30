package com.fincatto.documentofiscal.mdfe3.damdfe;

import com.fincatto.documentofiscal.mdfe3.FabricaDeObjetosFakeMDFe;
import com.fincatto.documentofiscal.mdfe3.classes.nota.MDFProcessado;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.util.ArrayList;
import java.util.List;

/**
 * Apoio aos testes do DAMDFE: manifesto ficticio e leitura do texto do PDF.
 */
final class DamdfeTexto {

    private DamdfeTexto() {
    }

    static MDFProcessado manifesto() {
        return FabricaDeObjetosFakeMDFe.getMDFProcessado();
    }

    /** Gera o DAMDFE e devolve o texto de cada folha, com os espacos e as quebras de linha reduzidos a um espaco. */
    static List<String> folhas(final MDFProcessado manifesto) throws Exception {
        return folhas(new MDFGeraDamdfe().gerar(manifesto, null));
    }

    static List<String> folhas(final byte[] pdf) throws Exception {
        final List<String> folhas = new ArrayList<>();
        try (final PDDocument documento = Loader.loadPDF(pdf)) {
            for (int i = 1; i <= documento.getNumberOfPages(); i++) {
                final PDFTextStripper leitor = new PDFTextStripper();
                leitor.setStartPage(i);
                leitor.setEndPage(i);
                folhas.add(leitor.getText(documento).replaceAll("\\s+", " "));
            }
        }
        return folhas;
    }

    static String texto(final MDFProcessado manifesto) throws Exception {
        return String.join(" ", folhas(manifesto));
    }
}
