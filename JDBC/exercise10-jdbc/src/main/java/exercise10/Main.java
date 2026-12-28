/* Enunciado do exercício:

Música da vez

Tabela musicas (id, titulo, banda)
Insira 1 faixa. */
package exercise10;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise10_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO musicas (titulo, artista) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            Musica musica = new Musica("On A Plain", "Nirvana");

            stmt.setString(1, musica.getTitulo());
            stmt.setString(2, musica.getArtista());
            stmt.executeUpdate();

            System.out.println("\nMúsica adicionada no banco de dados!");

        } catch (SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n===========================");
            System.out.println("Programa encerrado!");
            System.out.println("===========================");
        }

    }
}
