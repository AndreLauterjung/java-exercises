package exercise18;

import exercise18.Mensagem;
import exercise18.dao.MensagemDAO;
/**
 *
 * @author andrelauterjung
 */
public class Main {

    public static void main(String[] args) {

        try {
            Mensagem mensagem1 = new Mensagem("Primeiro commit de 2027!");
            MensagemDAO mensagemDAO = new MensagemDAO();
            
            mensagemDAO.inserirDados(mensagem1);

        } catch (IllegalArgumentException e) {
            System.out.println("\nERRO! " + e.getMessage());
        }
    }
}
