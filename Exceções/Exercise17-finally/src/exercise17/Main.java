/* Enunciado do exercício:

- Crie um método processarPasso(boolean falhar) que exibe "Iniciando processamento...".
- Se falhar for true, lance IllegalArgumentException("Falha simulada no meio do processo!").
- Se for false, exiba "Processamento concluído com sucesso!".
- Chame esse método dentro de um try-catch-finally no main, tratando IllegalArgumentException no catch e
exibindo "Encerrando etapa..." no finally. */
package exercise17;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            processarPasso(false);
        } catch (IllegalArgumentException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("Encerrando etapa...");
        }

    }

    private static void processarPasso(boolean falhar) {
        System.out.println("Iniciando processamento...");

        if (falhar) {
            throw new IllegalArgumentException("Falha simulada no meio do processo!");
        }
    }
}
