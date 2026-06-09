package modeloheranca_2;
public class Gol extends Veiculo {
    private String marca;
    private Double kmRodados;
    private int qtdPassageiros;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getKmRodados() {
        return kmRodados;
    }

    public void setKmRodados(Double kmRodados) {
        this.kmRodados = kmRodados;
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }
    //CONSTRUTOR
    public Gol (int chassi, int ano, String marca, Double kmRodados, int qtdPassageiros, int qtdPortas ){
        super(chassi, ano);
        this.marca = marca;
        this.kmRodados = kmRodados;
        this.qtdPassageiros = qtdPassageiros;
    }
    public String toString(){
        return "\n Dados do Veículo:" +
        "\n Chassi:" + getChassi()+
        "\n Ano:" + getAno()+
        "\n Marca:" + getMarca()+
        "\n KM Rodados:" + getKmRodados()+
        "\n QTD Passageiros:" + getQtdPassageiros();
    }
}
