package Supermercado;
public class TesteSupermercado {
    public static void main(String[] args) {
        
        Supermercado S = new Supermercado("14526-02", "Tatico", "3325-9276", 
                new Produto("93779", "Macarrão", 6.0, 
                        new Fornecedor("12334-45", "LTP Produtos", "98363-8368", 
                                new Endereco("Rua São Jorge", "14", 
                                        new Cep("735393-372")))), 
                new Endereco("Rua João De Barro", "23", 
                        new Cep("527357-911")), 
                new Cliente("638.303.234-08", "João", 35, 
                        new Endereco("Rua das Rosas", "04", 
                                new Cep("23749-392")), 
                        new Produto("303894", "Arroz", 25.0, 
                                new Fornecedor("84722-42", "LTDA Alimentos", "98184-3214", 
                                        new Endereco("Rua das Cores", "09", 
                                                new Cep("93817-425"))))));
        System.out.println(S);
    }
    
}
