package Supermercado;
public class Cep {
    private String numero;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }
    //Construtor
    public Cep(String numero){
        this.numero = numero;
    }
    public String toString(){
        return  "\n ----------   CEP    ----------" +
                "\n Número:" + getNumero();
    }
}
