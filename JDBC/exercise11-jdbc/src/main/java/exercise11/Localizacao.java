package exercise11;

/**
 *
 * @author andrelauterjung
 */
public class Localizacao {

    private String nome;
    private String uf;

    public Localizacao(String nome, String uf) {
        setNome(nome);
        setUf(uf);

    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome da cidade não pode ser nulo ou estar vazio.");
        }
        this.nome = nome;
    }

    public String getUf() {
        return uf;
    }

    private void setUf(String uf) {
        if (uf == null || uf.isBlank()) {
            throw new IllegalArgumentException("A siga UF não pode ser nulo ou estar vazio.");
        } else if (uf.trim().length() != 2) {
            throw new IllegalArgumentException("A sigla UF não pode ter mais de dois caracteres.");
        }
        this.uf = uf;
    }

}
