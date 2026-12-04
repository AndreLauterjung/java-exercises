/* Enunciado do exercício:

Crie a classe IdadeInvalidaException:

- Deve estender RuntimeException.
- Deve ter um construtor que receba String mensagem e chame super(mensagem). 

Crie um método validarIdade(int idade):

- Se idade < 0 ou idade > 120, lance new IdadeInvalidaException("Idade inválida: " + idade).
- Caso contrário, exiba "Idade válida: " + idade.

Teste no main:

- Chame validarIdade(...) dentro de um bloco try-catch (IdadeInvalidaException e) testando pelo menos um valor
válido e um inválido, exibindo e.getMessage() quando falhar.*/
package exercise21;

import exercise21.IdadeInvalidaException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            validarIdade(-1);
        } catch (IdadeInvalidaException e) {
            System.out.println("ERRO! " + e.getMessage());
        }

    }

    private static void validarIdade(int idade) {

        if (idade < 0 || idade > 120) {
            throw new IdadeInvalidaException("Idade inválida: " + idade);
        } else {
            System.out.println("Idade válida: " + idade);
        }
    }
}
