/* Enunciado do exercício:

Mensagem de Ano Novo

Tabela mensagens (id, texto).
Insira 1 mensagem simples de Ano Novo no banco via JDBC com PreparedStatement e executeUpdate. */
package exercise17;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise17_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO mensagens (mensagem) VALUES (?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Mensagem mensagem1 = new Mensagem("Feliz 2027!");

            stmt.setString(1, mensagem1.getMensagem());
            stmt.executeUpdate();

            System.out.println("\nMensagem adicionada no banco de dados!");

        } catch (IllegalArgumentException | SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
