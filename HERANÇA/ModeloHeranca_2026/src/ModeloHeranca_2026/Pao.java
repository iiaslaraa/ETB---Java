package ModeloHeranca_2026;
public class Pao extends Produto{
    private String tempoFermentacao;

    public String getTempoFermentacao() {
        return tempoFermentacao;
    }

    public void setTempoFermentacao(String tempoFermentacao) {
        this.tempoFermentacao = tempoFermentacao;
    }
    //Construtor
    public Pao(String dataFabricacao, String dataValidade, int codigo, String tempoFermentacao){
       super(dataFabricacao, dataValidade, codigo);
       this.tempoFermentacao = tempoFermentacao;
    } 
}  
