package modeloheranca_2;
public class Leve extends Veiculo {
    private int qtdPortas;

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }
    //CONSTRUTOR
    public Leve (int chassi, int ano, String nome, int qtdPortas){
        super(chassi, ano);
        this.qtdPortas = qtdPortas;
    }
    public String toString(){
        return "\n Dados do Veículo:" +
        "\n Chassi:" + getChassi()+
        "\n Ano:" + getAno()+
        "\n Quantidade de Portas:" + getQtdPortas();
    }
}
