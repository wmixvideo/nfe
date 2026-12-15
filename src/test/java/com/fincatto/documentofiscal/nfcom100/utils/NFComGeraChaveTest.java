package com.fincatto.documentofiscal.nfcom100.utils;

import com.fincatto.documentofiscal.nfcom100.FabricaDeObjetosFakeNFCom;
import com.fincatto.documentofiscal.nfcom100.classes.nota.NFCom;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NFComGeraChaveTest {

    @Test
    public void deveMontarChaveNaOrdemDoLeiaute() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        final String chave = new NFComGeraChave(nfcom).getChaveAcesso();
        Assertions.assertEquals(44, chave.length());
        // cUF + AAMM + CNPJ + mod + serie + nNF + tpEmis + nSiteAutoriz + cNF + DV
        Assertions.assertEquals("43" + "2605" + "12345678000195" + "62" + "001" + "000000123" + "1" + "0" + "1234567", chave.substring(0, 43));
    }

    @Test
    public void deveGerarChaveConhecida() throws Exception {
        // soma das ponderacoes = 602; 602 % 11 = 8; DV = 11 - 8 = 3
        Assertions.assertEquals("43260512345678000195620010000001231012345673", new NFComGeraChave(FabricaDeObjetosFakeNFCom.getNFCom()).getChaveAcesso());
    }

    @Test
    public void deveGerarChaveConhecidaComCnpjAlfanumerico() throws Exception {
        // CNPJ de exemplo da NT do CNPJ alfanumerico; letras valem ASCII - 48 (A = 17)
        // soma das ponderacoes = 789; 789 % 11 = 8; DV = 11 - 8 = 3
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getEmitente().setCnpj("12ABC34501DE35");
        Assertions.assertEquals("43260512ABC34501DE3562001000000123101234567" + "3", new NFComGeraChave(nfcom).getChaveAcesso());
    }

    @Test
    public void deveCalcularDigitoVerificadorModulo11() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        Assertions.assertEquals(Integer.valueOf(calculaDV("43" + "2605" + "12345678000195" + "62" + "001" + "000000123" + "1" + "0" + "1234567")), new NFComGeraChave(nfcom).getDV());
    }

    @Test
    public void deveCalcularDigitoVerificadorComCnpjAlfanumerico() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getEmitente().setCnpj("12ABC34501DE35");
        final String chave = new NFComGeraChave(nfcom).getChaveAcesso();
        Assertions.assertTrue(chave.contains("12ABC34501DE35"));
        Assertions.assertEquals(calculaDV(chave.substring(0, 43)), Character.getNumericValue(chave.charAt(43)));
    }

    @Test
    public void deveExigirCodigoNumerico() throws Exception {
        final NFCom nfcom = FabricaDeObjetosFakeNFCom.getNFCom();
        nfcom.getInfo().getIdentificacao().setCodigoNumerico(null);
        Assertions.assertThrows(IllegalStateException.class, () -> new NFComGeraChave(nfcom).getChaveAcesso());
    }

    @Test
    public void codigoRandomicoDeveTerSeteDigitos() throws Exception {
        final String codigo = new NFComGeraChave(FabricaDeObjetosFakeNFCom.getNFCom()).geraCodigoRandomico();
        Assertions.assertTrue(codigo.matches("[0-9]{7}"));
    }

    // implementacao independente do MOC: valor de cada caractere = codigo ASCII - 48
    private static int calculaDV(final String chaveSemDV) {
        int soma = 0;
        int peso = 2;
        for (int i = chaveSemDV.length() - 1; i >= 0; i--) {
            soma += (chaveSemDV.charAt(i) - 48) * peso;
            peso = peso == 9 ? 2 : peso + 1;
        }
        final int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }
}
