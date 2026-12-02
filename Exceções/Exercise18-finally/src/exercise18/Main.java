/* Enunciado do exercício:

- Declare Scanner sc = new Scanner(System.in); antes do try.
- Dentro do try, peça dois int e mostre a soma deles.
- Trate InputMismatchException no catch.
- No finally, feche o Scanner (sc.close()) e exiba "Scanner fechado no finally.". */
package exercise18;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Digite um número inteiro: ");
            int num1 = sc.nextInt();

            System.out.println("Digite um número inteiro: ");
            int num2 = sc.nextInt();

            int soma = num1 + num2;

            System.out.println("\nSoma dos números inteiros: " + soma);
        } catch (InputMismatchException e) {
            System.out.println("\nERRO! Digite apenas números inteiros válidos.");
        } finally {
            System.out.println("\nScanner fechado no finally.");
            sc.close();
        }

    }
}
