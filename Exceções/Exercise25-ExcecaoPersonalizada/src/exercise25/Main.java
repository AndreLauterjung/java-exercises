/* Enunciado do exercício:

- Crie EstoqueInsuficienteException.
- Crie reservarItem(int estoqueAtual, int quantidade) que lança a exceção
se quantidade <= 0 ou quantidade > estoqueAtual.
- Exiba o estoque restante quando der certo e a mensagem de erro
quando falhar. */
package exercise25;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("Estoque restante: " + reservarItem(10, 10));
        } catch (EstoqueInsuficienteException e) {
            System.out.println("ERRO! " + e.getMessage());
        }
        finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static int reservarItem(int estoqueAtual, int quantidade) {

        if (quantidade <= 0) {
            throw new EstoqueInsuficienteException("A quantidade não pode ser negativa ou zero.");
        } else if (quantidade > estoqueAtual) {
            throw new EstoqueInsuficienteException("Não há estoque suficiente.");
        }

        return estoqueAtual - quantidade;
    }
}
