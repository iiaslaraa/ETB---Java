package modeloCompra;
public class Produto {
    private String nome;
    private String codigo;
    private Double preco;
    private Fornecedor fornecedor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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
    public Produto(String nome, String codigo, Double preco, Fornecedor fornecedor){
        this.nome = nome;
        this.codigo = codigo;
        this.preco = preco;
        this.fornecedor = fornecedor;         
    }
}
