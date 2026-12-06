package exercise30;

/**
 *
 * @author andrelauterjung
 */
public class UsuarioNaoEncontradoException extends RuntimeException {

    public UsuarioNaoEncontradoException() {
        super();
    }

    public UsuarioNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
