/* Enunciado do exercício:

- Crie TextoVazioException estendendo RuntimeException.
- Crie formatarNome(String nome) que lança a exceção se nome == null
ou nome.trim().isEmpty().
- Capture no main e mostre a mensagem. */
package exercise23;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            formatarNome("        André");
        } catch (TextoVazioException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static void formatarNome(String nome) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new TextoVazioException("ERRO! O nome não pode estar vazio!");
        } else {
            String nomeFormatado = nome.trim();
            System.out.println("\nNome: " + nomeFormatado);
        }
    }
}
