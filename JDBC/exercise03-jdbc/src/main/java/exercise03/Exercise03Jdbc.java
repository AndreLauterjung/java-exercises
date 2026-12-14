/* Enunciado do exercício:

- Criar uma aplicação Java conectada ao MySQL via JDBC para inserir um registro de pessoa contendo nome,
sobrenome e idade a partir de um objeto Pessoa, utilizando PreparedStatement com parâmetros de tipos
diferentes (setString e setInt).

Requisitos:

- Criar o banco de dados exercicio03_jdbc_db e a tabela pessoas com as colunas nome (texto), sobrenome
(texto) e idade (número inteiro), além de id auto-incrementável (opcional).

- Criar a classe Pessoa com os atributos nome (String), sobrenome (String) e idade (int), construtor
correspondente e métodos getters.

- Configurar a conexão JDBC (jdbc:mysql://localhost:3306/exercicio03_jdbc_db) e o comando INSERT INTO
pessoas (nome, sobrenome, idade) VALUES (?, ?, ?).

- Instanciar um objeto Pessoa (ex.: new Pessoa("André", "Dev", 24)), preencher os parâmetros do
PreparedStatement na ordem correta usando setString(1, ...) para nome, setString(2, ...) para sobrenome
e setInt(3, ...) para idade.

- Executar a inserção com executeUpdate(), exibir "Valores adicionados!" ao concluir, tratar exceções
SQLException e exibir a mensagem de encerramento no bloco finally. */

package exercise03;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author andrelauterjung
 */
public class Exercise03Jdbc {

    public static void main(String[] args) {
        
        Pessoa pessoa = new Pessoa("André", "Dev", 24);
        String url = "jdbc:mysql://localhost:3306/exercicio03_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO pessoas (nome, sobrenome, idade) VALUES (?, ?, ?)";
        
        try {
            
            Connection conn = DriverManager.getConnection(url, user, password);
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSobrenome());
            stmt.setInt(3, pessoa.getIdade());
            stmt.executeUpdate();
            System.out.println("Valores adicionados!");
        }
        catch (SQLException e) {
            System.out.println("ERRO! "+e.getMessage());
        }
        finally {
            System.out.println("\n==================================");
            System.out.println("Programa encerrado!");
            System.out.println("==================================");
        }
        
    }
}
