package modeloCompra;
public class TestaCompra {
    public static void main(String[] args) {
        Compra C = new Compra("31/03/2026", 04, 1400.0, 
                new Pagamento("Débito"), 
                    new Cliente("Maria", "039.302.245-32", "23/09/1949", 
                            new Pedido(4, 23.0), 
                            new Receita ("02/02/2026", 49.0, 
                                    new Medicamento("Dipirona", "0348942", 20.0, 
                                            new Fornecedor("03923-23", "João", "QS 07"), "Preta", "Dor de cabeça"), 
                                                new Farmaceutico("Rafaela", 32018, 2500.0, "Ensino Superior"))));
        System.out.println(C);

    }
    
}
