package CamadaLinguistica.Normalizacao;

import Excecoes.DicionarioException;

import java.nio.channels.ScatteringByteChannel;
import java.util.List;

public final class ResolutorExpressaoComposta {

    private final List<String> expressao;

    public ResolutorExpressaoComposta(List<String> expressao) {
        if (expressao == null) {
            throw new IllegalArgumentException("O catalogo de expresao nao pode ser nulo.");
        }
        this.expressao = expressao;
    }

    public String resolver(List<String> tokensNormalizados) {
        if (tokensNormalizados == null || tokensNormalizados.isEmpty()) {
            return "";
        }
        try {
            String fraseReconstruida = String.join(" ", tokensNormalizados);
            for (String expressao : this.expressao) {
                if ((fraseReconstruida.contains(expressao))) {
                    return expressao;
                }
            }
            return  fraseReconstruida;
        }catch (Exception e) {
            throw new DicionarioException("Erro ao tentar resolver expressoes composta.", e);
        }
    }
}
