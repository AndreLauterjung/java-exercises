/* Enunciado do exercício:

Média de duas notas: Peça duas notas inteiras, calcule a média e exiba na tela. */
package exercise06;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean isFuncionando = true;

        while (isFuncionando) {
            try {
                System.out.println("\nDigite a primeira nota: ");
                int nota1 = sc.nextInt();

                System.out.println("\nDigite a segunda nota: ");
                int nota2 = sc.nextInt();

                System.out.println("\nMédia: " + (nota1 + nota2) / 2.0);

                isFuncionando = false;
            } catch (InputMismatchException inputMismatchException) {
                sc.next();
                System.out.println("\nVocê precisa digitar um número inteiro!");
                System.out.println(inputMismatchException.toString());

            }
        }
        sc.close();
    }
}
