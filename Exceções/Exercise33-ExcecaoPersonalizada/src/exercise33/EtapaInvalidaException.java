package exercise33;

/**
 *
 * @author andrelauterjung
 */
public class EtapaInvalidaException extends RuntimeException {

    public EtapaInvalidaException() {
        super();
    }

    public EtapaInvalidaException(String mensagem) {
        super(mensagem);
    }
}
