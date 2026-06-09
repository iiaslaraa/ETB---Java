package interface_3;
public class Endereco implements InterLogradouro{
    private String rua;
    private int numero;

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    //CONSTRUTOR
    public Endereco(String rua, int numero) {
        this.rua = rua;
        this.numero = numero;
    }
    public String toString(){
        return "\n --------  ENDEREÇO  -------" +
                "\n Rua:" + getRua() +
                "\n Número:" + getNumero() +
                "\n Cidade:" + CIDADE +
                "\n UF:" + UF;
    }
}
