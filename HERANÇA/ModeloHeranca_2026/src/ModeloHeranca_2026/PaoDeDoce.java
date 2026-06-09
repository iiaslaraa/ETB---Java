package ModeloHeranca_2026;
public class PaoDeDoce extends Pao{
    private String descricao;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    //Construtor
    public PaoDeDoce(String dataFabricacao, String dataValidade, int codigo, 
            String tempoFermentacao, String descricao){
        super(dataFabricacao, dataValidade, codigo, tempoFermentacao);
        this.descricao = descricao;
    }
}
