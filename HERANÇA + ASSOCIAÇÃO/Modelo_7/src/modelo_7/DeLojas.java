package modelo_7;
public class DeLojas extends Setor{
    private String descricao;
    private DeCalcados deCalcados;
    private DeUtilidades deUtilidades;

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public DeCalcados getDeCalcados() {
        return deCalcados;
    }

    public void setDeCalcados(DeCalcados deCalcados) {
        this.deCalcados = deCalcados;
    }

    public DeUtilidades getDeUtilidades() {
        return deUtilidades;
    }

    public void setDeUtilidades(DeUtilidades deUtilidades) {
        this.deUtilidades = deUtilidades;
    }
    //Construtor
    public DeLojas(int numero, String descricao, DeCalcados deCalcados, DeUtilidades deUtilidades){
        super(numero);
        this.descricao = descricao;
        this.deCalcados = deCalcados;
        this.deUtilidades = deUtilidades;
    }
    public String toString(){
        return "\n .... SETOR DE LOJAS ...." +
                "\n Número:" + getNumero() +
                "\n Descrição:" + getDescricao() +
                "\n" + getDeCalcados() +
                "\n" + getDeUtilidades();
    }
}
