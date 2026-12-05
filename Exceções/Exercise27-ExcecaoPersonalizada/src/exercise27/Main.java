/* Enunciado do exercício:

- Crie EmailInvalidoException.
- Crie validarEmail(String email) exigindo texto não nulo, contendo "@" e
"." após o "@".
- Capture e imprima a mensagem no main. */
package exercise27;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            validarEmail("asdfgmail.com");
        } catch (EmailInvalidoException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }

    }

    private static void validarEmail(String email) {

        if (email == null) {
            throw new EmailInvalidoException("O e-mail não pode ser null.");
        }

        if (email.contains(" ")) {
            throw new EmailInvalidoException("O e-mail não pode conter espaços.");
        }
        int posicaoArroba = email.indexOf("@");
        int posicaoPonto = email.indexOf(".", posicaoArroba + 1);

        if (posicaoArroba <= 0 || posicaoPonto <= posicaoArroba + 1) {

            throw new EmailInvalidoException("O e-mail precisa ter @ e . após o @");

        } else {
            System.out.println("e-mail válido!");
        }
    }
}
