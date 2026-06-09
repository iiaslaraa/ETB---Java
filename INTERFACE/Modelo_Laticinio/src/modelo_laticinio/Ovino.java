package modelo_laticinio;
public class Ovino extends Leite{
    private String descricao;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Ovino(String descricao, String qualidade) {
        super(qualidade);
        this.descricao = descricao;
    }
    public String toString(){
        return "\n  ===== LEITE OVINO =====" +
                "\n Qualidade:" + getQualidade() +
                "\n Descrição:" + getDescricao();
    }
}
