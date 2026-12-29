/* Enunciado do exercício:

Cidade favorita

Tabela cidades (id, nome, uf).
Insira 1 cidade e sigla de estado. */
package exercise11;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise11_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO cidades (nome, uf) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Localizacao cidade = new Localizacao("Formosa", "GO");

            stmt.setString(1, cidade.getNome());
            stmt.setString(2, cidade.getUf());
            stmt.executeUpdate();

            System.out.println("Informações adicionadas no banco de dados!");
        } catch (SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
