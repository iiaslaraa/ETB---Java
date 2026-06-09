package modeloFuncionario;
public class TestaFuncionario {
    public static void main(String[] args) {
        Vendedor V = new Vendedor("Caixa", 1300.0, 
                new QualidadeTotal("Matutino", 4, "João", 12345, 200.0, 
                        new Professor("Paulo", "0293183-3", 
                                new Qualificacao("Técnico", 20))), 
                "Maria", "56789", "Rua das Águas", 
                new Patrao("Marcos", 37, 
                        new Empresa("ETB", "023971-31")));
        System.out.println(V);
        
        Atendente A = new Atendente("Feminino", 28, 1600.0, 
                new AtendimentoEficaz(20, 4, 5, "Amanda", 391380, 300.0, 
                        new Professor("Rogério", "2918337", 
                                new Qualificacao("Profissional", 2))), 
                "Ana", "098765", "Rua do Fogo", 
                new Patrao("Rafael", 42, 
                        new Empresa("Sicoob", "0381941-42")));      
        System.out.println(A);
    }
    
}
