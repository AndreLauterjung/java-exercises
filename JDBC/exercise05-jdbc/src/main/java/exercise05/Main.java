/* Enunciado do exercício:

Produtos com preço exato e estoque

- Tabela: produtos com id (INT AUTO_INCREMENT PRIMARY KEY), nome (VARCHAR(100) NOT NULL),
preco (DECIMAL(10,2) NOT NULL) e estoque (INT DEFAULT 0).
- Inserção: insira 3 produtos — um deles informando o estoque e outro deixando usar o valor
padrão (DEFAULT 0). */

package exercise05;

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
        
        String url = "jdbc:mysql://localhost:3306/exercise05_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO produtos (nome, preco, estoque) VALUES (?, ?, ?)";
        
        try(Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            Produto produto1 = new Produto("Café", 22.99, 10);
            Produto produto2 = new Produto("Arroz", 19.99);
            Produto produto3 = new Produto("Macarrão", 5.99, 20);
            
            System.out.println("\nAdicionando produto 1...");
            stmt.setString(1, produto1.getNome());
            stmt.setDouble(2, produto1.getPreco());
            stmt.setInt(3, produto1.getQuantidade());
            stmt.executeUpdate();
            System.out.println("Produto 1 adicionado!");
            
            System.out.println("\nAdicionando produto 2...");
            stmt.setString(1, produto2.getNome());
            stmt.setDouble(2, produto2.getPreco());
            stmt.setInt(3, produto2.getQuantidade());
            stmt.executeUpdate();
            System.out.println("Produto 2 adicionado!");
            
            System.out.println("\nAdicionando produto 3...");
            stmt.setString(1, produto3.getNome());
            stmt.setDouble(2, produto3.getPreco());
            stmt.setInt(3, produto3.getQuantidade());
            stmt.executeUpdate();
            System.out.println("Produto 3 adicionado!");
        }
        catch (SQLException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n=========================================");
            System.out.println("Programa encerrado!");
            System.out.println("\n=========================================");
        }
        
    }
}
