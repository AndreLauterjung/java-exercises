/* Enunciado do exercício:

Tabela tarefas (id, descricao, feita).
Use BOOLEAN no MySQL para o status da tarefa (ex.: FALSE ou TRUE) e insira 1 tarefa no banco via JDBC com
PreparedStatement e setBoolean. */
package exercise16;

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

        String url = "jdbc:mysql://localhost:3306/exercise16_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO tarefas (descricao, feita) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Tarefa tarefa1 = new Tarefa("Resolver exercício de Java", true);

            stmt.setString(1, tarefa1.getDescricao());
            stmt.setBoolean(2, tarefa1.isFeita());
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
