package CamadaLinguistica.Dicionario;

import Excecoes.DicionarioException;

import java.util.List;
import java.util.Optional;

public class DicionarioTesauro {
    private final TesauroCache cache;
    private final TesauroLoader loader;

    public DicionarioTesauro() {
        this.cache = new TesauroCache();
        this.loader = new TesauroLoader();
        inicializarDicionario();
    }
    private void inicializarDicionario() {
        try{
            List<EntradaTesauro> dados = loader.carregarDadosLinguisticos();
            dados.forEach(cache::armazenar);
        }catch (DicionarioException e) {
            System.err.println("Aviso: Inicializacao lexical operando em modo reduzido. Causa: " + e.getMessage());
        }
    }
    public Optional<EntradaTesauro> buscarEntradaTesauro(String palavra) {
        return cache.recuperar(palavra);
    }
}
