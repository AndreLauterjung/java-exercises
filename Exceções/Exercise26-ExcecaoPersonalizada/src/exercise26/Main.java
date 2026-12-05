/* Enunciado do exercício:

- Crie SenhaFracaException.
- Crie validarSenha(String senha) que lança a exceção se senha == null
ou tiver menos de 8 caracteres.
- Teste no main com senhas curtas e válidas. */
package exercise26;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("Senha válida? " + validarSenha("12345678"));
        } catch (SenhaFracaException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }

    }

    private static boolean validarSenha(String senha) {

        if (senha == null) {
            throw new SenhaFracaException("A senha não pode ser null.");
        } else if (senha.contains(" ")) {
            throw new SenhaFracaException("A senha não pode conter espaços.");
        } else if (senha.length() < 8) {
            throw new SenhaFracaException("A senha deve ter, no mínimo, 8 caracteres.");
        }

        return true;
    }
}
