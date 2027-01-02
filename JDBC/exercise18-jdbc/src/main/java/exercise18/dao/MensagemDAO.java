package exercise18.dao;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Connection;
import exercise18.Mensagem;

/**
 *
 * @author andrelauterjung
 */
public class MensagemDAO {

    private String url = "jdbc:mysql://localhost:3306/exercise18_jdbc_db";
    private String user = "root";
    private String password = "1234";
    String sql = "INSERT INTO mensagens (mensagem) VALUES (?)";

    public void inserirDados(Mensagem mensagem) {

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mensagem.getMensagem());
            stmt.executeUpdate();

            System.out.println("\nMensagem adicionada no banco de dados!");

        } catch (IllegalArgumentException | SQLException e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
