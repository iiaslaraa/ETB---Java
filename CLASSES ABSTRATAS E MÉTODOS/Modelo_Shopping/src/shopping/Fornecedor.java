package shopping;
public class Fornecedor {
    private String nome;
    private String cnpj;
    protected static Double taxaDesconto;
    private Endereco endereco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public Double getTaxaDesconto() {
        return taxaDesconto;
    }

    public void setTaxaDesconto(Double taxaDesconto) {
        this.taxaDesconto = taxaDesconto;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
    //CONSTRUTOR
    public Fornecedor(String nome, String cnpj, Double taxaDesconto, Endereco endereco) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.taxaDesconto = taxaDesconto;
        this.endereco = endereco;
    }
    public static Double calculaPrecoBasico(){
        return (Produto.calculaPrecoFinal() - taxaDesconto);
    }
    public String toString(){
        return "\n ________________________" +
                "\n ..... FORNECEDOR ......" +
                "\n Nome:" + getNome() +
                "\n CNPJ:" + getCnpj() +
                "\n Taxa de Desconto:" + getTaxaDesconto() +
                "\n" + getEndereco() +
                "\n ......................." +
                "\n PREÇO BÁSICO:" + calculaPrecoBasico() +
                "\n________________________";
    }    
}
