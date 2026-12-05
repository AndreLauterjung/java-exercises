package exercise27;

/**
 *
 * @author andrelauterjung
 */
public class EmailInvalidoException extends RuntimeException {
    
    public EmailInvalidoException() {
        super();
    }
    
    public EmailInvalidoException(String mensagem) {
        super(mensagem);
    }
}
