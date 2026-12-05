/* Enunciado do exercício:

- Crie a exceção unchecked com construtor (String mensagem).
- Valide avaliarNota(double nota) para aceitar apenas valores entre 0.0 e 10.0.
- No main, teste com nota válida e inválida exibindo e.getMessage(). */
package exercise22;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            avaliarNota(10.0);
        } catch (NotaInvalidaException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }

    }

    private static void avaliarNota(double nota) {

        if (nota < 0.0 || nota > 10.0) {
            throw new NotaInvalidaException("ERRO! A nota tem que estar entre 0.0 e 10.0.");
        } else {
            System.out.println("Nota válida!");
        }
    }
}
