/* Enunciado do exercício:

Fatia de código de cupom: Leia um texto de cupom e exiba os 3 primeiros caracteres usando .substring(0, 3) */
package exercise11;

import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Digite o código: ");
            String codigo = sc.nextLine();

            String pedacoCod = codigo.substring(0, 3);

            System.out.println("Primeiros caracteres do código: " + pedacoCod);
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            System.out.println("\nERRO! Não há caracteres suficientes no intervalo do código!");
            System.out.println(stringIndexOutOfBoundsException.toString());
        }
        sc.close();
    }
}
