/* Enunciado do exercício:

Divisão de conta: Peça o valor total da conta (inteiro) e em quantas pessoas será dividida, mostrando quanto cada
um paga. */
package exercise07;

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
                System.out.println("\nDigite o total da conta (número inteiro): ");
                int totalConta = sc.nextInt();

                System.out.println("\nDigite a quantidade de pessoas: ");
                int qtdPessoas = sc.nextInt();

                if (qtdPessoas <= 0) {
                    System.out.println("\nERRO! O número de pessoas não pode ser negativo ou 0!");
                }
                else if (totalConta <= 0) {
                    System.out.println("\nERRO! O valor da conta não pode ser negativo ou 0!");
                }
                else {

                    System.out.printf("\nCada pessoa pagará: R$ %.2f\n", (double) totalConta / qtdPessoas);

                    isFuncionando = false;
                }

            } catch (InputMismatchException inputMismatchException) {
                sc.next();
                System.out.println("\nVocê precisa digitar um número inteiro!");
                System.out.println(inputMismatchException.toString());
            }
        }
        sc.close();
    }
}
