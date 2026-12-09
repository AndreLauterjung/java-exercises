/* Inserção de registro no MySQL com JDBC e PreparedStatement

Crie uma classe Pessoa com o atributo nome e um construtor que receba o nome inicial. Em seguida, no
método main, estabeleça uma conexão com o banco de dados estudo_jdbc no MySQL usando
DriverManager, instancie um objeto Pessoa e insira o valor do atributo nome na tabela pessoas utilizando
um PreparedStatement parametrizado (?) e executeUpdate(), tratando possíveis SQLException. */

package exercise01;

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
        String url = "jdbc:mysql://localhost:3306/estudo_jdbc";
        String usuario = "root";
        String senha = "1234";
        
        try (Connection conn = DriverManager.getConnection(url, usuario, senha)) {
            System.out.println("Conectado ao MySQL com sucesso!");
            
            Pessoa pessoa = new Pessoa("André");
            
            String sql = "INSERT INTO pessoas (nome) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, pessoa.getNome());
            stmt.executeUpdate();
            System.out.println("Pessoa inserida com sucesso!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
            
    }
}
