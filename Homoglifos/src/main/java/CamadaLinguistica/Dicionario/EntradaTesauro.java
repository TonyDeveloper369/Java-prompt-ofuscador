package CamadaLinguistica.Dicionario;

import java.util.List;
import java.util.Objects;

public record EntradaTesauro(String palavraChave, List<Sinonimo> sinonimos) {

    public EntradaTesauro {
        Objects.requireNonNull(palavraChave, "O palavraChave nao pode ser nulo");
        Objects.requireNonNull(sinonimos, "O sinonimos nao pode ser nulo");
        sinonimos = List.copyOf(sinonimos);
    }
}
