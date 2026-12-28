package exercise10;

/**
 *
 * @author andrelauterjung
 */
public class Musica {

    private String titulo;
    private String artista;

    public Musica(String titulo, String artista) {
        setTitulo(titulo);
        setArtista(artista);
    }

    public String getTitulo() {
        return titulo;
    }

    private void setTitulo(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O título da música não pode ser null ou vazio!");
        }

        this.titulo = nome;
    }

    public String getArtista() {
        return artista;
    }

    private void setArtista(String artista) {
        if (artista == null || artista.isEmpty()) {
            throw new IllegalArgumentException("O nome do artista não pode ser null ou vazio!");
        }
        this.artista = artista;
    }

}
