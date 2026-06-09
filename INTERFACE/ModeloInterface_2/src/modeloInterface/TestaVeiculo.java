package modeloInterface;
public class TestaVeiculo {
    public static void main(String[] args) {
        
        Gol G = new Gol("Quadrado", "Branco", 
                new Marca("0484772-31", "Brasil"), 2025, 50000.0, 20.0, 
                new Proprietario("João", "Taguatinga", "063.393.391-31"));
        System.out.println(G);
        
        Palio P = new Palio(200.0, 5, 
                new Marca("038498-42", "Itália"), 2012, 10000.0, 15.0, 
                new Proprietario("Davi", "Samambaia", "063.849.456-32"));
        System.out.println(P);
    }
    
}
