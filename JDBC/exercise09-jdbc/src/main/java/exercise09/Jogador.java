package exercise09;

/**
 *
 * @author andrelauterjung
 */
import java.lang.IllegalArgumentException;

public class Jogador {

    private String nick;
    private int nivel;

    public Jogador(String nick, int nivel) {
        setNick(nick);
        setNivel(nivel);
    }

    public String getNick() {
        return this.nick;
    }

    private void setNick(String nick) {
        if (nick == null || nick.isBlank()) {
            throw new IllegalArgumentException("O nick não pode ser null, vazio ou em branco!");
        }
        this.nick = nick;

    }

    public int getNivel() {
        return this.nivel;
    }

    private void setNivel(int nivel) {
        if (nivel <= 0) {
            throw new IllegalArgumentException("O nível não pode ser negativo!");
        }
        this.nivel = nivel;

    }
}
