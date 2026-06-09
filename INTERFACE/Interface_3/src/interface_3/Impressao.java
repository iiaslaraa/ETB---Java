package interface_3;
public class Impressao extends Servico{
    private Double valorImpressao;

    public Double getValorImpressao() {
        return valorImpressao;
    }

    public void setValorImpressao(Double valorImpressao) {
        this.valorImpressao = valorImpressao;
    }
    //CONSTRUTOR
    public Impressao(Double valorImpressao, String nome) {
        super(nome);
        this.valorImpressao = valorImpressao;
    }
    //MÉTODOS
    public Double totalPagar(){
        return (valorImpressao*Cliente.qtdPaginaImpressa);
    }
    public String toString(){
        return "\n ........  IMPRESSÃO  ......." +
                "\n Nome:" + getNome() +
                "\n Valor do Impressão:" + getValorImpressao() +
                "\n Total à Pagar:" + totalPagar();
    }
}
