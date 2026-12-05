/* Enunciado do exercício:

- Crie DescontoInvalidoException.
- Crie aplicarDesconto(double preco, double percentual) exigindo preco >
0 e percentual entre 0 e 50.
- Calcule e retorne o preço final quando válido. */
package exercise28;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            System.out.println("Preço: R$ "+aplicarDesconto(100.0, 10));
            
        } catch (DescontoInvalidoException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n====================================");
            System.out.println("PROGRAMA ENCERRADO!");
            System.out.println("====================================");
        }

    }

    private static double aplicarDesconto(double preco, double percentual) {

        if(preco < 0.0 || preco == 0.0) {
            throw new DescontoInvalidoException("O preço não pode ser negativo ou igual a zero.");
        }
        
        if(percentual < 0.0 || percentual > 50.0) {
            throw new DescontoInvalidoException("O percentual não pode ser negativo ou maior que 50.0 .");
        }
        
        if(percentual == 0.0) {
            return preco;
        }
        
        double novoValor = preco - (preco * (percentual / 100.0));
        return novoValor;
    }
}
