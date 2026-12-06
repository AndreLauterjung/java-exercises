/* Enunciado do exercício:

- Crie TransferenciaInvalidaException.
- Crie transferir(String origem, String destino, double valor) lançando a
exceção se origem for igual a destino ou se valor <= 0.
- Teste os cenários no main. */
package exercise31;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            transferir("Brasil", "Grécia", 2000.0);
        } catch (TransferenciaInvalidaException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static void transferir(String origem, String destino, double valor) {

        if (origem == null || destino == null) {
            throw new TransferenciaInvalidaException("Um ou mais campos são null.");
        }
        if (origem.trim().isEmpty() || destino.trim().isEmpty()) {
            throw new TransferenciaInvalidaException("Um ou mais campos estão vazios.");
        } else if (origem.trim().equalsIgnoreCase(destino.trim())) {
            throw new TransferenciaInvalidaException("O local de origem é o mesmo de destino.");
        } else if (valor <= 0.0) {
            throw new TransferenciaInvalidaException("O valor não pode ser negativo ou igual a R$ 0,00");
        } else {
            System.out.println("Destino transferido!");
            System.out.println("Origem: " + origem);
            System.out.println("Destino: " + destino);
            System.out.printf("Valor: R$ %.2f\n", valor);
        }

    }
}
