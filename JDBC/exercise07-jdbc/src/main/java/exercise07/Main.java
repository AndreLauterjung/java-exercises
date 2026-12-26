/* Enunciado do exercício:

Cadastro básico de aluno

Tabela alunos (id, nome, idade). Insira 1 registro com nome e idade. */
package exercise07;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise07_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO alunos (nome, idade) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Aluno aluno = new Aluno("André", 20);

            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n========================");
            System.out.println("Programa encerrado!");
            System.out.println("========================");
        }

    }
}
