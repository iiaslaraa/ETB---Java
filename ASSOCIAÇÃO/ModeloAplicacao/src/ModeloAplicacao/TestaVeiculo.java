package ModeloAplicacao;
public class TestaVeiculo {
    public static void main(String[] args) {
        
        Veiculo V = new Veiculo("PPP4A28", "Azul Peronizado", 
                new Motor(167.0, "Flex"), 
                new Roda(17,5), 
                new Porta("Esquerdo"));
        System.out.println(V);
    }
    
}
