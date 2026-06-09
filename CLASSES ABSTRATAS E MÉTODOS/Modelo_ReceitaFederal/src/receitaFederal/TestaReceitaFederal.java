package receitaFederal;
public class TestaReceitaFederal {
    public static void main(String[] args) {
        Juridica J = new Juridica ("Maria", 
                new Endereco("Rua das Almas", 10), "13398-42", 
                new ParaPessoaJuridica(12345, 2026, 10000.0, 
                        new Deducao(98765, "SEM DESCRiÇÃO", 2000.0), 
                        new Pagamento(54367, "Débito", 2100.0), 
                        new Bens(8687898, "SEI LÁ", 15000.0), "Herança"));
        System.out.println(J);
        
        Atendente A = new Atendente ("João", 39596, 1200.0, 
                new Endereco("Rua das Orquídeas", 12), "Bancário", 
                new Fisica("Paulo", 
                        new Endereco("Rua das Flores", 04), "063.302.424-23", 
                        new ParaPessoaFisica(834719, 2025, 15000.0, 
                                new Deducao(947295, "NUM SEI", 2500.0), 
                                new Pagamento(34567, "Crédito", 3000.0), 
                                new Bens(485752, "Compartilhado", 11000.0), 200.0, 
                                        new Dependente("Eduarda", 44820, 47))));
        System.out.println(A);
        
        Auditor AT = new Auditor("Pedro", 38420, 6120.0, 
                new Endereco("Rua das Palmeiras", 23), 1100.0, 
                new Auditoria("20/05/2026", 283416));
        System.out.println(AT);
        
    }
    
}
