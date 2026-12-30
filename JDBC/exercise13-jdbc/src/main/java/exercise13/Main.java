/* Enunciado do exercício:

Copo d'água

Tabela hidratacao (id, ml).
Insira um volume simples (ex.: 500). */
package exercise13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/exercise13_jdbc_db";
        String user = "root";
        String password = "1234";
        String sql = "INSERT INTO hidratacao (ml) VALUES (?)";

        try (Connection conn = DriverManager.getConnection(url, user, password); PreparedStatement stmt = conn.prepareStatement(sql)) {

            Copo copo1 = new Copo(500);

            stmt.setInt(1, copo1.getQuantidadeAgua());
            stmt.executeUpdate();

            System.out.println("\nInformação adicionada no banco de dados!");

        } catch (Exception e) {
            System.out.println("\nERRO! " + e.getMessage());
        } finally {
            System.out.println("\n==============================");
            System.out.println("Programa encerrado!");
            System.out.println("==============================");
        }

    }
}
