package Excecoes;

public class OfuscadorException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public OfuscadorException(){
        super();
    }
    public OfuscadorException(String message){
        super(message);
    }
    public OfuscadorException(Throwable causa){
        super(causa);
    }
    public OfuscadorException(String message, Throwable causa){
        super(message, causa);
    }
}
