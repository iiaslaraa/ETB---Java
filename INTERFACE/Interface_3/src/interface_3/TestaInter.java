package interface_3;
public class TestaInter {
    public static void main(String[] args) {
        Cliente C = new Cliente(5.0, 10, 
                new Impressao(2.0, "Colorida"), 
                new Internet(10.0, "TIM"), "063.746.424-54", "Eric", 
                new Endereco("Rua Brasília", 05));
        System.out.println(C);
        
        Funcionario F = new Funcionario(398201-31, 50.0, "064.492.425-54", "Daniel", 
                new Endereco("Rua das Flores", 07));
        System.out.println(F);
        
        Tecnico T = new Tecnico("391956", 230.0, 
                new Equipamento("NEM IDEIA", "I DON'T KNOW"), "053.555.632-45", "Davi", 
                new Endereco("Rua Samambaia", 100));
        System.out.println(T);
    }
    
}
