/* Enunciado do exercício:

- Crie CapacidadeMaximaException.
- Crie entrarNaSala(int ocupacaoAtual, int capacidadeMaxima) que lança
a exceção se ocupacaoAtual >= capacidadeMaxima.
- Teste no main simulando sala cheia e com vaga. */
package exercise29;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            entrarNaSala(31, 31);
        } catch (CapacidadeMaximaException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static void entrarNaSala(int ocupacaoAtual, int capacidadeMaxima) {

        if (ocupacaoAtual >= capacidadeMaxima) {
            throw new CapacidadeMaximaException("A capacidade máxima foi atingida.");
        }

        System.out.println("Entrou na sala.");
    }
}
