/* Enunciado do exercício:

Multiplicação por quantidade: Peça o preço unitário (inteiro) e a quantidade de unidades (inteiro) e exiba o total
da compra. */
package exercise10;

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
                System.out.println("\nDigite o preço unitário do produto (Número inteiro): ");
                int preco = sc.nextInt();

                System.out.println("\nDigite a quantidade de unidades (Número inteiro): ");
                int quantidade = sc.nextInt();

                if (quantidade <= 0) {
                    System.out.println("\nA quantidade de itens não pode ser negativa ou 0!");
                } else if (preco <= 0) {
                    System.out.println("\nO preço não pode ser negativo ou 0!");
                } else {
                    double total = (double) preco * quantidade;

                    System.out.printf("\nTotal compra: R$ %.2f\n", total);
                    isFuncionando = false;
                }

            } catch (InputMismatchException inputMismatchException) {
                sc.next();
                System.out.println("\nERRO! Você precisa digitar um número inteiro!");
                System.out.println(inputMismatchException.toString());
            }
        }
        sc.close();

    }
}
