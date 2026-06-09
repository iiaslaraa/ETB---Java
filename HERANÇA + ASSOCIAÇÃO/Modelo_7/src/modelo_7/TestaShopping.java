package modelo_7;
public class TestaShopping {
    public static void main(String[] args) {                
        DeLojas DL = new DeLojas(15, "Lojas de Roupa", 
                new DeCalcados(3, "Loja de Calçados", 
                        new Atendente("Maria", 12345, 1600.0), "Importado", 
                        new Cliente("José", "023.324.432-32", 
                                new Produto("Tênis da Nike", 32143, 399.0, 
                                        new Fornecedor("João", "023187-31", 
                                                new Endereco("Rua da Araucárias", "293732-42", 21))), 
                                new Endereco("Rua Brasília", "293189-97", 3))), 
                new DeUtilidades(5, "Loja de Utilidades", 
                        new Atendente("Ana", 56789, 1400.0), 3, 
                        new Cliente("Mikaella", "063.445.646-42", 
                                new Produto("Ar Condicionado", 83732, 300.0, 
                                        new Fornecedor("Paulo", "038472-42", 
                                                new Endereco("Rua das Flores", "337833-93", 4))), 
                                new Endereco("Rua das Cores", "739284-42", 23)), 
                        new Box(12, "Box de Utilidades", 
                                new Produto("Não sei", 31455, 250.0, 
                                        new Fornecedor("Eric", "038344-42", 
                                                new Endereco("Rua das Rosas", "83947-42", 34))), 
                                new Locatario("Davi", "38447", 
                                        new Endereco("Rua Central", "383742-56", 03), 
                                        new Contrato(38247, 3060.0)))));
        System.out.println(DL);
        
    }
    
}
