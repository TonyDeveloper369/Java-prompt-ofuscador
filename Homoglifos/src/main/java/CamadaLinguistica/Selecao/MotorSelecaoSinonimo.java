package CamadaLinguistica.Selecao;

import Excecoes.OfuscadorException;

import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

public final class MotorSelecaoSinonimo {

    private final RandomGenerator geradorAleatorio;

    public MotorSelecaoSinonimo() {
        this.geradorAleatorio = RandomGeneratorFactory.getDefault().create();
    }
    public String selecionarMelhorSinonimo(String palavraOriginal, List<String> sinonimosDisponiveis) {
        if (palavraOriginal == null || palavraOriginal.isBlank()) {
            throw new IllegalArgumentException("A palavra original e invalida para selecao");
        }
        if (sinonimosDisponiveis == null || sinonimosDisponiveis.isEmpty()) {
            return palavraOriginal;
        }
        try{
            int indiceEscolhido = geradorAleatorio.nextInt(sinonimosDisponiveis.size());
            return sinonimosDisponiveis.get(indiceEscolhido);
        }catch(Exception e){
            throw new OfuscadorException("Falha a roleta de selecao de sinonimos para: " + palavraOriginal, e);
        }
    }
}
