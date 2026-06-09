package modeloheranca_extra;
public class Metro extends Ferroviario{
    private Double valorPassagem;
    private int capacidadePassageiros;

    public Double getValorPassagem() {
        return valorPassagem;
    }

    public void setValorPassagem(Double valorPassagem) {
        this.valorPassagem = valorPassagem;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }
    //Construtor
    public Metro(String tipo, String combustivel, String tipoTransportacao, 
            Double valorPassagem, int capacidadePassageiros){
        super(tipo, combustivel, tipoTransportacao);
        this.valorPassagem = valorPassagem;
        this.capacidadePassageiros = capacidadePassageiros;
    }
    public String toString(){
        return "\n Dados do Veículo (Metrô):" +
        "\n Tipo:" + getTipo()+
        "\n Combustível:" + getCombustivel()+
        "\n Tipo de Transportação (Carga/Pessoa):" + getTipoTransportacao()+
        "\n Valor da Passagem:" + getValorPassagem()+
        "\n Capaciade de Passageiros:" + getCapacidadePassageiros();
    }
}
