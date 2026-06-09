package modelo_laticinio;
public class Bovino extends Leite{
    private String tipo;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Bovino(String tipo, String qualidade) {
        super(qualidade);
        this.tipo = tipo;
    }
    public String toString(){
        return "\n ~~~~~~~ BOVINO ~~~~~~~" +
                "\n Tipo:" + getTipo() +
                "\n Qualidade:" + getQualidade();
    }
}
