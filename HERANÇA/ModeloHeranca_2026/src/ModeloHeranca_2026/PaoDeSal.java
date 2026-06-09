package ModeloHeranca_2026;
public class PaoDeSal extends Pao {
    private int quantidade;
    private Double tempoParaAssar;

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Double getTempoParaAssar() {
        return tempoParaAssar;
    }

    public void setTempoParaAssar(Double tempoParaAssar) {
        this.tempoParaAssar = tempoParaAssar;
    }
    //Construtor
    public PaoDeSal(String dataFabricacao, String dataValidade, int codigo,
                    String tempoFermentacao, int quantidade, Double tempoParaAssar){
        super(dataFabricacao, dataValidade, codigo, tempoFermentacao);
        this.quantidade = quantidade;
        this.tempoParaAssar = tempoParaAssar;
    }
    public String toString(){
        return 
        "\n Dados do Produto:" +
        "\n Data de Fabricação:" + getDataFabricacao()+
        "\n Data de Validade:" + getDataValidade()+
        "\n Código:" + getCodigo()+
        "\n Tempo de Fermentação:" + getTempoFermentacao()+        
        "\n Quantidade:" + getQuantidade()+
        "\n Tempo Para Assar:" + getTempoParaAssar();

        
    }
}
