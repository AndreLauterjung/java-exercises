/* Enunciado do exercício:

Nome em maiúsculo: Leia uma palavra ou frase e exiba ela toda em letras maiúsculas com .toUpperCase(). */
package exercise08;

import java.lang.NullPointerException;
import java.util.Scanner;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        try {
            
            System.out.println("\nDigite um nome: ");
            String nome = sc.nextLine();

            String nomeMaiusculo = nome.toUpperCase();

            System.out.println("\nNome com letras maiúsculas: " + nomeMaiusculo);
        } catch (NullPointerException nullPointerException) {
            System.out.println("\nERRO! O nome está vazio!");
        }
        sc.close();
        
    }
}
