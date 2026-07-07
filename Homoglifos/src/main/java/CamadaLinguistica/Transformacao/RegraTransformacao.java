package CamadaLinguistica.Transformacao;

import Excecoes.OfuscadorException;

public sealed interface RegraTransformacao permits AplicadorVozPassiva, SeletorJargao, AplicadorPadraoSintatico {

    String aplicar(String textoNormalizado) throws OfuscadorException;

}
