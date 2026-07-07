package CamadaLinguistica.Transformacao;

import Excecoes.OfuscadorException;

public final class AplicadorVozPassiva implements RegraTransformacao {

    @Override
    public String aplicar(String textoNormalizado) throws OfuscadorException {
        validarEntrada(textoNormalizado);

        try {
            return textoNormalizado;
        }catch (Exception e){
            throw new OfuscadorException("Falha ao tentar aplicar transformacao para voz passiva", e);
        }
    }
    private void validarEntrada(String textoNormalizado) throws OfuscadorException {
        if (textoNormalizado == null || textoNormalizado.isBlank()) {
            throw new IllegalArgumentException("O texto base para transformacao mao pode estar vazio");
        }
    }
}
