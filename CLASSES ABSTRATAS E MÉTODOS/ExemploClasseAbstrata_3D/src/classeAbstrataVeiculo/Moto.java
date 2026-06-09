package classeAbstrataVeiculo;
public class Moto extends Veiculo{
    private int cilindrada;

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    //Construtor
    public Moto(String placa, int ano, String cor, Double preco, Proprietario proprietario, int cilindrada){
        super(placa, ano, cor, preco, proprietario);
        this.cilindrada = cilindrada;
    }
    public Double ipva(){
        return (preco * 0.08);
    }
    public Double seguro(){
        return (preco * 0.05);
    } 
    public String toString(){
        return "\n _______________________________________" +
                "\n ------> DADOS DO VEÌCULO (MOTO) <------" +
                "\n _______________________________________" +
                "\n PLaca: " + getPlaca() +
                "\n Ano: " + getAno() +
                "\n Cor: " + getCor() +
                "\n Cilindrada: " + getCilindrada() +
                "\n" +
                "\n ......................................." +
                "\n ------- Proprietário do Veículo -------" + getProprietario() +
                "\n Preço: " + getPreco() +
                "\n Valor do IPVA: " + ipva() +
                "\n Valor do Seguro: " + seguro() +
                "\n _______________________________________";
    }
}
