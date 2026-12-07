/* Enunciado do exercício:

- Crie NumeroTextoInvalidoException.
- Crie converterParaInteiro(String texto) usando try { return Integer.parseInt(texto); }
catch (NumberFormatException e) { throw new NumeroTextoInvalidoException("Valor não é um inteiro
válido: " + texto); }.
- Teste no main com "42" e "abc". */
package exercise36;

import java.lang.NumberFormatException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(converterParaInteiro("asb"));
        } catch (NumeroTextoInvalidoException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static int converterParaInteiro(String texto) {

        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new NumeroTextoInvalidoException("Valor não é um inteiro válido: " + texto);
        }
    }
}
