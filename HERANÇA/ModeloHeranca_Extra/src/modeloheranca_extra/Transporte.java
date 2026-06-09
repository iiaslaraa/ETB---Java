package modeloheranca_extra;
public class Transporte {
    private String tipo;
    private String combustivel;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }
    //Construtor
    public Transporte(String tipo, String combustivel){
        this.tipo = tipo;
        this.combustivel = combustivel;
    }
}
