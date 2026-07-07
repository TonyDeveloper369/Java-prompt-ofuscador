package Excecoes;

public class TokenizacaoException extends OfuscadorException{

    private static final long serialVersionUID = 1L;

    public TokenizacaoException(){
        super();
    }
    public TokenizacaoException(String message){
        super(message);
    }
    public TokenizacaoException(Throwable cause){
        super(cause);
    }
    public TokenizacaoException(String message, Throwable cause){
        super(message, cause);
    }
}
