package receitaFederal;
public class Deducao {
    private int codigo;
    private String descricao;
    protected static Double valor;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
    //CONSTRUTOR
    public Deducao(int codigo, String descricao, Double valor) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valor = valor;
    }
    //MÉTODO
    public static Double calculaDeducao(){
        return (valor*0.012);
    }
    public String toString(){
        return  "\n ............ DEDUÇÃO ............" +
                "\n Código:" + getCodigo() +
                "\n Descrição:" + getDescricao() +
                "\n Valor:" + getValor() +
                "\n DEDUÇÃO:" + calculaDeducao();
    }
}
