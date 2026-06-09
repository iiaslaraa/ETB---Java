package ModeloAssociacao_Funcionario;
public class TesteCliente {
    public static void main(String[] args) {
        Cliente C = new Cliente("033.293.038-32", "João", 
                new Venda(25.0, 
                        new Funcionario(391956, "Rafael", 
                                new Endereco("Rua das Flores", 03, 
                                        new Cep(71263-4482)), 
                                new Salario(1300.0), 
                                new Cargo("Vendedor", 
                                        new Atribuicao("Vender"), 
                                        new Gratificacao(120.0, 2, "12/12/2026")), 
                                new Formacao("Ensino Médio", 
                                        new InstituicaoEnsino("Escola da Paz", 
                                                new Endereco("Rua das Araucárias", 54, 
                                                        new Cep(93184-3301)))), 
                                new Dependente(2)), 
                        new Produto(345678, "Arroz", 25.0)));
        System.out.println(C);
    }   
    
}
