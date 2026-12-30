/* Enunciado do exercício:

Commit do dia

Tabela checkins (id, repo, commits).
Insira 1 registro simples com o contador do dia. */
package exercise15;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise15_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO checkins (repo, commits) VALUES (?, ?)";

        try(Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            Arquivo arquivo1 = new Arquivo("ExerciciosJava", "Adicionado exercício Java");
            
            stmt.setString(1, arquivo1.getRepo());
            stmt.setString(2, arquivo1.getCommit());
            stmt.executeUpdate();
            
            System.out.println("\nInformações adicionadas no banco de dados.");
        }
        catch (IllegalArgumentException | SQLException e) {
            System.out.println("\nERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }
        
        
        
    }
}
