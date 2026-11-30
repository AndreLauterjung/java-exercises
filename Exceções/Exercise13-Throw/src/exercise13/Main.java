/* Enunciado do exercício:

- Crie um método que receba dois números (int dividendo, int divisor).
- Se divisor == 0, lance IllegalArgumentException avisando que não é possível dividir por zero.
- Caso contrário, mostre o resultado da divisão.
- No main, teste chamando dentro de try-catch. */

package exercise13;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        
        try {
            dividir(10, 0);
        }
        catch(IllegalArgumentException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
    }

    private static void dividir(int dividendo, int divisor) {
        
        if(divisor == 0) {
            
            throw new IllegalArgumentException("Não é possível dividir por 0!");
        }
        else if(divisor < 0 || dividendo < 0) {
            throw new IllegalArgumentException("Não é possível utilizar número negativo na conta!!");
        }
        
        System.out.println("Resultado da divisão: "+(double) dividendo/divisor);
    }
}
