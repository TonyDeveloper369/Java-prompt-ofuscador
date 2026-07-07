package Excecoes;

public class DicionarioException extends OfuscadorException{

    public static final long serialVersionUID = 1L;

    public DicionarioException(){
        super();
    }
    public DicionarioException(String message){
        super(message);
    }
    public DicionarioException(Throwable cause){
        super(cause);
    }
    public DicionarioException(String message, Throwable cause){
        super(message, cause);
    }
}
