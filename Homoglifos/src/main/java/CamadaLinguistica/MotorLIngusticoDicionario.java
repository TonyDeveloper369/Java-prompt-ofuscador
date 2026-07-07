package CamadaLinguistica;

import CamadaLinguistica.Dicionario.DicionarioTesauro;
import CamadaLinguistica.Dicionario.EntradaTesauro;
import CamadaLinguistica.Dicionario.Sinonimo;
import CamadaLinguistica.Normalizacao.NormalizadorLexico;
import CamadaLinguistica.Selecao.MotorSelecaoSinonimo;
import CamadaLinguistica.Tokenizador.TipoToken;
import CamadaLinguistica.Tokenizador.Token;
import CamadaLinguistica.Tokenizador.TokenizadorTexto;
import Excecoes.OfuscadorException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MotorLIngusticoDicionario {
    private final TokenizadorTexto tokenizadorTexto;
    private final NormalizadorLexico normalizadorLexico;
    private final DicionarioTesauro dicionarioTesauro;
    private final MotorSelecaoSinonimo motorSelecaoSinonimo;

    public MotorLIngusticoDicionario() {
        this.tokenizadorTexto = new TokenizadorTexto();
        this.normalizadorLexico = new NormalizadorLexico();
        this.dicionarioTesauro = new DicionarioTesauro();
        this.motorSelecaoSinonimo = new MotorSelecaoSinonimo();
    }
    public MotorLIngusticoDicionario(TokenizadorTexto tokenizadorTexto,
                                     NormalizadorLexico normalizadorLexico,
                                     DicionarioTesauro dicionarioTesauro,
                                     MotorSelecaoSinonimo motorSelecaoSinonimo) {
        this.tokenizadorTexto = tokenizadorTexto;
        this.normalizadorLexico = normalizadorLexico;
        this.dicionarioTesauro = dicionarioTesauro;
        this.motorSelecaoSinonimo = motorSelecaoSinonimo;
    }
    public String reescrever(String textoOriginal) throws OfuscadorException {
        if(textoOriginal == null || textoOriginal.isBlank()){
            return "";
        }
        try {
            List<Token> Tokens = tokenizadorTexto.tokenize(textoOriginal);
            StringBuilder textoOfuscador = new StringBuilder();

            for (Token token : Tokens) {
                if (token.tipoToken() == TipoToken.PALAVRA){
                    textoOfuscador.append(processarPalavra(token.valor()));
                }else {
                    textoOfuscador.append(token.valor());
                }
            }
            return textoOfuscador.toString();
        }catch (Exception e){
            throw new OfuscadorException("Falha catastrofica durante a reescrrita na camada lingustica", e);
        }
    }
    private String processarPalavra(String palavraOriginal){
        String palavraNormalizada = normalizadorLexico.normalizar(palavraOriginal);
        Optional<EntradaTesauro> entradaTesauroOptional = dicionarioTesauro.buscarEntradaTesauro(palavraNormalizada);

        if(entradaTesauroOptional.isPresent()){
            EntradaTesauro entradaTesauro = entradaTesauroOptional.get();
            List<String> termosDisponiveis = entradaTesauro.sinonimos().stream().map(Sinonimo::termo).collect(Collectors.toList());

            return motorSelecaoSinonimo.selecionarMelhorSinonimo(palavraOriginal, termosDisponiveis);
        }
        return palavraOriginal;
    }
}
