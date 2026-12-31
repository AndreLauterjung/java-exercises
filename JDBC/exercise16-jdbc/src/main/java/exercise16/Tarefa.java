package exercise16;

/**
 *
 * @author andrelauterjung
 */
public class Tarefa {

    private String descricao;
    private boolean feita;

    public Tarefa(String descricao, boolean feita) {
        setDescricao(descricao);
        setFeita(feita);
    }

    public String getDescricao() {
        return descricao;
    }

    private void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição da tarefa não pode ser null ou estar vazia.");
        }

        this.descricao = descricao.trim();
    }

    public boolean isFeita() {
        return feita;
    }

    private void setFeita(boolean feita) {
        this.feita = feita;
    }

}
