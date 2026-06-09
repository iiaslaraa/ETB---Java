package ModeloHeranca_2026;
public class PaoRecheado extends PaoDeDoce{
    private String descricaoRecheio;

    public String getDescricaoRecheio() {
        return descricaoRecheio;
    }

    public void setDescricaoRecheio(String descricaoRecheio) {
        this.descricaoRecheio = descricaoRecheio;
    }
    public PaoRecheado(String dataFabricacao, String dataValidade, int codigo, 
            String tempoFermentacao,String descricao, String descricaoRecheio){
        super(dataFabricacao, dataValidade, codigo, tempoFermentacao, descricao);
        this.descricaoRecheio = descricaoRecheio;
    }
    public String toString(){
        return "\n Dados do Produto:" +
        "\n Data de Fabricação:" + getDataFabricacao()+
        "\n Data de Validade:" + getDataValidade()+
        "\n Código:" + getCodigo()+
        "\n Tempo de Fermentação:" + getTempoFermentacao()+
        "\n Descrição:" + getDescricao()+
        "\n Descrição do Recheio:" + getDescricaoRecheio();  
    }
}
