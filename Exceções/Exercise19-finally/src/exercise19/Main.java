/* Enunciado do exercício:

- Crie um método dividirInteiros(int a, int b) que lança IllegalArgumentException("Divisor não pode ser zero.")
se b == 0, ou retorna a / b caso contrário.
- No main, chame o método dentro de try-catch-finally, exibindo o resultado se der certo, a mensagem de erro no
catch e "Operação finalizada." no finally. */
package exercise19;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(dividirInteiros(2, 1));

        } catch (IllegalArgumentException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("Operação finalizada.");
        }
    }

    private static int dividirInteiros(int a, int b) {

        if (b == 0) {
            throw new IllegalArgumentException("Divisor não pode ser zero.");
        } else if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Nenhum dos números pode ser negativo!");
        }

        return a / b;
    }
}
