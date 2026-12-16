/* Enunciado do exercício:

Cadastro básico de livros
    • Tabela: livros com id (INT AUTO_INCREMENT PRIMARY KEY), titulo (VARCHAR(120) NOT NULL),
autor (VARCHAR(100) NOT NULL) e ano_publicacao (INT).
    • Inserção: insira pelo menos 2 livros diferentes na tabela. */
package exercise04;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise04_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO livros (titulo, autor, ano_publicacao) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "Memórias Póstumas de Brás Cubas");
            stmt.setString(2, "Machado de Assis");
            stmt.setInt(3, 1881);
            stmt.executeUpdate();

            stmt.setString(1, "Dom Casmurro");
            stmt.setString(2, "Machado de Assis");
            stmt.setInt(3, 1899);
            stmt.executeUpdate();
            
        }
        catch (SQLException e) {
            System.out.println("ERRO! " + e.getMessage());
        } 
        finally {
            System.out.println("\n===========================");
            System.out.println("Programa encerrado!");
            System.out.println("===========================");
        }
    }
}
