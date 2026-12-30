package exercise14;

/**
 *
 * @author andrelauterjung
 */
public class Video {

    private String titulo;
    private String url;

    public Video(String titulo, String url) {
        setTitulo(titulo);
        setUrl(url);
    }

    public String getTitulo() {
        return titulo;
    }

    private void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título não pode ser nulo ou vazio.");
        }
        String tituloFormatado = titulo.trim();
        this.titulo = tituloFormatado;

    }

    public String getUrl() {
        return url;
    }

    private void setUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("A url não pode ser nula ou vazia.");
        }

        String urlFormatada = url.trim();
        if (urlFormatada.startsWith("https://")) {

            this.url = urlFormatada;
        } else {
            throw new IllegalArgumentException("url inválida.");
        }

    }

}
