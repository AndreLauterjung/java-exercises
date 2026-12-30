package exercise13;

/**
 *
 * @author andrelauterjung
 */
public class Copo {

    private int quantidadeAgua;

    public Copo(int quantidadeAgua) {
        setQuantidadeAgua(quantidadeAgua);
    }

    public int getQuantidadeAgua() {
        return this.quantidadeAgua;
    }

    private void setQuantidadeAgua(int quantidadeAgua) {

        if (quantidadeAgua < 0) {
            throw new IllegalArgumentException("A quantidade de água deve ser maior que zero.");
        }

        this.quantidadeAgua = quantidadeAgua;
    }
}
