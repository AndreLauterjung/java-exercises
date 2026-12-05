package exercise28;

/**
 *
 * @author andrelauterjung
 */
public class DescontoInvalidoException extends RuntimeException {

    public DescontoInvalidoException() {
        super();
    }

    public DescontoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
