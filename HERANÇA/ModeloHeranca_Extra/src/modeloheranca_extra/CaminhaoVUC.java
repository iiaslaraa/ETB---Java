package modeloheranca_extra;
public class CaminhaoVUC extends Caminhao{
    private int qtdRodas;

    public int getQtdRodas() {
        return qtdRodas;
    }

    public void setQtdRodas(int qtdRodas) {
        this.qtdRodas = qtdRodas;
    }
    //Construtor
    public CaminhaoVUC(String tipo, String combustivel, String placaVeiculo, int anoFabricacao,
            String cor, String modelo, int qtdRodas){
        super(tipo, combustivel, placaVeiculo, anoFabricacao, cor, modelo);
            this.qtdRodas = qtdRodas;
    }
    public String toString(){
        return "\n Dados do Veículo (Caminhão):" +
        "\n Tipo:" + getTipo()+
        "\n Combustível:" + getCombustivel()+
        "\n Placa do Veículo:" + getPlacaVeiculo()+
        "\n Ano de Fabricação:" + getAnoFabricacao()+
        "\n Cor:" + getCor()+        
        "\n Modelo:" + getModelo()+
        "\n Quantdade de Rodas:" + getQtdRodas();
    }
}
