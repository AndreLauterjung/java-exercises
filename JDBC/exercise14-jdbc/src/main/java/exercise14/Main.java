/* Enunciado do exercício:

Link salvo

Tabela favoritos (id, titulo, url).
Insira 1 endereço. */
package exercise14;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise14_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO favoritos (titulo, url) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Video video1 = new Video("Video 1", "https://video1");

            stmt.setString(1, video1.getTitulo());
            stmt.setString(2, video1.getUrl());
            stmt.executeUpdate();

            System.out.println("\nInformações adicionadas no banco de dados.");

        } catch (IllegalArgumentException | SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
