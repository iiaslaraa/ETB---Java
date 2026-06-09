package shopping;
public class TestaShopping {
    public static void main(String[] args) {
        
        DeLojas DL = new DeLojas(23, "Sei lá", 
                new DeUtilidades(04, "Espaçosa", 
                        new Atendente("Maria", 391956, 1300.0), 4, 
                        new Cliente("João" , "062.442.464-23", 10.0, 
                                new Endereco("Rua da Almas", 54, "72441-4112"), 
                                new Produto("Ventilador", 12345, 150.0, 
                                        new Fornecedor("Matheus", "492404-32", 0.10, 
                                                new Endereco("Rua das Flores", 12, "67897-7654")))), 
                        new Box(32, "Corredor Azul", 2100.0, 
                                new Locatario("Ana", "567880", 1100.0, 
                                        new Contrato(45689, 3060.0), 
                                        new Endereco("Rua das Águas", 32, "73814-4214")), 
                                new Produto("Produto Bom", 987665, 54.0, 
                                        new Fornecedor("Mikaella", "938484-42", 15.0, 
                                                new Endereco("Rua da Alegria", 21, "93817-32"))))), 
                new DeCalcados(5, "Loja de Calçados", 
                        new Atendente("José", 987654, 1300.0), "Calçado", 
                        new Cliente("Miguel", "064.756.741.23", 15.0, 
                                new Endereco("Rua das Cores", 07, "73639-4821"), 
                                new Produto("Produto Comercializado", 937492, 450.0, 
                                        new Fornecedor("Alana", "84932-9504", 5.0, 
                                                new Endereco("Rua das Palmeiras", 2,"65383-4245"))))));
        System.out.println(DL);
        
        Alimentacao A = new Alimentacao(21,18, 
                new DeAlimentacao(32, "Fast Food", 
                        new Atendente("Joana", 567857, 1400.0), "Brasil", 
                        new Cliente("Eric", "073.493.424-54", 3.0, 
                                new Endereco("Rua Brasília", 06, "73829-67"), 
                                new Produto("Suhi", 48729, 47.0, 
                                        new Fornecedor("Davi", "64392-4284", 8.0, 
                                                new Endereco("Rua Estrela D'Alva", 15, "65322-3221"))))));
        System.out.println(A);
    }
    
}
