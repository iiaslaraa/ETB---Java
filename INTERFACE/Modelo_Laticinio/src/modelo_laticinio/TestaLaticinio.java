package modelo_laticinio;
public class TestaLaticinio {
    public static void main(String[] args) {
        Atendente A = new Atendente(10, 
                new ProdutorRural("Marcos", 12345, 100, 
                        new NotaFiscal("06/06/2026", 10, 
                                new Pagamento("07/06/2026", 10, 3000.0)), 
                        new Vaca("Holstein-Frísia", 11, 
                                new Bovino("Nelore", "Ótima"), "Nem ideia", 250.0), 
                        new Ovelha("Não sei", 
                                new Ovino("Mammalia", "Boa"), "Texel", 75.0), 
                        new PropriedadeRural("Goiânia", "Goiás", 3000.0)), "João", 391956, 1200.0, 
                new Endereco("Rua Céu Azul", 14));
        System.out.println(A);
        
    }
    
}
