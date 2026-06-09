package Supermercado;
public class Produto {
    private String codBarra;
    private String descricao;
    private Double preco;
    private Fornecedor fornecedor;

    public String getCodBarra() {
        return codBarra;
    }

    public void setCodBarra(String codBarra) {
        this.codBarra = codBarra;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
    //Construtor
    public Produto(String codBarra, String descricao, Double preco, Fornecedor fornecedor){
        this.codBarra = codBarra;
        this.descricao = descricao;
        this.preco = preco;
        this.fornecedor = fornecedor;
    }
    public String toString(){
        return  "\n ______________________________" +
                "\n .........   PRODUTO  ........." +
                "\n Código de Barra:" + getCodBarra()+
                "\n Descrição:" + getDescricao()+
                "\n Preço:" + getPreco()+
                "\n ______________________________" +
                "\n" +
                "\n ______________________________" +
                "" + getFornecedor()+
                "\n ______________________________" +
                "\n ";
    }
}
