/* Enunciado do exercício:

- Use OperacaoCanceladaException.
- Crie um método com try (que lança OperacaoCanceladaException
quando cancelar == true) e finally imprimindo "Limpando estado
temporário...".
- Capture no main e confirme a ordem de saída. */
package exercise34;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            sistema(true);
        }
        catch (OperacaoCanceladaException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static void sistema(boolean cancelar) {

        try {
            if (cancelar == true) {
                throw new OperacaoCanceladaException("Operação cancelada.");
            }
        } finally {
            System.out.println("Limpando estado temporário...");
        }
    }

}
