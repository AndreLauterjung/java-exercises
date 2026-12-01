/* Enunciado do exercício:

- Crie um método que receba int idade.
- Se idade < 0, lance IllegalArgumentException com uma mensagem dizendo que a idade não pode ser negativa.
- Se idade < 18, lance IllegalArgumentException avisando que a entrada é permitida apenas para maiores de 18
anos.
- Se for 18 ou mais, exiba uma mensagem confirmando que a entrada foi liberada.
- No main, chame o método dentro de try-catch (IllegalArgumentException) e exiba e.getMessage(). */
package exercise15;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(verificarIdade(18));

        } catch (IllegalArgumentException e) {
            System.out.println("\nERRO! " + e.getMessage());
        }

    }

    private static String verificarIdade(int idade) {

        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa!");
        } else if (idade < 18) {
            throw new IllegalArgumentException("A entrada é permitida apenas para maiores de 18 anos!");
        }

        return "A entrada foi liberada!";
    }
}
