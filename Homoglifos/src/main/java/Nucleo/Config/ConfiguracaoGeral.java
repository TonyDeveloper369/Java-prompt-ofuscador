package Nucleo.Config;

import Excecoes.ConfiguracaoInvalidaException;

import javax.naming.ConfigurationException;
import java.util.Objects;

public record ConfiguracaoGeral(
        PerfilOfuscacao perfilOfuscacao,
        NivelJargao nivelJargao,
        EstrategiaOfuscacao estrategiaOfuscacao,
        long semente,
        double probabilidadeSubstituicao,
        int limiteDeBloco,
        int tentativasMaximas,
        int limiarLegibilidade
) {
    public ConfiguracaoGeral{
        try {
            Objects.requireNonNull(perfilOfuscacao, "O perfil de ofuscacao nao pode ser nulo.");
            Objects.requireNonNull(nivelJargao,"O nivel de jargao nao pode ser nulo.");
            Objects.requireNonNull(estrategiaOfuscacao, "A Estrategia de ofuscacao nao pode ser nula.");
        }catch (NullPointerException e){
            throw new ConfiguracaoInvalidaException(e.getMessage(), e);
        }

        if (probabilidadeSubstituicao < 0.0 || probabilidadeSubstituicao > 1.0) {
            throw new ConfiguracaoInvalidaException("A Probabilidade de substituicao deve estar entre 0.0 e 1.0. Valor informado: " +
                    probabilidadeSubstituicao);
        }
        if (limiteDeBloco <= 0) {
            throw new ConfiguracaoInvalidaException("O limite do tamanho do bloco injetado deve ser maior que zero. Valor informado: "
            + limiteDeBloco);
        }
        if (tentativasMaximas <= 0) {
            throw new ConfiguracaoInvalidaException("O numero de tentativa maximas para o calculo adaptativo deve ser maior que zero. Valor informado: "
            + tentativasMaximas);
        }
        if (limiarLegibilidade < 0 || limiarLegibilidade > 100) {
            throw new ConfiguracaoInvalidaException("O limiar de legibilidade aceitavel deve estar entre 0 e 100. Valor informado: "
            + limiarLegibilidade);
        }
}
public static ConfiguracaoGeral carregarPadrao(){
        return new ConfiguracaoGeral(
                PerfilOfuscacao.PADRAO,
                NivelJargao.MEDIO,
                EstrategiaOfuscacao.ALEATORIA,
                1337L, 0.45, 4,5,60
        );
     }

}
