package modeloheranca_extra;
public class Aereo extends Transporte{
     private int capacidadePassageiros;
     private int velocidade;

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }
    //Construtor
    public Aereo(String tipo, String combustivel, int capacidadePassageiros,int velocidade){
        super(tipo, combustivel);
        this.capacidadePassageiros = capacidadePassageiros;
        this.velocidade = velocidade;
    }
    public String toString(){
        return "\n Dados do Veículo:" +
        "\n Tipo:" + getTipo()+
        "\n Combustível:" + getCombustivel()+
        "\n Capacidade de Passageiros:" + getCapacidadePassageiros()+
        "\n Velocidade do Transporte (Aéreo):" + getVelocidade();
    }
}
