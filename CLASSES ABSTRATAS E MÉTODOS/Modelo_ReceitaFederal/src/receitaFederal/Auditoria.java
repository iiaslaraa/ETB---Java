package receitaFederal;
public class Auditoria {
    private String data;
    private int numero;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    //Construtor
    public Auditoria(String data, int numero){
        this.data = data;
        this.numero = numero;
    }
    public String toString(){
        return  "\n _________________________________" +
                "\n ........... AUDITORIA ..........." +
                "\n _________________________________" +
                "\n Data:" + getData() +
                "\n Número:" + getNumero() +
                "\n _________________________________";
    }
}
