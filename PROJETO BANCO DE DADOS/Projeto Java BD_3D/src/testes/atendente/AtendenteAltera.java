package testes.atendente;
import persistencia.AtendenteDAO;
public class AtendenteAltera {
    
    public static void main(String[] args) throws Exception{
        System.out.println(AtendenteDAO.altera("Orozinho da Silva", 2));
    }
    
}
