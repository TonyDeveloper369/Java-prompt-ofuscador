package CamadaLinguistica.Normalizacao;

import Excecoes.TokenizacaoException;

import java.text.Normalizer;
import java.util.regex.Pattern;

public final class NormalizadorLexico {
    private static final Pattern PADRAO_DIACRITICO = Pattern.compile("\\p{M}+");

    public String normalizar(String entrada){
        if(entrada == null){
            throw new IllegalArgumentException("A entrada para normalizacao nao pode ser nula");
        }
        if (entrada.isBlank()){
            return "";
        }
        try{
            String textoDeComposto = Normalizer.normalize(entrada, Normalizer.Form.NFD);

            String textoSemAcento = PADRAO_DIACRITICO.matcher(textoDeComposto).replaceAll("");

            return textoSemAcento.toLowerCase().trim();
        }catch (Exception e){
            throw new TokenizacaoException("Falha ao normalizar o token: " + entrada, e);
        }
    }
}
