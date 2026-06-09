package ModeloAssociacao_Funcionario;
public class Venda {
    private Double valor;
    private Funcionario funcionario;
    private Produto produto;

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }
    //Construtor
    public Venda(Double valor, Funcionario funcionario, Produto produto){
        this.valor = valor;
        this.funcionario = funcionario;
        this.produto = produto;
    }
    public String toString(){
        return  "\n _________________________" +
                "\n ........  VENDA  ........" +
                "\n Valor:" + getValor()+
                "\n Produto " + getProduto()+
                "\n" + getFuncionario();
                
    }
}
