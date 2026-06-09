package shopping;
public class Alimentacao extends Setor{
    private int qtdLoja;
    private DeAlimentacao deAlimentacao;

    public int getQtdLoja() {
        return qtdLoja;
    }

    public void setQtdLoja(int qtdLoja) {
        this.qtdLoja = qtdLoja;
    }

    public DeAlimentacao getDeAlimentacao() {
        return deAlimentacao;
    }

    public void setDeAlimentacao(DeAlimentacao deAlimentacao) {
        this.deAlimentacao = deAlimentacao;
    }
    //CONSTRUTOR
    public Alimentacao(int numero, int qtdLoja, DeAlimentacao deAlimentacao) {
        super(numero);
        this.qtdLoja = qtdLoja;
        this.deAlimentacao = deAlimentacao;
    }
    public String toString(){
        return "\n __________________________" +
                "\n . SETOR DE ALIMENTAÇÃO ." +
                "\n Número:" + getNumero() +
                "\n Quantidade de Lojas:" + getQtdLoja() +
                "\n" + getDeAlimentacao() +
                "\n__________________________";
    } 
}
