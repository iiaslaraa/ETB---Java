package modeloheranca_extra;
public class Rodoviario extends Transporte{
    private String placaVeiculo;
    private int anoFabricacao;

    public String getPlacaVeiculo() {
        return placaVeiculo;
    }

    public void setPlacaVeiculo(String placaVeiculo) {
        this.placaVeiculo = placaVeiculo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }
    //Construtor
    public Rodoviario(String tipo, String combustivel, String placaVeiculo, int anoFabricacao){
        super(tipo, combustivel);
        this.placaVeiculo = placaVeiculo;
        this.anoFabricacao = anoFabricacao;
    }
}
