package ModeloHeranca_4;
public class TesteFuncionario {
    public static void main(String[] args) {
        Professor P = new Professor("João", "12345", 15000.0, "Engenharia de Software", "Engenheiro de Dados", 10);
        System.out.println(P);
    
        TecnicoAdministrativo T = new TecnicoAdministrativo("Maria", "121212", 5000.0, "Técnico", "Ensino Técnico");
        System.out.println(T);
          
        ProfessorTemp PT = new ProfessorTemp("Alberto", 121314, "Informática", 4000.0);
        System.out.println(PT);
        
        DaLimpeza L = new DaLimpeza("Ana", 202020, 30, "Biblioteca");
        System.out.println(L);
    }
    
}
