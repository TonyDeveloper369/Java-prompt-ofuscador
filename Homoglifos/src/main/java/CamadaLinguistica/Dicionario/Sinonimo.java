package CamadaLinguistica.Dicionario;

import java.util.Objects;

public record Sinonimo(String termo, CategoriaSematica categoriaSematica) {

    public Sinonimo {
        Objects.requireNonNull(termo, "O termo do sinonimo nao pode ser nulo");
        Objects.requireNonNull(categoriaSematica, "O categoriaSematica nao pode ser nulo");
    }
}
