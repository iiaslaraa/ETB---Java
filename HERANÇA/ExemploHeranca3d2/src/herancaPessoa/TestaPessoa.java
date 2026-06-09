package herancaPessoa;
public class TestaPessoa {

    public static void main(String[] args) {
       
        Funcionario F = new Funcionario("101010", "Maria", "Gerente",6000.0);
        System.out.println(F);
        
        Professor P = new Professor ("202020", "Thomas", "Inglês", 4500.0);
        System.out.println(P);
    }
    
}
