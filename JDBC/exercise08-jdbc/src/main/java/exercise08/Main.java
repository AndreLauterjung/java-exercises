/* Enunciado do exercício:

Altura rápida

Tabela medidas (id, altura_cm). Insira um valor inteiro (ex.: 183). */

package exercise08;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {
        
        String url = "jdbc:mysql://localhost:3306/exercise08_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO medidas (altura) VALUES (?)";
        
        try(Connection conn = DriverManager.getConnection(url, user, password) ; 
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            
            Pessoa pessoa1 = new Pessoa(183);
            
            stmt.setInt(1, pessoa1.getAltura());
            stmt.executeUpdate();
            
            System.out.println("\nInformações inseridas no banco de dados!");
            
        }
        catch (Exception e) {
            System.out.println("\nERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n=======================");
            System.out.println("Programa encerrado!");
            System.out.println("=======================");
        }
        
    }
}
