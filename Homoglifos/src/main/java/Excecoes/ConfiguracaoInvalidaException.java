package Excecoes;

public class ConfiguracaoInvalidaException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public ConfiguracaoInvalidaException(){
        super();
    }
    public ConfiguracaoInvalidaException(String message){
        super(message);
    }
    public ConfiguracaoInvalidaException(Throwable cause){
        super(cause);
    }
    public ConfiguracaoInvalidaException(String message, Throwable cause){
        super(message, cause);
    }
}
