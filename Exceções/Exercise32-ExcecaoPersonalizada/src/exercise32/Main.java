/* Enunciado do exercício:

- Crie DiaSemanaInvalidoException.
- Crie obterTurno(int dia) onde 1 a 5 retorna "Dia útil" e 6 ou 7 retorna
"Fim de semana"; qualquer outro número lança DiaSemanaInvalidoException. */
package exercise32;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println(obterTurno(1));

        } catch (DiaSemanaInvalidoException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }
    }

    private static String obterTurno(int dia) {

        if (dia >= 1 && dia <= 5) {
            return "Dia útil";
        } else if (dia == 6 || dia == 7) {
            return "Fim de semana";
        } else {
            throw new DiaSemanaInvalidoException("Dia da semana inválido: " + dia + ". Informe um número de 1 a 7.");
        }
    }
}
