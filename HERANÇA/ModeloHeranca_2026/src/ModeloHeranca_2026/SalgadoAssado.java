package ModeloHeranca_2026;
public class SalgadoAssado extends Salgado{
    private Double tempoDeEspera;

    public Double getTempoDeEspera() {
        return tempoDeEspera;
    }

    public void setTempoDeEspera(Double tempoDeEspera) {
        this.tempoDeEspera = tempoDeEspera;
    }
    //Construtor
    public SalgadoAssado(String dataFabricacao, String dataValidade, int codigo, 
            String nome, Double quantidade, Double tempoDeEspera){
        super(dataFabricacao,dataValidade, codigo, nome, quantidade);
        this.tempoDeEspera = tempoDeEspera;
    }
    public String toString(){
        return "\n Dados do Produto:" +
        "\n Nome:" + getNome()+
        "\n Código:" + getCodigo()+
        "\n Quantidade:" + getQuantidade()+
        "\n Tempo de Espera:" + getTempoDeEspera()+
        "\n Data de Fabricação:" + getDataFabricacao()+
        "\n Data de Validade:" + getDataValidade();
        
    }
}
