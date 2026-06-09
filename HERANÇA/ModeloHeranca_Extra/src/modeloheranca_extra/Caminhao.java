package modeloheranca_extra;
public class Caminhao extends Rodoviario{
    private String cor;
    private String modelo;

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    //Construtor
    public Caminhao(String tipo, String combustivel, String placaVeiculo, int anoFabricacao,
            String cor, String modelo){
            super(tipo, combustivel, placaVeiculo, anoFabricacao);
            this.cor = cor;
            this.modelo = modelo;
    }
}
