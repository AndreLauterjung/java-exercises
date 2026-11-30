/* Enunciado do exercício:

Validador de nota

- Crie um método que receba uma double nota.
- Se a nota for menor que 0 ou maior que 10, lance IllegalArgumentException com uma mensagem explicando o
intervalo válido.
- Se estiver válida, exiba a nota.
- No main, chame o método dentro de try-catch e trate a exceção. */

package exercise12;

import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println("Digite uma nota: ");
            double notaUser = sc.nextDouble();
            
            validarNota(notaUser);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Erro: "+e.getMessage());
        }

        sc.close();
    }
    
    
    private static void validarNota(double nota) {
        
        if(nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException("A nota deve estar entre 0.0 e 10.0.");
        }
        
        System.out.println("Nota aluno: "+nota);
    }
}
