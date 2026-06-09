
package testes.juridica;
import persistencia.JuridicaDAO;
public class JuridicaAltera {
    public static void main(String[] args) throws Exception{
        System.out.println(JuridicaDAO.altera("Atacadão Vende Muito Menos", 50, 2, "303030"));
    }
    
}
