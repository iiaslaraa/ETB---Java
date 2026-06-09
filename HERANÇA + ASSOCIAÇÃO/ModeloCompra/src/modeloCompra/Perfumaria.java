package modeloCompra;
public class Perfumaria extends Produto{
    private String secao;
    private Double desconto;

    public String getSecao() {
        return secao;
    }

    public void setSecao(String secao) {
        this.secao = secao;
    }

    public Double getDesconto() {
        return desconto;
    }

    public void setDesconto(Double desconto) {
        this.desconto = desconto;
    }
    //Construtor
    public Perfumaria(String nome, String codigo, Double preco, Fornecedor fornecedor, String secao, Double desconto){
        super(nome, codigo, preco, fornecedor);
        this.secao = secao;
        this.desconto = desconto;
    }
    public String toString(){
        return "\n Nome da Perfumaria:" + getNome()+
                "\n Código:" + getCodigo()+
                "\n Preço:" + getPreco()+
                "\n Fornecedor:" + getFornecedor()+
                "\n Seção:" + getSecao()+
                "\n Desconto:"+ getDesconto()+ "%";
    }
}
