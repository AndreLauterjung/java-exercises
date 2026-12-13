/* Enunciado do exercício:

Conectar ao banco exercicio02_jdbc_db no MySQL, instanciar um objeto Pessoa (nome e sobrenome) e
inserir seus dados na tabela pessoas usando PreparedStatement. */
package exercise02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

/**
 *
 * @author andrelauterjung
 */
public class Exercise02Jdbc {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/exercicio02_jdbc_db";
        String user = "root";
        String senha = "1234";
        String sql = "";
        try {
            Connection conn = DriverManager.getConnection(url, user, senha);
            sql = "INSERT INTO pessoas (nome, sobrenome) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            Pessoa pessoa = new Pessoa("André", "Lauterjung");

            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSobrenome());
            stmt.executeUpdate();
            System.out.println("Ação executada!");

        } catch (SQLException e) {
            System.out.println("ERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==================================");
            System.out.println("Programa encerrado!");
            System.out.println("==================================");
        }

    }
}
