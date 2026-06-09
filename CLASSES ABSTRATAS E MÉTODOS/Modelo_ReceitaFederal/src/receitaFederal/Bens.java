package receitaFederal;
public class Bens {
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
    // CONSTRUTOR
    public Bens(int codigo, String descricao, Double valor) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valor = valor;
    }
    //MÉTODO
    public static Double calculaTarifacao(){
        return (valor*0.15);
    }
            
    public String toString(){
        return  "\n _________________________________" +
                "\n ............. BENS .............." +
                "\n Código:" + getCodigo() +
                "\n Descrição:" + getDescricao() +
                "\n Valor:" + getValor() +
                "\n TARIFAÇÃO:" + calculaTarifacao();
    }
}
