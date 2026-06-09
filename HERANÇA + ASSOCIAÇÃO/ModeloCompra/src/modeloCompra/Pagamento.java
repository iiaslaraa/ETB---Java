package modeloCompra;
public class Pagamento {
    private String forma;

    public String getForma() {
        return forma;
    }

    public void setForma(String forma) {
        this.forma = forma;
    }
    //Construtor
    public Pagamento(String forma){
        this.forma = forma;
    }
    public String toString(){
        return"\n Forma de Pagamento:" + getForma()+
                "\n";
    }
}
