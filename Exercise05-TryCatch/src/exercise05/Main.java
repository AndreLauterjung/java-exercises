/* Enunciado do exercício:

Tamanho de um apelido: Peça um nome ou apelido e mostre o caractere da posição 5 (índice 5) usando .charAt(5). */
package exercise05;

import java.lang.StringIndexOutOfBoundsException;
import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Digite um apelido: ");
            String apelido = sc.nextLine();

            System.out.println("Caractere da posição 5: " + apelido.charAt(5));
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            System.out.println("\nNão há nenhum caractere na posição 5!");
            System.out.println(stringIndexOutOfBoundsException.toString());
        }
        sc.close();
    }
}
