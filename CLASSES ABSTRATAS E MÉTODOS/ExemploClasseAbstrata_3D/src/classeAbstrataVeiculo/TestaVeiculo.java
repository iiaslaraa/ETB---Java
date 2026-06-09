package classeAbstrataVeiculo;
public class TestaVeiculo {
    public static void main(String[] args) {
        DePasseio DP = new DePasseio("JJJ-0001", 2000, "Azul", 55000.0, 
                new Proprietario("101010", "Maria", 
                        new Endereco("QR 301", "Conjunto B, Casa 28")), "Fiat", "Uno Millie", 
                new Montadora("123456", "Fiat do Brasil LTDA", 
                        new Endereco("Avenida Betin", "Área Especial 13")));
        System.out.println(DP);
        
        Onibus O = new Onibus("MMM-0002", 2016, "Laranja", 5000.0, 
                new Proprietario("202020", "João", 
                        new Endereco("QS 07", "Conjunto A, Casa 30")), 54, 
                new Montadora("78910", "Mercedes Benz", 
                        new Endereco("Avenida Martins", "Área Especial 04")));
        System.out.println(O);
        
        Moto M = new Moto("AAA-0023", 2019, "Vermelha", 9000.0, 
                new Proprietario("303030", "Gabriel", 
                        new Endereco("QNN 05", "Conjunto C, Casa 02")), 250);
        System.out.println(M);
    }
    
}
