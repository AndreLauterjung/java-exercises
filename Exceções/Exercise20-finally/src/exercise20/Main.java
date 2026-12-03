/* Enunciado do exercício:

- Crie um método buscarCodigo(boolean encontrar) que, dentro de um try:
- se encontrar for true, exibe "Retornando código 42..." e faz return 42;;
- se for false, lança RuntimeException("Código não encontrado.").
- Coloque um finally nesse método exibindo "finally dentro de buscarCodigo rodando antes de sair do método!".
- No main, chame o método com try-catch (capturando RuntimeException) e veja a ordem exata em que tudo
aparece no console. */
package exercise20;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(buscarCodigo(true));
        }
        catch(RuntimeException e) {
            System.out.println("ERRO!");
        }
    }

    private static int buscarCodigo(boolean encontrar) {
        
        try {
            if(encontrar) {
                System.out.println("Retornando código 42...");
                return 42;
            }
            else {
                throw new RuntimeException("\nCódigo não encontrado!");
            }
        }
        finally {
            System.out.println("\nfinally dentro de buscarCodigo rodando antes de sair do método!");
        }
        
    }
}
