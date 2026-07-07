package CamadaLinguistica.Transformacao;

import Excecoes.OfuscadorException;
import CamadaLinguistica.Transformacao.RegraTransformacao;
import CamadaLinguistica.Transformacao.PadraoSintatico;

public final class AplicadorPadraoSintatico implements RegraTransformacao {

    private final PadraoSintatico padraoEscolhido;

    public AplicadorPadraoSintatico(PadraoSintatico padraoEscolhido) {
        if (padraoEscolhido == null) {
            throw new IllegalArgumentException("O padrão sintático deve ser fornecido.");
        }
        this.padraoEscolhido = padraoEscolhido;
    }

    @Override
    public String aplicar(String texto) throws OfuscadorException {
        if (texto == null || texto.isBlank()) return texto;

        try {
            return switch (padraoEscolhido) {
                case INVERSAO_SIMPLES -> inverterPartesSimples(texto);
                case ESTRUTURA_FORMAL -> aplicarFormalidade(texto);
                default -> throw new UnsupportedOperationException("Padrao nao mapeado: " + padraoEscolhido);
            };
        } catch (Exception e) {
            throw new OfuscadorException("Falha ao aplicar padrao sintatico: " + padraoEscolhido, e);
        }
    }

    private String inverterPartesSimples(String texto) {
        String[] partes = texto.split(",");

        if (partes.length == 2) {
            String parte1 = partes[0].trim();
            String parte2 = partes[1].trim();

            String pontuacaoFinal = "";
            if (parte2.matches(".*[.!?]$")) {
                pontuacaoFinal = parte2.substring(parte2.length() - 1);
                parte2 = parte2.substring(0, parte2.length() - 1);
            }
            return parte2 + ", " + parte1 + pontuacaoFinal;
        }
        return texto;
    }

    private String aplicarFormalidade(String texto) {
        return texto;
    }
}
