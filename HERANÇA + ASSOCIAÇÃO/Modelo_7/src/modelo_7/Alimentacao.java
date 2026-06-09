package modelo_7;
public class Alimentacao extends Setor{
    private int quantidadeLoja;
    private DeAlimentacao deAlimentacao;

    public int getQuantidadeLoja() {
        return quantidadeLoja;
    }

    public void setQuantidadeLoja(int quantidadeLoja) {
        this.quantidadeLoja = quantidadeLoja;
    }

    public DeAlimentacao getDeAlimentacao() {
        return deAlimentacao;
    }

    public void setDeAlimentacao(DeAlimentacao deAlimentacao) {
        this.deAlimentacao = deAlimentacao;
    }
    //Construtor
    public Alimentacao(int numero, int quantidadeLoja, DeAlimentacao deAlimentacao){
        super(numero);
        this.quantidadeLoja = quantidadeLoja;
        this.deAlimentacao = deAlimentacao;    
    }
    public String toString(){
        return "\n .....  ALIMENTAÇÃO ....." +
                "\n Número:" + getNumero() +
                "\n Quantidade de Lojas:" + getQuantidadeLoja() +
                "\n De Alimentação:" + getDeAlimentacao();
    }
}
