package CamadaLinguistica.Transformacao;

import CamadaLinguistica.Transformacao.RegraTransformacao;
import Excecoes.OfuscadorException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SeletorJargao implements RegraTransformacao {

    private final Map<String, String> dicionarioJargoes;

    public SeletorJargao(Map<String, String> dicionarioJargoes) {
        if (dicionarioJargoes == null) {
            throw new IllegalArgumentException("O dicionário de jargoes nao pode ser nulo.");
        }
        this.dicionarioJargoes = Map.copyOf(dicionarioJargoes);
    }

    @Override
    public String aplicar(String texto) throws OfuscadorException {
        if (texto == null || texto.isBlank()) return texto;

        try {
            String textoTransformado = texto;

            for (Map.Entry<String, String> entrada : dicionarioJargoes.entrySet()) {

                String regexSubstituicao = "(?Ui)\\b" + Pattern.quote(entrada.getKey()) + "\\b";
                String valorSeguro = Matcher.quoteReplacement(entrada.getValue());

                textoTransformado = textoTransformado.replaceAll(regexSubstituicao, valorSeguro);
            }
            return textoTransformado;

        } catch (Exception e) {
            throw new OfuscadorException("Erro ao processar injecao de jargoes no texto.", e);
        }
    }
}
