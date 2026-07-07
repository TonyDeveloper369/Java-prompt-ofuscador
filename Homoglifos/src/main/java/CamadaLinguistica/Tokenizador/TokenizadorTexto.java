package CamadaLinguistica.Tokenizador;

import Excecoes.TokenizacaoException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TokenizadorTexto {

    private static final Pattern PADRAO_TOKEN = Pattern.compile(
            "(?<PALAVRA>\\p{L}+)|" +
                    "(?<NUMERO>\\p{N}+)|" +
                    "(?<ESPACO>[\\s\\p{Z}]+)|" +
                    "(?<PONTUACAO>\\p{P}+)|" +
                    "(?<DESCONHECIDO>.)"
    );

    public List<Token> tokenize(String texto) throws TokenizacaoException {
        if (texto == null) {
            throw new TokenizacaoException("Impossivel Tokenizar uma cadeia de texto nula");
        }

        if (texto.isBlank()) {
            return List.of();
        }

        List<Token> tokens = new ArrayList<>();

        try {
            Matcher matcher = PADRAO_TOKEN.matcher(texto);

            while (matcher.find()) {
                TipoToken tipoToken = determinarTipo(matcher);
                String valor = matcher.group();
                int posicaoInicial = matcher.start();
                int posicaoFinal = matcher.end();
                tokens.add(new Token(valor, tipoToken, posicaoInicial, posicaoFinal));
            }

            return List.copyOf(tokens);

        } catch (Exception e) {
            throw new TokenizacaoException("Falha critica de varredura durante a analise lexica", e);
        }
    }

    private TipoToken determinarTipo(Matcher matcher) {
        if (matcher.group("PALAVRA") != null) return TipoToken.PALAVRA;
        if (matcher.group("NUMERO") != null) return TipoToken.NUMERO;
        if (matcher.group("ESPACO") != null) return TipoToken.ESPACO_EM_BRANCO;
        if (matcher.group("PONTUACAO") != null) return TipoToken.PONTUACAO;

        return TipoToken.DESCONHECIDO;
    }
}