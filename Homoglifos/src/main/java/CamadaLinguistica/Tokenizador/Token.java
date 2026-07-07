package CamadaLinguistica.Tokenizador;

import java.util.Objects;

public record Token(String valor, TipoToken tipoToken, int posicaoInicial, int posicaoFinal) {
    public Token{
        Objects.requireNonNull(valor, "O valor do token nao pode ser nulo.");
        Objects.requireNonNull(tipoToken, "O tipo token nao pode ser nulo.");

        if(posicaoInicial < 0 ) {
            throw new IllegalArgumentException("A pposicao inicial nao pode ser negativo.");
        }
        if(posicaoFinal < posicaoInicial ) {
            throw new IllegalArgumentException("A posicao final nao pode ser menor que a inicial.");
        }
    }
}
