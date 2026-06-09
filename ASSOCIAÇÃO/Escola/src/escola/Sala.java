package escola;
public class Sala {
    private int numero;
    private String bloco;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getBloco() {
        return bloco;
    }

    public void setBloco(String bloco) {
        this.bloco = bloco;
    }
    //Construtor
    public Sala(int numero, String bloco){
        this.numero = numero;
        this.bloco = bloco;
    }
    public String toString(){
        return "\n Número: " + getNumero()+
                "\n Bloco: " + getBloco();
    }
}
