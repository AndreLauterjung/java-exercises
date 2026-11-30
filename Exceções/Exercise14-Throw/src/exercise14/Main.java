/* Enunciado do exercício:

- Crie um método que receba uma String usuario.
- Se o texto estiver vazio ou tiver menos de 3 caracteres (usuario.trim().length() < 3), lance
IllegalArgumentException com uma mensagem clara.
- Se for válido, exiba uma mensagem de boas-vindas com o nome.
- No main, chame dentro de try-catch. */

package exercise14;

/**
 *
 * @author andrelauterjung
 */
public class Main {
    
    public static void main(String[] args) {
        
        try {
            verificarNome("");
        }
        catch (IllegalArgumentException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
    }
    
    
    private static void verificarNome(String nome) {
        
        if(nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Não foi digitado nome!");
        }
        else if(nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome é curto demais!");
        }

        
        System.out.println("Boas vindas, "+nome+" !");
    }
}
