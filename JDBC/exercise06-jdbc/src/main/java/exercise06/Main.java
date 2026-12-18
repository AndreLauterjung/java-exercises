/* Enunciado do exercício:

Clientes com e-mail único

- Tabela: clientes com id (INT AUTO_INCREMENT PRIMARY KEY), nome (VARCHAR(100) NOT NULL),
email (VARCHAR(150) NOT NULL UNIQUE) e ativo (BOOLEAN DEFAULT TRUE).
- Inserção: insira 2 clientes válidos e, depois, tente inserir um terceiro repetindo o mesmo email de um
deles para observar o erro de restrição UNIQUE na prática. */

package exercise06;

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
        
        Cliente cliente1 = new Cliente("André", "andre@gmail.com", true);
        Cliente cliente2 = new Cliente("Marta", "marta@gmail.com", true);
        Cliente cliente3 = new Cliente("Marcos", "andre@gmail.com", true);
        
        String url = "jdbc:mysql://localhost:3306/exercise05_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO clientes (nome, email, ativo) VALUES (?, ?, ?)";
        
        try(Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setString(1, cliente1.getNome());
            stmt.setString(2, cliente1.getEmail());
            stmt.setBoolean(3, cliente1.isAtivo());
            stmt.executeUpdate();
            
            stmt.setString(1, cliente2.getNome());
            stmt.setString(2, cliente2.getEmail());
            stmt.setBoolean(3, cliente2.isAtivo());
            stmt.executeUpdate();
            
            stmt.setString(1, cliente3.getNome());
            stmt.setString(2, cliente3.getEmail());
            stmt.setBoolean(3, cliente3.isAtivo());
            stmt.executeUpdate();
        }
        catch(SQLException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n=================================");
            System.out.println("Programa encerrado!");
            System.out.println("=================================");
        }
        
    }
}
