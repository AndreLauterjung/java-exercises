package exercise18;

/**
 *
 * @author andrelauterjung
 */
public class Mensagem {

    private String mensagem;

    public Mensagem(String mensagem) {
        setMensagem(mensagem);
    }

    public String getMensagem() {
        return mensagem;
    }

    private void setMensagem(String mensagem) {
        if (mensagem == null || mensagem.isBlank()) {
            throw new IllegalArgumentException("A mensagem não pode ser nula ou vazia.");
        }
        this.mensagem = mensagem;
    }

}
