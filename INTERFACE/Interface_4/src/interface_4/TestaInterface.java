package interface_4;
public class TestaInterface {
    public static void main(String[] args) {
        Cliente C = new Cliente("Ianara", "064.402.425-31", 
                new Vendedor("Banco", "38494", "Fernanda"), 
                new Sandalia("Plástico","Marrom", 75.0, 
                        new DeSapatoFeminino("SEI LÁ", "Izabella", 55.0), "039429", "Simples"), 
                new Tenis("NIKE", 35, 500.0, 
                        new DeSapatoFeminino("Ixiii","Dhecy", 350.0), 
                        new DeSapatoMasculino("Air Force", "98234-4245", "Vitória", 200.0), "947425", "Plataforma"));
        System.out.println(C);
    }
    
}
