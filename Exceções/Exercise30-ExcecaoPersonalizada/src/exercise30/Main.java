/* Enunciado do exercício:

- Crie UsuarioNaoEncontradoException.
- Crie buscarUsuarioPorId(int id) que retorna "André" apenas para id == 1
e lança UsuarioNaoEncontradoException para qualquer outro id.
- Capture no main e trate a ausência do usuário. */
package exercise30;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(buscarUsuarioPorId(1));

        } catch (UsuarioNaoEncontradoException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static String buscarUsuarioPorId(int id) {

        if (id == 1) {
            return "André";
        } else if (id <= 0) {
            throw new UsuarioNaoEncontradoException("Id inválido.");
        } else {
            throw new UsuarioNaoEncontradoException("Usuário não encontrado.");
        }
    }
}
