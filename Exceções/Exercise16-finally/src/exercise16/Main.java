/* Enunciado do exercício:

- No main, crie um bloco try-catch-finally que lê um número inteiro com Scanner (ex.: sc.nextInt()).
- No try, exiba "Número digitado: " + numero e depois "Fim do try".
- No catch (InputMismatchException e), exiba "Erro: você não digitou um número inteiro válido.".
- No finally, exiba "Bloco finally executado!".
- Teste rodando uma vez com um número válido e outra vez digitando texto para comparar a ordem das
mensagens. */

package exercise16;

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
            int num = sc.nextInt();
            
            System.out.println("Número digitado: "+num+". Fim do try!");
        } 
        catch (InputMismatchException e) {
            System.out.println("ERRO! Você não digitou um número inteiro válido.");
        }
        finally {
            System.out.println("Bloco finally executado!");
            sc.close();
        }
    }
}
