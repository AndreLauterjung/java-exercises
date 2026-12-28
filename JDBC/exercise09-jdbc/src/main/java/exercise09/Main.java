/* Enunciado do exercício:

Apelido de jogo

Tabela jogadores (id, nick, nivel).
Insira 1 jogador no nível 1. */

package exercise09;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise09_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO jogadores (nick, nivel) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Jogador jogador1 = new Jogador("FERREIRA", 1);

            stmt.setString(1, jogador1.getNick());
            stmt.setInt(2, jogador1.getNivel());
            stmt.executeUpdate();

            System.out.println("\nDados adicionados no banco de dados!");

        } catch (SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n=========================");
            System.out.println("Programa encerrado!");
            System.out.println("=========================");
        }

    }
}
