/* Enunciado do exercício:

- Crie SaldoInsuficienteException estendendo RuntimeException.
- Crie sacar(double saldo, double valor) que lança a exceção se valor <=
0 ou valor > saldo; caso contrário, retorna o novo saldo.
- Teste ambos os caminhos no main. */
package exercise24;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.printf("\nNovo saldo: R$ %.2f\n", sacar(1000.0, 10.0));

        } catch (SaldoInsuficienteException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }

    }

    private static double sacar(double saldo, double valor) {

        if (valor <= 0) {
            throw new SaldoInsuficienteException("Não é possível sacar um valor negativo ou igual a zero.");
        } else if (valor > saldo) {
            throw new SaldoInsuficienteException("O valor que deseja sacar é maior que o saldo.");
        }
        return saldo - valor;
    }
}
