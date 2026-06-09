package classeAbstrataVeiculo;
public class Onibus extends Veiculo{
    private int qtdPassageiros;
    private Montadora montadora;

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }
    //Construtor
    public Onibus(String placa, int ano, String cor, Double preco, Proprietario proprietario, 
            int qtdPassageiros, Montadora montadora){
        super(placa, ano, cor, preco, proprietario);
        this.qtdPassageiros = qtdPassageiros;
        this.montadora = montadora;
    }
    public Double ipva(){
        return (preco * 0.05);
    }
    public Double seguro(){
        return (preco * 0.025);
    } 
    public String toString(){
        return "\n ________________________________________" +
                "\n -----> DADOS DO VEÍCULO (ÔNIBUS) <-----" +
                "\n ________________________________________" +
                "\n PLaca: " + getPlaca() +
                "\n Ano: " + getAno() +
                "\n Cor: " + getCor() +
                "\n Quantidade de Passageiros: " + getQtdPassageiros() +
                "\n" +
                "\n ......................................." +
                "\n -------- Montadora do Veículo  --------" + getMontadora() +
                "\n" +
                "\n ......................................." +
                "\n ------- Proprietário do Veículo -------" + getProprietario() +
                "\n Preço: " + getPreco() +
                "\n Valor do IPVA: " + ipva() +
                "\n Valor do Seguro: " + seguro()+
                "\n _______________________________________";
    }
}
