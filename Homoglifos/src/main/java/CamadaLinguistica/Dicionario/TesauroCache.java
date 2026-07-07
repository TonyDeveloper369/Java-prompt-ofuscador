package CamadaLinguistica.Dicionario;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class TesauroCache {

    private final ConcurrentHashMap<String, EntradaTesauro> mapaMemoria = new ConcurrentHashMap<>();

    public void armazenar(EntradaTesauro entrada){
        if (entrada != null){
            mapaMemoria.put(entrada.palavraChave().toLowerCase().trim(), entrada);
        }
    }
    public Optional<EntradaTesauro> recuperar(String palavra){
        if (palavra == null || palavra.isBlank()){
            return Optional.empty();
        }
        return Optional.ofNullable(mapaMemoria.get(palavra.toLowerCase().trim()));
    }
    public void limpar(){
        mapaMemoria.clear();
    }
}
