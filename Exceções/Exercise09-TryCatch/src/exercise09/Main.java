/* Enuciado do exercício:

Busca em array de notas: Crie um array com 3 notas e peça o índice de qual nota o usuário quer consultar. */
package exercise09;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        boolean isFuncionando = true;
        Scanner sc = new Scanner(System.in);
        double[] notas = {10.0, 8.0, 7.2};
        
        while (isFuncionando) {
            try {

                System.out.println("\nDigite o índice da nota que você quer consultar: ");
                int indice = sc.nextInt();

                System.out.println("\nNota: " + notas[indice]);
                
                isFuncionando = false;
                
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                System.out.println("\nNão há notas na posição digitada!");
                System.out.println(arrayIndexOutOfBoundsException.toString());
            }
            catch (InputMismatchException inputMismatchException) {
                sc.next();
                System.out.println("\nVocê não pode digitar uma letra!");
                System.out.println(inputMismatchException.toString());
            }
        }
        sc.close();
    }
}
