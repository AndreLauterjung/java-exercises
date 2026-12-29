/* Enunciado do exercício:

Nota de aula

Tabela notas (id, disciplina, valor).
Insira 1 nota inteira. */
package exercise12;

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

        String url = "jdbc:mysql://localhost:3306/exercise12_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO notas (disciplina, valor) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Nota nota1 = new Nota("Matemática", 10);

            stmt.setString(1, nota1.getDisciplina());
            stmt.setInt(2, nota1.getNota());
            stmt.executeUpdate();

            System.out.println("\nInformações adicionadas no banco de dados!");

        } catch (SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
