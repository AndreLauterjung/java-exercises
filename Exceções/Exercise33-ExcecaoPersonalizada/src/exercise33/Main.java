/* Enunciado do exercício:

- Crie EtapaInvalidaException.
- Tenha passoInterno(boolean falhar) lançando EtapaInvalidaException,
executarProcesso(boolean falhar) chamando passoInterno sem catch,
e main capturando a exceção.
- Observe a exceção subindo até o main. */
package exercise33;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            executarProcesso(true);
        } catch (EtapaInvalidaException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static void executarProcesso(boolean falhar) {

        passoInterno(falhar);
    }

    private static void passoInterno(boolean falhar) {

        if (falhar) {
            throw new EtapaInvalidaException("Falha no processo.");
        } else {
            System.out.println("Processo executado.");
        }

    }
}
