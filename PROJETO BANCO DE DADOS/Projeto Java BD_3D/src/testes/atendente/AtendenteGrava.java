package testes.atendente;
import persistencia.AtendenteDAO;
public class AtendenteGrava {

    public static void main(String[] args) throws Exception{
        
        System.out.println(AtendenteDAO.grava(9, "Amazoneide de Souza"));
    }
}
