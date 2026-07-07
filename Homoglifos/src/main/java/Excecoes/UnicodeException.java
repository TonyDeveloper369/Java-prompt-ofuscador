package Excecoes;

public class UnicodeException  extends OfuscadorException{

    private static final long serialVersionUID = 1L;

    public UnicodeException(){
        super();
    }
    public UnicodeException(String message){
        super(message);
    }
    public UnicodeException(Throwable cause){
        super(cause);
    }
    public UnicodeException(String message, Throwable cause){
        super(message, cause);
    }
}
