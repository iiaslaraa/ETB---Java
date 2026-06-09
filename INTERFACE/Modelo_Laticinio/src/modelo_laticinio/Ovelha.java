package modelo_laticinio;
public class Ovelha extends Animal{
    private String descricao;
    private Ovino ovino;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Ovino getOvino() {
        return ovino;
    }

    public void setOvino(Ovino ovino) {
        this.ovino = ovino;
    }

    public Ovelha(String descricao, Ovino ovino, String tipo, Double peso) {
        super(tipo, peso);
        this.descricao = descricao;
        this.ovino = ovino;
    }
    public String toString(){
        return "\n ~~~~~~~ OVELHA ~~~~~~~" +
                "\n Descrição:" + getDescricao() +
                "\n Tipo:" + getTipo() +
                "\n Peso:" + getPeso() +
                "\n" + getOvino();
    }
}
