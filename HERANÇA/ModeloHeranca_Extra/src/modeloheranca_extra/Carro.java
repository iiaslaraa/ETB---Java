package modeloheranca_extra;
public class Carro extends Rodoviario{
    private String modelo;
    private int qtdPortas;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }
    //Construtor
    public Carro(String tipo, String combustivel, String placaVeiculo, int anoFabricacao, 
            String modelo, int qtdPortas){
        super(tipo, combustivel, placaVeiculo, anoFabricacao);
        this.modelo = modelo;
        this.qtdPortas = qtdPortas;
    }
    public String toString(){
        return "\n Dados do Veículo (Carro):" +
        "\n Tipo:" + getTipo()+
        "\n Combustível:" + getCombustivel()+
        "\n Placa do Veículo:" + getPlacaVeiculo()+
        "\n Ano de Fabricação:" + getAnoFabricacao()+
        "\n Modelo:" + getModelo()+
        "\n Quantdade de Portas:" + getQtdPortas();
    }
}
